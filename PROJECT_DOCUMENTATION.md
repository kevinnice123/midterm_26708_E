# MICROLOAN MANAGEMENT SYSTEM
## Student Information
- **Name:** Niyomugabo Nice Kevin
- **Student ID:** 26708
- **University:** Adventist University of Central Africa
- **Course:** Web Technology and Internet
- **Date:** February 20, 2026

---

## PROJECT OVERVIEW
A Spring Boot application that manages microloans by tracking borrowers, loan amounts, repayment schedules, and balances across different locations in Rwanda.

---

## 1. ENTITY RELATIONSHIP DIAGRAM (ERD) - 6 TABLES (3 Marks)

### Tables and Relationships:

1. **Province** (Location)
   - id (PK)
   - provinceCode (Unique)
   - provinceName

2. **District** (Location)
   - id (PK)
   - districtName
   - province_id (FK)

3. **Borrower**
   - id (PK)
   - firstName
   - lastName
   - nationalId (Unique)
   - phoneNumber
   - district_id (FK)

4. **BorrowerProfile**
   - id (PK)
   - occupation
   - monthlyIncome
   - address
   - notes
   - borrower_id (FK, Unique)

5. **Loan**
   - id (PK)
   - loanAmount
   - interestRate
   - durationMonths
   - balance
   - disbursementDate
   - nextPaymentDate
   - status
   - borrower_id (FK)

6. **Guarantor**
   - id (PK)
   - firstName
   - lastName
   - nationalId (Unique)
   - phoneNumber
   - occupation

7. **borrower_guarantor** (Join Table for Many-to-Many)
   - borrower_id (FK)
   - guarantor_id (FK)

### Relationship Logic:
- **Province → District**: One-to-Many (One province has many districts)
- **District → Borrower**: One-to-Many (One district has many borrowers)
- **Borrower → BorrowerProfile**: One-to-One (Each borrower has one profile)
- **Borrower → Loan**: One-to-Many (One borrower can have multiple loans)
- **Borrower ↔ Guarantor**: Many-to-Many (Borrowers can have multiple guarantors, guarantors can guarantee multiple borrowers)

---

## 2. IMPLEMENTATION OF SAVING LOCATION (2 Marks)

### Files: ProvinceService.java, DistrictService.java

**Province Saving Logic:**
```java
public Province saveProvince(Province province) {
    if (provinceRepository.existsByProvinceCode(province.getProvinceCode())) {
        throw new RuntimeException("Province with code already exists");
    }
    return provinceRepository.save(province);
}
```

**Explanation:**
- Data is stored using JPA's `save()` method
- Before saving, we check if the province code already exists using `existsByProvinceCode()`
- The Province entity has a One-to-Many relationship with District
- When saving a Province, JPA automatically manages the relationship through the `@OneToMany` annotation
- The `cascade = CascadeType.ALL` ensures that when we save/update a Province, related Districts are also saved/updated

**District Saving Logic:**
```java
public District saveDistrict(District district) {
    if (districtRepository.existsByDistrictName(district.getDistrictName())) {
        throw new RuntimeException("District already exists");
    }
    return districtRepository.save(district);
}
```

**Explanation:**
- District has a Many-to-One relationship with Province via `province_id` foreign key
- When saving a District, we must provide an existing Province object
- JPA automatically handles the foreign key relationship through `@ManyToOne` and `@JoinColumn`

---

## 3. SORTING AND PAGINATION (5 Marks)

### Files: BorrowerService.java, BorrowerRepository.java

**Sorting Implementation:**
```java
public List<Borrower> getAllBorrowersSorted(String sortBy, String direction) {
    Sort sort = direction.equalsIgnoreCase("desc") 
        ? Sort.by(sortBy).descending() 
        : Sort.by(sortBy).ascending();
    return borrowerRepository.findAll(sort);
}
```

**Explanation:**
- Uses Spring Data JPA's `Sort` class
- `Sort.by(sortBy)` creates a Sort object for the specified field
- `.ascending()` or `.descending()` sets the sort direction
- The repository's `findAll(Sort sort)` method applies the sorting

**Pagination Implementation:**
```java
public Page<Borrower> getAllBorrowersPaginated(int page, int size) {
    Pageable pageable = PageRequest.of(page, size);
    return borrowerRepository.findAll(pageable);
}
```

**Explanation:**
- Uses Spring Data JPA's `Pageable` interface
- `PageRequest.of(page, size)` creates a Pageable object
  - `page`: Zero-based page index (0 = first page)
  - `size`: Number of records per page
