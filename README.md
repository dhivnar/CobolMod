# Invoice Batch Processor - Spring Batch Application

A Java Spring Batch application that replicates the functionality of the COBOL INVPROC program for invoice and payment processing. This application processes invoice records from a CSV file, validates them, routes them to different output files based on date criteria, and handles payment transactions with database operations.

## Overview

This application is a modern Java implementation of a legacy COBOL batch processing system. It demonstrates the migration of mainframe batch processing logic to a Spring Boot microservices architecture.

### Key Features

- **CSV Input Processing**: Reads invoice records from a comma-delimited input file
- **Data Validation**: Validates invoice numbers, date formats, payment amounts, and business logic rules
- **Database Operations**: Loads invoices from database, performs payment upserts with deadlock retry logic
- **Record Routing**: Routes records to different output files based on invoice date (current/older/future)
- **Tax Calculation**: Calculates VAT for payment transactions
- **Error Handling**: Comprehensive error handling with detailed error reporting
- **Multi-file Output**: Generates separate output files for errors, current, older, future, and tax records

## Technology Stack

- **Java 17**
- **Spring Boot 3.2.0**
- **Spring Batch 5.x**
- **Spring Data JPA**
- **H2 Database** (for demo/testing)
- **PostgreSQL** (production-ready)
- **Maven** (build tool)
- **Lombok** (reducing boilerplate)

## Project Structure

```
invoice-batch-processor/
├── src/
│   ├── main/
│   │   ├── java/com/invoice/batch/
│   │   │   ├── config/           # Spring Batch configuration
│   │   │   ├── entity/           # JPA entities (Invoice, Payment)
│   │   │   ├── repository/       # Spring Data repositories
│   │   │   ├── model/            # Domain models
│   │   │   ├── reader/           # ItemReader implementation
│   │   │   ├── processor/        # ItemProcessor implementation
│   │   │   ├── writer/           # ItemWriter implementations
│   │   │   ├── service/          # Business services
│   │   │   ├── validator/        # Validation logic
│   │   │   └── InvoiceBatchApplication.java
│   │   └── resources/
│   │       ├── application.properties
│   │       ├── schema.sql        # Database schema
│   │       └── data.sql          # Sample data
│   └── test/                     # Unit tests
├── pom.xml                       # Maven configuration
├── invoice_input.dat             # Sample input file
└── README.md                     # This file
```

## Database Schema

### INVOICE Table
Stores invoice master data loaded at the beginning of batch processing.

| Column | Type | Description |
|--------|------|-------------|
| CUSTOMER_NBR | VARCHAR(10) | Customer number (PK) |
| INVOICE_NBR | VARCHAR(20) | Invoice number (PK) |
| INVOICE_DATE | VARCHAR(10) | Invoice date (YYYY-MM-DD) |
| INVOICE_AMT | DECIMAL(11,2) | Invoice amount |
| INVOICE_DUE_AMT | DECIMAL(11,2) | Invoice due amount |

### PAYMENT Table
Stores payment transaction data.

| Column | Type | Description |
|--------|------|-------------|
| CUSTOMER_NBR | VARCHAR(10) | Customer number (PK) |
| INVOICE_NBR | VARCHAR(20) | Invoice number (PK) |
| INVOICE_AMT | DECIMAL(11,2) | Invoice amount |
| INVOICE_DUE_AMT | DECIMAL(11,2) | Invoice due amount |
| INVOICE_DATE | VARCHAR(10) | Invoice date (YYYY-MM-DD) |
| PAYMENT_AMT | DECIMAL(11,2) | Payment amount |
| PAYMENT_DATE | VARCHAR(10) | Payment date (YYYY-MM-DD) |

## Input File Format

The input file (`invoice_input.dat`) is a CSV file with the following format:

```
CUSTOMER_NBR,INVOICE_NBR,INVOICE_AMT,INVOICE_DUE_AMT,INVOICE_DATE,PAYMENT_AMT,PAYMENT_DATE
```

**Example:**
```
CUST001,INV-2024-001,1000.00,1000.00,2024-11-15,100.00,2024-11-15
CUST002,INV-2024-002,2500.50,2500.50,2024-11-18,250.00,2024-11-18
```

## Output Files

The application generates the following output files:

1. **invoice_error.dat** - Records that failed validation with error messages
2. **invoice_current.dat** - Records with invoice date equal to today
3. **invoice_older.dat** - Records with invoice date before today
4. **invoice_future.dat** - Records with invoice date after today
5. **invoice_tax.dat** - Tax calculation results for records with payments

## Business Logic

### Validation Rules

1. **Invoice Number**: Must contain only alphanumeric characters (A-Z, a-z, 0-9) and hyphens
2. **Date Format**: Must be in YYYY-MM-DD format with valid year, month, and day
3. **Payment Amount**: Must not exceed 999,999,999.99
4. **Payment Date Logic**: Payment date must not be greater than invoice date
5. **Invoice Lookup**: Invoice must exist in the database (loaded at startup)
6. **Record Limit**: Maximum 3000 input records (job aborts if exceeded)

### Processing Flow

