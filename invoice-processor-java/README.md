# Invoice Processor - Java Migration

## Overview

This is a Java 17 and Spring Boot 3.1.3 migration of the COBOL Invoice Processing System (`INVPROC`). The system processes invoice payment data through validation, categorization, and database operations using a 5-phase sequential batch processing approach.

## Original COBOL System

The original system is located in the `Invoice_Cobol.txt` file and processes invoice payment data from CSV files through the following phases:

1. **Initialization** - Opens files and captures system date
2. **Reference Data Loading** - Loads INVOICE table into in-memory cache (max 3,000 records)
3. **Input Processing** - Reads CSV, validates, routes by date, and processes payments
4. **Payment Processing** - Upserts payments with retry logic and calculates tax
5. **Cleanup** - Closes all files

## Architecture

### Technology Stack

- **Java 17** - Modern Java LTS version
- **Spring Boot 3.1.3** - Application framework
- **Spring Batch** - Batch processing framework
- **Spring Data JPA** - Database access
- **Spring Retry** - Deadlock retry mechanism
- **H2 Database** - In-memory database (development)
- **PostgreSQL** - Production database (configurable)
- **Maven** - Build tool

### Key Components

#### Domain Models
- `Invoice` - Entity for INVOICE table
- `Payment` - Entity for PAYMENT table  
- `InvoiceRecord` - DTO for CSV record processing

#### Repositories
- `InvoiceRepository` - JPA repository for Invoice operations
- `PaymentRepository` - JPA repository for Payment operations with custom upsert

#### Services
- `InvoiceCacheService` - In-memory cache for invoice reference data (max 3,000 records)
- `CsvParserService` - Parses 79-character CSV records
- `ValidationService` - Validates invoice numbers, dates, amounts, and business rules
- `TemporalRoutingService` - Categorizes invoices by date (current/older/future)
- `PaymentService` - Handles payment upsert with check-delete-insert pattern
- `TaxCalculationService` - Interface for tax calculation (replaces TAXCALC module)
- `FileWriterService` - Manages output file writers

#### Batch Configuration
- `BatchConfiguration` - Defines 5-phase Spring Batch job
- `InvoiceProcessorTasklet` - Main processing logic for Phase 3

## Processing Flow

### Phase 1: Initialization (`initializationStep`)
- Opens 5 output files: `invoice_error.dat`, `invoice_current.dat`, `invoice_older.dat`, `invoice_future.dat`, `invoice_tax.dat`
- Captures system date for temporal comparisons

### Phase 2: Reference Data Loading (`loadInvoiceArrayStep`)
- Loads all records from INVOICE table into in-memory cache
- Maximum 3,000 records supported
- Enables fast in-memory lookups during batch processing

### Phase 3: Input Processing (`processInputFileStep`)
- Reads 79-character CSV records from `invoice_input.dat`
- **Hard limit of 3,000 records per batch run** - exceeding this causes fatal error
- For each record:
  - **Parse and Validate**: Splits CSV by comma delimiter, validates format
  - **Reference Lookup**: Searches in-memory cache for matching invoice
  - **Temporal Routing**: Routes to current/older/future file based on date

### Phase 4: Payment Processing (within Phase 3)
- Only processes if payment amount > 0
- **Database Upsert**: Check-delete-insert pattern for PAYMENT table
- **Retry Logic**: Handles deadlocks with 3 retries and 30-second delays
- **Tax Calculation**: Calls tax service and writes to tax file

### Phase 5: Cleanup (`wrapUpStep`)
- Closes all output files

## Validation Rules

The system enforces the following validation rules:

1. **Invoice Number Format**: Alphanumeric characters and hyphens only (A-Z, a-z, 0-9, -)
2. **Date Format**: Must be YYYY-MM-DD (e.g., 2024-11-19)
3. **Payment Amount Threshold**: Must be ≤ 999,999,999.99
4. **Payment Date Business Rule**: Payment date must NOT be greater than invoice date
5. **Record Length**: CSV records must be exactly 79 characters
6. **Field Count**: CSV must contain exactly 7 comma-separated fields

## Error Handling

### Non-Fatal Errors
- Written to `invoice_error.dat` with format: `original_record|error_message`
- Processing continues for remaining records
- Examples:
  - Invalid date format
  - Invoice not found in cache
  - Payment amount exceeds threshold
  - Payment date > invoice date

### Fatal Error
- **Only** exceeding 3,000 record limit causes immediate termination
- Error written to error file and batch job fails

## Database Tables

### INVOICE Table (Source)
```sql
CREATE TABLE INVOICE (
    id BIGINT PRIMARY KEY,
    CUSTOMER_NBR VARCHAR(10) NOT NULL,
    INVOICE_NBR VARCHAR(20) NOT NULL,
    INVOICE_DATE DATE NOT NULL,
    INVOICE_AMT DECIMAL(11, 2) NOT NULL,
    INVOICE_DUE_AMT DECIMAL(11, 2) NOT NULL
);
```