- Returns a `Page<Borrower>` object containing:
  - Content (list of borrowers for current page)
  - Total elements
  - Total pages
  - Current page number
  - Has next/previous page indicators

**Performance Benefits:**
- Reduces memory usage by loading only required records
- Improves response time by limiting database queries
- Reduces network bandwidth by sending smaller payloads
- Better user experience with faster page loads

**Combined Sorting and Pagination:**
```java
public Page<Borrower> getAllBorrowersSortedAndPaginated(int page, int size, String sortBy, String direction) {
    Sort sort = direction.equalsIgnoreCase("desc") 
        ? Sort.by(sortBy).descending() 
        : Sort.by(sortBy).ascending();
    Pageable pageable = PageRequest.of(page, size, sort);
    return borrowerRepository.findAll(pageable);
}
```

**Explanation:**
- Combines both sorting and pagination
- `PageRequest.of(page, size, sort)` creates a Pageable with sorting
- Results are both sorted and paginated in a single query

---

## 4. MANY-TO-MANY RELATIONSHIP (3 Marks)

### Files: Borrower.java, Guarantor.java

**Implementation in Borrower Entity:**
```java
@ManyToMany
@JoinTable(
    name = "borrower_guarantor",
    joinColumns = @JoinColumn(name = "borrower_id"),
    inverseJoinColumns = @JoinColumn(name = "guarantor_id")
)
private List<Guarantor> guarantors;
```

**Implementation in Guarantor Entity:**
```java
@ManyToMany(mappedBy = "guarantors")
private List<Borrower> borrowers;
```

**Explanation:**
- **Join Table:** `borrower_guarantor` is automatically created by JPA
- **Join Table Structure:**
  - `borrower_id`: Foreign key referencing Borrower table
  - `guarantor_id`: Foreign key referencing Guarantor table
  - Composite primary key (borrower_id, guarantor_id)
- **@JoinTable:** Defines the join table name and column mappings
  - `joinColumns`: Column in join table that references the owning entity (Borrower)
  - `inverseJoinColumns`: Column in join table that references the inverse entity (Guarantor)
- **mappedBy:** In Guarantor entity, indicates that Borrower is the owner of the relationship
- **Relationship Logic:** 
  - One borrower can have multiple guarantors
  - One guarantor can guarantee multiple borrowers
  - The join table manages the many-to-many association

---

## 5. ONE-TO-MANY RELATIONSHIP (2 Marks)

### Files: Province.java, District.java, Borrower.java, Loan.java

**Example 1: Province → District**

**Province Entity:**
```java
@OneToMany(mappedBy = "province", cascade = CascadeType.ALL)
private List<District> districts;
```

**District Entity:**
```java
@ManyToOne
@JoinColumn(name = "province_id", nullable = false)
private Province province;
```

**Explanation:**
- **One-to-Many:** One Province has many Districts
- **Foreign Key:** `province_id` in District table references Province table
- **@JoinColumn:** Specifies the foreign key column name
- **mappedBy:** Indicates that District entity owns the relationship (has the foreign key)
- **cascade = CascadeType.ALL:** Operations on Province cascade to Districts

**Example 2: Borrower → Loan**

**Borrower Entity:**
```java
@OneToMany(mappedBy = "borrower", cascade = CascadeType.ALL)
private List<Loan> loans;
```

**Loan Entity:**
```java
@ManyToOne
@JoinColumn(name = "borrower_id", nullable = false)
private Borrower borrower;
```

**Explanation:**
- One Borrower can have multiple Loans
- `borrower_id` foreign key in Loan table references Borrower
- When a borrower is deleted, all their loans are also deleted (cascade)

---

## 6. ONE-TO-ONE RELATIONSHIP (2 Marks)

### Files: Borrower.java, BorrowerProfile.java

**Borrower Entity:**
```java
@OneToOne(mappedBy = "borrower", cascade = CascadeType.ALL)
private BorrowerProfile profile;
```

**BorrowerProfile Entity:**
```java
@OneToOne
@JoinColumn(name = "borrower_id", unique = true, nullable = false)
private Borrower borrower;
```

**Explanation:**
- **One-to-One:** Each Borrower has exactly one BorrowerProfile
- **Foreign Key:** `borrower_id` in BorrowerProfile table references Borrower
- **unique = true:** Ensures one-to-one constraint (each borrower_id appears only once)
- **mappedBy:** Indicates BorrowerProfile owns the relationship
- **Relationship Logic:**
  - BorrowerProfile stores additional information about the borrower
  - Separates core borrower data from extended profile information
  - The foreign key is in BorrowerProfile table

