# Microloan Management System - API Testing Documentation

A Spring Boot application for managing microloans, tracking borrowers, loan amounts, repayment schedules, and balances across different locations.

## Student Information
- **Name:** Niyomugabo Nice Kevin
- **Student ID:** 26708
- **University:** Adventist University of Central Africa

## Features

✅ **6 Entity Tables** with comprehensive relationships  
✅ **Location Management** (Province & District)  
✅ **Borrower Management** with profiles  
✅ **Loan Tracking** with repayment schedules  
✅ **Guarantor System** with many-to-many relationships  
✅ **Sorting & Pagination** for efficient data retrieval  
✅ **Province-based Queries** (by code or name)  
✅ **Existence Checking** with existBy() methods  

## Technology Stack

- **Java 17**
- **Spring Boot 3.2.0**
- **Spring Data JPA**
- **PostgreSQL**
- **Lombok**
- **Maven**

---

## Entity Relationship Diagram

![ERD Diagram](ERD..png)

---

## API Testing Results

### 1. Province Management

#### Create Province & Check Existence
![Province Exists KGL](WEB%20TECH%20PIC/provinces%20exists%20kgl.png)

---

### 2. District Management

#### Create District
![District](WEB%20TECH%20PIC/DISTRICT.png)

---

### 3. Borrower Management

#### Create Borrower
![Borrower](WEB%20TECH%20PIC/borrower.png)

#### Get All Borrowers - Sorted by First Name (Ascending)
![Borrowers Sorted by First Name](WEB%20TECH%20PIC/borrowers%20by%20first%20name.png)

#### Get All Borrowers - Sorted with Direction
![First Name Direction](WEB%20TECH%20PIC/first%20name%20direction.png)

#### Get Borrowers - Paginated
![Borrowers Paginated](WEB%20TECH%20PIC/borrowers%20paginated.png)

![Paginated](WEB%20TECH%20PIC/paginated.png)

![Paginated 2](WEB%20TECH%20PIC/paginated%20.png)

#### Pagination Examples
![Page 1](WEB%20TECH%20PIC/pg%201.png)

![Page 2](WEB%20TECH%20PIC/pg%202.png)

![Page 3](WEB%20TECH%20PIC/pg%203.png)

![Page 4](WEB%20TECH%20PIC/pg%204.png)

---

### 4. Province-Based Queries

#### Get Borrowers by Province Code (KGL)
![Province Code KGL](WEB%20TECH%20PIC/province%20code%20kgl.png)

![Province Code KGL 2](WEB%20TECH%20PIC/province%20code%20kgl%202.png)

#### Get Borrowers by Province Name (Kigali)
![Province Name KGL](WEB%20TECH%20PIC/PROVINCE%20NAME%20KGL.png)

---

### 5. Loan Management

#### Create Loan
![Loans](WEB%20TECH%20PIC/loans.png)

![Loans 2](WEB%20TECH%20PIC/loans%202.png)

![Loans 3](WEB%20TECH%20PIC/loans%203.png)

#### Get All Loans
![Get Loans](WEB%20TECH%20PIC/get%20loans.png)

#### Get Loans - Paginated
![Loans Paginated](WEB%20TECH%20PIC/loans%20paginated.png)

---

### 6. Guarantor Management (Many-to-Many Relationship)

#### Create Guarantor
![API Guarantors](WEB%20TECH%20PIC/api%20guarantors.png)

![API Guarantors 2](WEB%20TECH%20PIC/api%20guarantors2.png)

#### Get All Guarantors
![Get API Guarantors](WEB%20TECH%20PIC/get%20api%20guarantors.png)

---

### 7. Borrower Profile (One-to-One Relationship)

#### Create Borrower Profile
![Borrower Profile](WEB%20TECH%20PIC/BORROWER%20PROFILE.png)

#### Get All Borrower Profiles
![Borrower Profiles](WEB%20TECH%20PIC/borrower-profiles.png)

---

## Quick Start

### Prerequisites
- Java 17+
- Maven 3.6+
- PostgreSQL

### Setup

1. **Clone or extract the project**

2. **Configure Database**
   - Open `src/main/resources/application.properties`
   - Update PostgreSQL credentials:
   ```properties
   spring.datasource.url=jdbc:postgresql://localhost:5432/microloan-db
   spring.datasource.username=your_username
   spring.datasource.password=your_password
   ```

3. **Build and Run**
   ```bash
   mvn clean install
   mvn spring-boot:run
   ```

4. **Access the API**
   - Base URL: `http://localhost:8080/api`

---

## API Endpoints