### PAYMENT Table (Target)
```sql
CREATE TABLE PAYMENT (
    id BIGINT PRIMARY KEY,
    CUSTOMER_NBR VARCHAR(10) NOT NULL,
    INVOICE_NBR VARCHAR(20) NOT NULL,
    INVOICE_AMT DECIMAL(11, 2) NOT NULL,
    INVOICE_DUE_AMT DECIMAL(11, 2) NOT NULL,
    INVOICE_DATE DATE NOT NULL,
    PAYMENT_AMT DECIMAL(11, 2) NOT NULL,
    PAYMENT_DATE DATE NOT NULL
);
```

## Input/Output Files

### Input File
- **invoice_input.dat** - CSV file with 79-character records
- Format: `CUSTOMER_NBR,INVOICE_NBR,INVOICE_AMT,INVOICE_DUE_AMT,INVOICE_DATE,PAYMENT_AMT,PAYMENT_DATE`
- Example: `CUST001,INV-2024-001,1000.00,500.00,2024-11-15,250.00,2024-11-15`

### Output Files
- **invoice_error.dat** - Records with validation errors (format: `record|error_message`)
- **invoice_current.dat** - Invoices with date = today
- **invoice_older.dat** - Invoices with date < today
- **invoice_future.dat** - Invoices with date > today
- **invoice_tax.dat** - Payment records with calculated VAT (format: `record,vat_amount`)

## Setup and Execution

### Prerequisites
- Java 17 or higher
- Maven 3.6 or higher
- Database (H2 for development, PostgreSQL for production)

### Build
```bash
cd invoice-processor-java
mvn clean install
```

### Run
```bash
# Ensure invoice_input.dat exists in the current directory
mvn spring-boot:run
```

### Configuration

Edit `src/main/resources/application.properties` to configure:
- Database connection (H2 for development, PostgreSQL for production)
- Logging levels
- Batch job settings

For production PostgreSQL, uncomment and configure:
```properties
spring.datasource.url=jdbc:postgresql://localhost:5432/invoicedb
spring.datasource.username=postgres
spring.datasource.password=password
spring.jpa.database-platform=org.hibernate.dialect.PostgreSQLDialect
```

## Testing

### Unit Tests
```bash
mvn test
```

### Sample Input File

Create `invoice_input.dat` with sample data:
```
CUST001   ,INV-2024-001        ,   1000.00,    500.00,2024-11-15,    250.00,2024-11-15
CUST001   ,INV-2024-002        ,   2000.00,   1500.00,2024-11-19,    500.00,2024-11-19
CUST002   ,INV-2024-003        ,   3000.00,   2000.00,2024-11-10,    750.00,2024-11-10
```

## Migration Notes

### Key Differences from COBOL

1. **Database Access**: 
   - COBOL: Embedded DB2 SQL
   - Java: Spring Data JPA with entity mapping

2. **Retry Mechanism**:
   - COBOL: Manual retry loop with CEE3DLY for 30-second delays
   - Java: Spring Retry with `@Retryable` annotation and backoff configuration

3. **Tax Calculation**:
   - COBOL: External TAXCALC module via CALL statement
   - Java: TaxCalculationService interface (stub implementation)

4. **File Handling**:
   - COBOL: COBOL file I/O with OPEN/READ/WRITE/CLOSE
   - Java: BufferedReader/BufferedWriter with try-with-resources

5. **Date Handling**:
   - COBOL: String manipulation with YYYY-MM-DD format
   - Java: LocalDate with DateTimeFormatter

### Preserved Functionality

All COBOL functionality has been preserved:
- ✅ 5-phase sequential processing
- ✅ In-memory cache with 3,000 record limit
- ✅ CSV parsing with 79-character records
- ✅ All validation rules (date format, amount thresholds, business rules)
- ✅ Temporal routing (current/older/future)
- ✅ Payment upsert with check-delete-insert pattern
- ✅ Deadlock retry with 3 attempts and 30-second delays
- ✅ Tax calculation interface
- ✅ Error handling with detailed logging
- ✅ Fatal error on exceeding 3,000 records

## Troubleshooting

### Common Issues

1. **File Not Found**: Ensure `invoice_input.dat` exists in the working directory
2. **Database Connection**: Check database configuration in `application.properties`
3. **Record Limit Exceeded**: Input file must contain ≤ 3,000 records
4. **Invalid CSV Format**: Records must be exactly 79 characters with 7 comma-separated fields

### Logs

Check application logs for detailed error messages:
```bash
tail -f logs/invoice-processor.log
```

## Future Enhancements

1. Implement actual tax calculation logic in `TaxCalculationService`
2. Add comprehensive unit and integration tests
3. Add metrics and monitoring (Micrometer/Prometheus)
4. Add REST API for job triggering and status monitoring
5. Add support for multiple input file formats
6. Implement parallel processing for large files (while maintaining order)

## License

This project is a migration of the COBOL Invoice Processing System from the dhivnar/CobolMod repository.

## Contact

For questions or issues, please refer to the original COBOL documentation in the parent repository.