---

## 7. EXISTBY() METHOD (2 Marks)

### Files: ProvinceRepository.java, BorrowerRepository.java

**Implementation:**
```java
// In ProvinceRepository
boolean existsByProvinceCode(String provinceCode);
boolean existsByProvinceName(String provinceName);

// In BorrowerRepository
boolean existsByNationalId(String nationalId);
```

**Usage in Service:**
```java
public Province saveProvince(Province province) {
    if (provinceRepository.existsByProvinceCode(province.getProvinceCode())) {
        throw new RuntimeException("Province already exists");
    }
    return provinceRepository.save(province);
}
```

**Explanation:**
- **existBy()** is a Spring Data JPA query method
- **How it works:**
  - Spring Data JPA parses the method name
  - `existsBy` indicates a boolean return checking existence
  - `ProvinceCode` specifies the field to check
  - Generates SQL: `SELECT COUNT(*) > 0 FROM provinces WHERE province_code = ?`
- **Benefits:**
  - More efficient than fetching entire entity
  - Returns boolean (true if exists, false otherwise)
  - Prevents duplicate entries
  - Used for validation before saving

---

## 8. RETRIEVE USERS BY PROVINCE (4 Marks)

### Files: BorrowerRepository.java, BorrowerService.java

**Repository Implementation:**
```java
// By Province Code
@Query("SELECT b FROM Borrower b WHERE b.district.province.provinceCode = :provinceCode")
List<Borrower> findAllByProvinceCode(@Param("provinceCode") String provinceCode);

// By Province Name
@Query("SELECT b FROM Borrower b WHERE b.district.province.provinceName = :provinceName")
List<Borrower> findAllByProvinceName(@Param("provinceName") String provinceName);
```

**Service Implementation:**
```java
public List<Borrower> getBorrowersByProvinceCode(String provinceCode) {
    return borrowerRepository.findAllByProvinceCode(provinceCode);
}

public List<Borrower> getBorrowersByProvinceName(String provinceName) {
    return borrowerRepository.findAllByProvinceName(provinceName);
}
```

**Query Logic Explanation:**
- **JPQL Query:** Uses Java Persistence Query Language
- **Navigation:** `b.district.province.provinceCode`
  - Starts from Borrower (b)
  - Navigates to District (b.district)
  - Navigates to Province (b.district.province)
  - Accesses provinceCode field
- **@Query:** Custom JPQL query annotation
- **@Param:** Binds method parameter to query parameter
- **Generated SQL:**
```sql
SELECT b.* FROM borrowers b
JOIN districts d ON b.district_id = d.id
JOIN provinces p ON d.province_id = p.id
WHERE p.province_code = ?
```

**Controller Endpoints:**
```
GET /api/borrowers/province/code/{provinceCode}
GET /api/borrowers/province/name/{provinceName}
```

---

## API ENDPOINTS

### Province Endpoints
- `POST /api/provinces` - Create province
- `GET /api/provinces` - Get all provinces
- `GET /api/provinces/code/{code}` - Get province by code
- `GET /api/provinces/name/{name}` - Get province by name
- `GET /api/provinces/exists/{code}` - Check if province exists

### District Endpoints
- `POST /api/districts` - Create district
- `GET /api/districts` - Get all districts

### Borrower Endpoints
- `POST /api/borrowers` - Create borrower
- `GET /api/borrowers` - Get all borrowers
- `GET /api/borrowers/sorted?sortBy=firstName&direction=asc` - Get sorted borrowers
- `GET /api/borrowers/paginated?page=0&size=10` - Get paginated borrowers
- `GET /api/borrowers/sorted-paginated?page=0&size=10&sortBy=firstName&direction=asc` - Combined
- `GET /api/borrowers/province/code/{provinceCode}` - Get borrowers by province code
- `GET /api/borrowers/province/name/{provinceName}` - Get borrowers by province name

### Loan Endpoints
- `POST /api/loans` - Create loan
- `GET /api/loans` - Get all loans
- `GET /api/loans/paginated?page=0&size=10&sortBy=disbursementDate` - Get paginated loans

### Guarantor Endpoints
- `POST /api/guarantors` - Create guarantor
- `GET /api/guarantors` - Get all guarantors

---

## SETUP INSTRUCTIONS

### Prerequisites
- Java 17 or higher
- Maven 3.6+
- MySQL 8.0+

