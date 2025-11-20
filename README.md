# CobolMod - Java Translation

This project is a comprehensive Java translation of the COBOL mainframe batch processing system for invoice/payment processing and ESRD (End-Stage Renal Disease) payment calculations.

## Project Structure

The project is organized as a Maven multi-module project:

### Modules

1. **cobolmod-common**: Common utilities and domain types
   - Money value object with consistent BigDecimal handling
   - Date utilities for YYYY-MM-DD format
   - DB2 error classifier for retry logic
   - CSV parsing utilities

2. **cobolmod-invoice-batch**: Invoice processing batch job with DB2 integration
   - Translates `Invoice_Cobol.txt` and related copybooks
   - Spring Batch-based processing with file routing
   - DB2 repository layer with deadlock retry logic
   - Tax calculation service
   - Multi-file output routing (current/older/future/error/tax)

3. **cobolmod-esrd**: ESRD payment calculation system
   - Translates `ESRD_Cobol.txt` driver program
   - 26 ESCAL calculator modules (ESCAL056 through ESCAL212)
   - Strategy pattern for version-based calculator selection
   - Comprehensive patient age, BSA, BMI calculations

## Original COBOL Files Translated

### Invoice System
- `Invoice_Cobol.txt` → Invoice batch processing application
- `INVREC.txt` → InvoiceRecord domain class
- `INVCONST.txt` → InvoiceConstants
- `INVARR.txt` → In-memory invoice cache
- `INVSQL.txt` → DB2 repository layer

### ESRD System
- `ESRD_Cobol.txt` → EsrdDriverService
- `ESCAL056` through `ESCAL212` → 26 calculator implementations
- `BILLCPY` → BillRecord domain class
- `WAGECPY` → WageRateRecord domain class
- Supporting data tables and wage index files

## Technology Stack

- **Java 17**: Modern Java with records and enhanced features
- **Spring Boot 3.2.0**: Application framework
- **Spring Batch 5.1.0**: Batch processing framework
- **IBM DB2 JDBC Driver**: Database connectivity
- **Maven**: Build and dependency management
- **SLF4J + Logback**: Logging
- **JUnit 5**: Testing framework

## Building the Project

```bash
mvn clean install
```

## Running the Applications

### Invoice Batch Processing

```bash
cd cobolmod-invoice-batch
mvn spring-boot:run
```

Configuration in `application.properties`:
- Database connection settings
- Input/output file paths
- Batch processing parameters

### ESRD Calculator

```bash
cd cobolmod-esrd
mvn spring-boot:run
```

## Key Design Decisions

### Security Best Practices
- Parameterized SQL queries to prevent SQL injection
- Externalized database credentials via environment variables
- No hardcoded secrets or credentials
- Proper exception handling and logging without exposing sensitive data

### Java Best Practices
- Immutable Money value object for consistent decimal arithmetic
- Strategy pattern for ESRD calculator selection
- Repository pattern for database access
- Service layer for business logic
- Comprehensive input validation
- Thread-safe implementations

### COBOL to Java Mappings

| COBOL Construct | Java Equivalent |
|----------------|-----------------|
| PIC X(n) | String with validation |
| PIC 9(n)V99 COMP-3 | BigDecimal with scale 2 |
| OCCURS n TIMES | List<T> or Map<K,V> |
| REDEFINES | Separate DTOs with mappers |
| COPY | Java classes and imports |
| EXEC SQL | JDBC Template / Repository |
| PERFORM | Method calls |
| CALL | Service method invocation |

### Retry Logic
- DB2 deadlock detection (error codes -911, -913)
- Fixed delay retry (30 seconds)
- Maximum 3 retry attempts
- Proper transaction boundaries

### File Processing
- Spring Batch for robust file processing
- Classifier-based routing to multiple output files
- Error handling with original line preservation
- Strict CSV parsing with field count validation

## Testing

Run all tests:
```bash
mvn test
```

## Code Quality

The project includes:
- SpotBugs for static analysis
- Checkstyle for code style enforcement
- JaCoCo for code coverage reporting

Run quality checks:
```bash
mvn verify
```

## Original COBOL System Documentation

The original COBOL system consisted of:
- **Invoice System**: Batch processing for invoice/payment data with DB2 integration
- **ESRD System**: Medicare ESRD Prospective Payment System (PPS) Pricer Version 2021.2
- 34 COBOL programs totaling ~30,000 lines of code
- Complex wage index tables and rate calculations
- Multi-year calculator support (2005-2021)

## Migration Notes

This Java translation maintains functional parity with the original COBOL system while providing:
- Modern, maintainable codebase
- Enhanced error handling and logging
- Improved testability
- Better separation of concerns
- Type safety and compile-time checks
- Easier deployment and scaling options

## License

This is a translation of CMS (Centers for Medicare & Medicaid Services) COBOL code for ESRD payment calculations.
