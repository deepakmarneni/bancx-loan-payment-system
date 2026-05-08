# bancx-loan-payment-system
Springboot application with two separate domain loan and payment:
- Loan Domain (`/loans`) for creating and retrieving loans.
- Payment Domain (`/payments`) for recording loan payments.

It uses an H2 in-memory database for persistence.

## Tech Stack
- Java 8
- Spring Boot 2.7
- Spring Web
- Spring Data JPA
- H2 Database
- JUnit 5 + Spring Boot Test

## Build and Run

### Prerequisites
- Java 8+
- Maven 3.9+

### Commands
```bash
mvn clean test
mvn spring-boot:run
```

Application runs at: `http://localhost:8080`

H2 console: `http://localhost:8080/h2-console`
- JDBC URL: `jdbc:h2:mem:loan_db`
- User: `sa`
- Password: *(empty)*

## Run with Docker

### Build Docker image
```bash
docker build -t loan-payment-system:latest .
```

### Run Docker container
```bash
docker run --rm -p 8080:8080 --name loan-payment-app loan-payment-system:latest
```

The API is available at `http://localhost:8080` while the container is running.

### Stop container
```bash
docker stop loan-payment-app
```

## API Testing (curl examples)

### 1) Create Loan
```bash
curl -X POST http://localhost:8080/loans \
  -H "Content-Type: application/json" \
  -d "{\"loanAmount\":1000.00,\"term\":12}"
```

### 2) Get Loan
```bash
curl http://localhost:8080/loans/{loanId}
```

### 3) Record Payment
```bash
curl -X POST http://localhost:8080/payments \
  -H "Content-Type: application/json" \
  -d "{\"loanId\":\"{loanId}\",\"paymentAmount\":250.00}"
```

## Business Rules Implemented
- Loan requires initial amount and term.
- Payment reduces remaining loan balance.
- Overpayment returns a `400 Bad Request`.
- If balance reaches zero, loan status moves to `SETTLED`.

## Tests Implemented
- Loan is created and stored.
- Payment reduces balance.
- Overpayment raises error.
- Full payment settles the loan.

## Additional Notes
- Domain separation is implemented through package boundaries:
    - `com.bancx.assessment.loan`
    - `com.bancx.assessment.payment`
- Shared exceptions/handlers are under `com.bancx.assessment.shared`.