### Database Setup
1. Install MySQL
2. Create database (automatic with configuration):
```sql
CREATE DATABASE microloan_db;
```

### Application Setup
1. Update `application.properties` with your MySQL credentials
2. Run the application:
```bash
mvn clean install
mvn spring-boot:run
```

### Testing with Postman

**1. Create Province:**
```json
POST http://localhost:8080/api/provinces
{
    "provinceCode": "KGL",
    "provinceName": "Kigali"
}
```

**2. Create District:**
```json
POST http://localhost:8080/api/districts
{
    "districtName": "Gasabo",
    "province": {
        "id": 1
    }
}
```

**3. Create Guarantor:**
```json
POST http://localhost:8080/api/guarantors
{
    "firstName": "Jean",
    "lastName": "Mukiza",
    "nationalId": "1199980012345678",
    "phoneNumber": "0788123456",
    "occupation": "Teacher"
}
```

**4. Create Borrower:**
```json
POST http://localhost:8080/api/borrowers
{
    "firstName": "Alice",
    "lastName": "Uwase",
    "nationalId": "1199880012345678",
    "phoneNumber": "0788888888",
    "district": {
        "id": 1
    },
    "guarantors": [
        {
            "id": 1
        }
    ]
}
```

**5. Create Loan:**
```json
POST http://localhost:8080/api/loans
{
    "loanAmount": 500000,
    "interestRate": 12.5,
    "durationMonths": 12,
    "balance": 500000,
    "disbursementDate": "2025-02-01",
    "nextPaymentDate": "2025-03-01",
    "status": "ACTIVE",
    "borrower": {
        "id": 1
    }
}
```

**6. Get Borrowers by Province Code:**
```
GET http://localhost:8080/api/borrowers/province/code/KGL
```

**7. Get Sorted and Paginated Borrowers:**
```
GET http://localhost:8080/api/borrowers/sorted-paginated?page=0&size=5&sortBy=firstName&direction=asc
```

---

## VIVA-VOCE PREPARATION

### Key Concepts to Explain:

1. **JPA (Java Persistence API)**
   - ORM framework for mapping Java objects to database tables
   - Manages entity lifecycle and relationships

2. **Spring Data JPA**
   - Simplifies data access layer
   - Provides repository interfaces with built-in CRUD operations
   - Supports query derivation from method names

3. **Cascade Types**
   - ALL: All operations cascade
   - PERSIST: Save operations cascade
   - MERGE: Update operations cascade
   - REMOVE: Delete operations cascade

4. **Fetch Types**
   - LAZY: Load related entities only when accessed
   - EAGER: Load related entities immediately

5. **@JoinColumn vs @JoinTable**
   - @JoinColumn: For One-to-Many and Many-to-One (foreign key in child table)
   - @JoinTable: For Many-to-Many (separate join table)

---

## PROJECT STRUCTURE
```
microloan-management/
├── src/main/java/rw/auca/microloan/
│   ├── model/
│   │   ├── Province.java
│   │   ├── District.java
│   │   ├── Borrower.java
│   │   ├── BorrowerProfile.java
│   │   ├── Loan.java
│   │   └── Guarantor.java
│   ├── repository/
│   │   ├── ProvinceRepository.java
│   │   ├── DistrictRepository.java
│   │   ├── BorrowerRepository.java
│   │   ├── BorrowerProfileRepository.java
│   │   ├── LoanRepository.java
│   │   └── GuarantorRepository.java
│   ├── service/
│   │   ├── ProvinceService.java
│   │   ├── DistrictService.java
│   │   ├── BorrowerService.java
│   │   ├── LoanService.java
│   │   └── GuarantorService.java
│   ├── controller/
│   │   ├── ProvinceController.java
│   │   ├── DistrictController.java
│   │   ├── BorrowerController.java
│   │   ├── LoanController.java
│   │   └── GuarantorController.java
│   └── MicroloanManagementApplication.java
├── src/main/resources/
│   └── application.properties
└── pom.xml
```

---

## CONCLUSION

This Microloan Management System demonstrates all required functionalities:
✅ 6 tables with clear ERD
✅ Location saving with relationship handling
✅ Sorting and Pagination implementation
✅ Many-to-Many relationship (Borrower-Guarantor)
✅ One-to-Many relationship (Province-District, Borrower-Loan)
✅ One-to-One relationship (Borrower-BorrowerProfile)
✅ existBy() method implementation
✅ Province-based user retrieval (by code and name)

All implementations include detailed explanations of the logic and Spring Data JPA mechanisms.