1. **Initialization**: Load existing invoices from database into in-memory cache (max 3000)
2. **Record Processing**: For each input record:
   - Parse CSV fields
   - Validate all business rules
   - If validation fails: Write to error file and continue
   - Lookup invoice in cache
   - If not found: Write to error file and continue
   - Route record to appropriate date file (current/older/future)
   - If payment amount > 0:
     - Upsert payment to database (with deadlock retry)
     - Calculate tax (VAT)
     - Write tax record to tax file
     - If any failure: Write to error file
3. **Cleanup**: Close all files and database connections

### Retry Logic

The application implements deadlock retry logic for database operations:
- Maximum 4 attempts (1 initial + 3 retries)
- 30-second delay between retries
- Handles deadlock and rollback SQL exceptions

## Setup and Installation

### Prerequisites

- Java 17 or higher
- Maven 3.6 or higher
- (Optional) PostgreSQL database for production use

### Build the Application

```bash
mvn clean install
```

### Run the Application

```bash
mvn spring-boot:run
```

Or run the JAR file:

```bash
java -jar target/invoice-batch-processor-1.0.0.jar
```

## Configuration

The application can be configured through `application.properties`:

### File Paths
```properties
invoice.input.file=invoice_input.dat
invoice.output.error=invoice_error.dat
invoice.output.current=invoice_current.dat
invoice.output.older=invoice_older.dat
invoice.output.future=invoice_future.dat
invoice.output.tax=invoice_tax.dat
```

### Database Configuration (H2 - Default)
```properties
spring.datasource.url=jdbc:h2:file:./data/invoicedb;AUTO_SERVER=TRUE
spring.datasource.username=sa
spring.datasource.password=
```

### Database Configuration (PostgreSQL - Production)
```properties
spring.datasource.url=jdbc:postgresql://localhost:5432/invoicedb
spring.datasource.username=your_username
spring.datasource.password=your_password
spring.jpa.database-platform=org.hibernate.dialect.PostgreSQLDialect
```

## Testing

### Sample Data

The application includes sample data in `src/main/resources/data.sql` that is automatically loaded on startup. A sample input file `invoice_input.dat` is also provided.

### Running Tests

```bash
mvn test
```

### Manual Testing

1. Ensure the database is initialized with sample data
2. Place your input file at the configured location (default: `invoice_input.dat`)
3. Run the application
4. Check the output files for results:
   - `invoice_error.dat` - Any validation errors
   - `invoice_current.dat` - Current date invoices
   - `invoice_older.dat` - Past date invoices
   - `invoice_future.dat` - Future date invoices
   - `invoice_tax.dat` - Tax calculations

## Monitoring and Logging

The application uses SLF4J with Logback for logging. Log levels can be configured in `application.properties`:

```properties
logging.level.com.invoice.batch=DEBUG
logging.level.org.springframework.batch=INFO
```

## COBOL to Java Migration Notes

This application replicates the following COBOL program functionality:

### Original COBOL Program: INVPROC
- **File Operations**: Sequential file processing (INFILE, ERRFILE, CURRFILE, OLDFILE, FUTFILE, TAXFILE)
- **Database Operations**: DB2 embedded SQL with cursor processing and deadlock retry
- **Array Processing**: In-memory invoice array (3000 records max)
- **Validation Logic**: Invoice number, date format, payment amount, date logic validation
- **External Calls**: TAXCALC module for tax calculation
- **Error Handling**: Comprehensive error messages with record details

### Java Spring Batch Equivalent
- **ItemReader**: CSV file reading with line mapping
- **ItemProcessor**: Validation, business logic, and routing
- **ItemWriter**: Multi-file output with buffered writers
- **Services**: Payment upsert with retry, tax calculation, invoice cache
- **JPA Repositories**: Database operations with Spring Data
- **Configuration**: Spring Batch job with multiple steps

## Troubleshooting

### Common Issues

1. **File Not Found**: Ensure input file exists at configured path
2. **Database Connection**: Check database URL and credentials
3. **Out of Memory**: Increase JVM heap size for large input files
4. **Deadlock Errors**: Retry logic handles this automatically (up to 3 retries)

### H2 Console Access

For debugging, access the H2 console at: http://localhost:8080/h2-console
- JDBC URL: `jdbc:h2:file:./data/invoicedb`
- Username: `sa`
- Password: (leave blank)

## Performance Considerations

- **Chunk Size**: Default chunk size is 10 records (configurable in BatchConfiguration)
- **Database Connection Pool**: Configure for production workloads
- **File I/O**: Buffered writers for efficient file operations
- **Memory**: In-memory cache limited to 3000 invoices

## Future Enhancements

- Add support for multiple input file formats (XML, JSON)
- Implement parallel processing for large files
- Add comprehensive unit and integration tests
- Implement metrics and monitoring (Micrometer/Prometheus)
- Add REST API for job triggering and monitoring
- Implement email notifications for job completion/failures

## License

This project is provided as-is for educational and demonstration purposes.

## Contact

For questions or issues, please contact the development team.

---

**Note**: This application is a faithful Java Spring Batch implementation of the original COBOL INVPROC program, maintaining all business logic, validation rules, and processing flows.