### Province
- `POST /api/provinces` - Create province
- `GET /api/provinces` - Get all provinces
- `GET /api/provinces/code/{code}` - Get by code
- `GET /api/provinces/exists/{code}` - Check existence

### District
- `POST /api/districts` - Create district
- `GET /api/districts` - Get all districts

### Borrower
- `POST /api/borrowers` - Create borrower
- `GET /api/borrowers` - Get all borrowers
- `GET /api/borrowers/sorted?sortBy=firstName&direction=asc` - Sorted
- `GET /api/borrowers/paginated?page=0&size=10` - Paginated
- `GET /api/borrowers/sorted-paginated?page=0&size=10&sortBy=firstName&direction=asc` - Sorted & Paginated
- `GET /api/borrowers/province/code/{code}` - By province code
- `GET /api/borrowers/province/name/{name}` - By province name

### Loan
- `POST /api/loans` - Create loan
- `GET /api/loans` - Get all loans
- `GET /api/loans/paginated?page=0&size=10` - Paginated

### Guarantor
- `POST /api/guarantors` - Create guarantor
- `GET /api/guarantors` - Get all guarantors

### BorrowerProfile
- `POST /api/borrower-profiles` - Create profile
- `GET /api/borrower-profiles` - Get all profiles

---

## Sample Data

### Create Province
```json
POST http://localhost:8080/api/provinces
{
    "provinceCode": "KGL",
    "provinceName": "Kigali"
}
```

### Create District
```json
POST http://localhost:8080/api/districts
{
    "districtName": "Gasabo",
    "province": {"id": 1}
}
```

### Create Borrower
```json
POST http://localhost:8080/api/borrowers
{
    "firstName": "Alice",
    "lastName": "Uwase",
    "nationalId": "1199880012345678",
    "phoneNumber": "0788888888",
    "district": {"id": 1}
}
```

### Create Loan
```json
POST http://localhost:8080/api/loans
{
    "loanAmount": 500000.0,
    "interestRate": 12.5,
    "durationMonths": 12,
    "balance": 500000.0,
    "disbursementDate": "2025-02-01",
    "status": "ACTIVE",
    "borrower": {"id": "BORROWER_UUID_HERE"}
}
```

### Create Guarantor
```json
POST http://localhost:8080/api/guarantors
{
    "firstName": "Bob",
    "lastName": "Mugisha",
    "nationalId": "1198870023456789",
    "phoneNumber": "0789999999",
    "occupation": "Engineer"
}
```

### Create Borrower Profile
```json
POST http://localhost:8080/api/borrower-profiles
{
    "occupation": "Teacher",
    "monthlyIncome": 300000.0,
    "address": "Kigali, Gasabo",
    "notes": "Reliable borrower",
    "borrower": {"id": "BORROWER_UUID_HERE"}
}
```

---

## Project Structure

```
src/main/java/rw/auca/microloan/
├── model/              # Entity classes
├── repository/         # JPA repositories
├── service/            # Business logic
├── controller/         # REST controllers
└── MicroloanManagementApplication.java
```

---

## Database Schema

The application uses PostgreSQL with the following tables:
- `provinces` - Province information
- `districts` - District information linked to provinces
- `borrowers` - Borrower details with UUID primary key
- `loans` - Loan records linked to borrowers
- `guarantors` - Guarantor information
- `borrower_profiles` - Additional borrower profile data
- `borrower_guarantor` - Junction table for many-to-many relationship

---

## Documentation

- **PROJECT_DOCUMENTATION.md** - Complete implementation explanations
- **ERD_DIAGRAM.md** - Database schema and relationships
- **README.md** - This file

---

## Assessment Coverage

### ✅ Completed Requirements (23/23 marks)

1. ✅ **ERD with 6+ tables** (3 marks) - Province, District, Borrower, Loan, Guarantor, BorrowerProfile
2. ✅ **Location saving implementation** (2 marks) - Province and District entities
3. ✅ **Sorting and Pagination** (5 marks) - Implemented on Borrowers and Loans
4. ✅ **Many-to-Many relationship** (3 marks) - Borrower ↔ Guarantor
5. ✅ **One-to-Many relationship** (2 marks) - Province → District, Borrower → Loan
6. ✅ **One-to-One relationship** (2 marks) - Borrower ↔ BorrowerProfile
7. ✅ **existBy() method** (2 marks) - Province existence check
8. ✅ **Province-based queries** (4 marks) - Query by province code and name

**Total: 23 marks + 7 marks Viva-Voce = 30 marks**

---

## Author Information

**Name:** Niyomugabo Nice Kevin  
**Student ID:** 26708  
**Email:** nicekevinniyomugabo@gmail.com  
**University:** Adventist University of Central Africa  

---

## License

Academic Project - AUCA 2026
