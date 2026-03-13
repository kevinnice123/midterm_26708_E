# QUICK REFERENCE CHEAT SHEET

## Student Info
**Name:** Niyomugabo Nice Kevin | **ID:** 26708

---

## 1. ERD - 6 TABLES (3 Marks)

**Tables:** Province, District, Borrower, BorrowerProfile, Loan, Guarantor

**Relationships:**
- Province → District (1:N)
- District → Borrower (1:N)
- Borrower ↔ BorrowerProfile (1:1)
- Borrower → Loan (1:N)
- Borrower ↔ Guarantor (N:M)

---

## 2. LOCATION SAVING (2 Marks)

**Province:**
```java
public Province saveProvince(Province province) {
    if (provinceRepository.existsByProvinceCode(province.getProvinceCode())) {
        throw new RuntimeException("Province already exists");
    }
    return provinceRepository.save(province);
}
```

**Key Points:**
- Uses JPA save() method
- Validates with existBy() before saving
- Cascade operations handle related entities
- Foreign keys managed by @JoinColumn

---

## 3. SORTING & PAGINATION (5 Marks)

**Sorting:**
```java
Sort sort = Sort.by(sortBy).ascending(); // or .descending()
return repository.findAll(sort);
```

**Pagination:**
```java
Pageable pageable = PageRequest.of(page, size);
return repository.findAll(pageable);
```

**Combined:**
```java
Pageable pageable = PageRequest.of(page, size, sort);
```

**Performance Benefits:**
- Reduces memory usage
- Faster queries (LIMIT/OFFSET)
- Better network performance
- Improved user experience

---

## 4. MANY-TO-MANY (3 Marks)

**Borrower Entity:**
```java
@ManyToMany
@JoinTable(
    name = "borrower_guarantor",
    joinColumns = @JoinColumn(name = "borrower_id"),
    inverseJoinColumns = @JoinColumn(name = "guarantor_id")
)
private List<Guarantor> guarantors;
```

**Guarantor Entity:**
```java
@ManyToMany(mappedBy = "guarantors")
private List<Borrower> borrowers;
```

**Join Table:** borrower_guarantor (borrower_id, guarantor_id)

---

## 5. ONE-TO-MANY (2 Marks)

**Province (One):**
```java
@OneToMany(mappedBy = "province", cascade = CascadeType.ALL)
private List<District> districts;
```

**District (Many):**
```java
@ManyToOne
@JoinColumn(name = "province_id", nullable = false)
private Province province;
```

**Foreign Key:** province_id in District table

---

## 6. ONE-TO-ONE (2 Marks)

**Borrower:**
```java
@OneToOne(mappedBy = "borrower", cascade = CascadeType.ALL)
private BorrowerProfile profile;
```

**BorrowerProfile:**
```java
@OneToOne
@JoinColumn(name = "borrower_id", unique = true, nullable = false)
private Borrower borrower;
```

**Key:** unique = true ensures 1:1 constraint

---

## 7. EXISTBY() METHOD (2 Marks)

**Repository:**
```java
boolean existsByProvinceCode(String provinceCode);
```

**How it works:**
- Spring Data JPA parses method name
- Generates: SELECT COUNT(*) > 0 FROM provinces WHERE province_code = ?
- Returns boolean (true/false)
- Used for validation before saving

---

## 8. PROVINCE QUERIES (4 Marks)

**By Code:**
```java
@Query("SELECT b FROM Borrower b WHERE b.district.province.provinceCode = :provinceCode")
List<Borrower> findAllByProvinceCode(@Param("provinceCode") String provinceCode);
```

**By Name:**
```java
@Query("SELECT b FROM Borrower b WHERE b.district.province.provinceName = :provinceName")
List<Borrower> findAllByProvinceName(@Param("provinceName") String provinceName);
```

**Navigation:** b.district.province.provinceCode
**Generated SQL:** Joins borrowers → districts → provinces

---

## API ENDPOINTS QUICK LIST

### Province
- POST /api/provinces
- GET /api/provinces
- GET /api/provinces/code/{code}
- GET /api/provinces/exists/{code}

### Borrower
- POST /api/borrowers
- GET /api/borrowers/sorted?sortBy=firstName&direction=asc
- GET /api/borrowers/paginated?page=0&size=10
- GET /api/borrowers/province/code/{code}
- GET /api/borrowers/province/name/{name}

### Loan
- POST /api/loans
- GET /api/loans/paginated?page=0&size=10

---

## KEY ANNOTATIONS

| Annotation | Purpose |
|------------|---------|
| @Entity | Marks class as JPA entity |
| @Table | Specifies table name |
| @Id | Primary key |
| @GeneratedValue | Auto-increment |
| @Column | Column properties |
| @OneToMany | One-to-many relationship |
| @ManyToOne | Many-to-one relationship |
| @OneToOne | One-to-one relationship |
| @ManyToMany | Many-to-many relationship |
| @JoinColumn | Foreign key column |
| @JoinTable | Join table for M:N |
| @Query | Custom JPQL query |

---

## CASCADE TYPES

- **ALL:** All operations cascade
- **PERSIST:** Save cascades
- **MERGE:** Update cascades
- **REMOVE:** Delete cascades

---

## TESTING ORDER

1. Create Provinces
2. Check existence (existBy)
3. Create Districts
4. Create Guarantors
5. Create Borrowers (with Guarantors)
6. Create Loans
7. Test sorting
8. Test pagination
9. Test province queries

---

## SAMPLE TEST DATA

**Province:**
```json
{"provinceCode": "KGL", "provinceName": "Kigali"}
```

**District:**
```json
{"districtName": "Gasabo", "province": {"id": 1}}
```

**Borrower:**
```json
{
    "firstName": "Alice",
    "lastName": "Uwase",
    "nationalId": "1199880012345678",
    "phoneNumber": "0788888888",
    "district": {"id": 1},
    "guarantors": [{"id": 1}]
}
```

**Loan:**
```json
{
    "loanAmount": 500000,
    "interestRate": 12.5,
    "durationMonths": 12,
    "balance": 500000,
    "disbursementDate": "2025-02-01",
    "status": "ACTIVE",
    "borrower": {"id": 1}
}
```

---

## VIVA-VOCE KEY POINTS

### ERD
- 6 tables with clear relationships
- Covers all relationship types
- Reflects real-world microloan operations

### Location Saving
- Two-level hierarchy (Province → District)
- Cascade operations for automatic management
- Foreign key relationships via @JoinColumn

### Sorting
- Uses Sort class from Spring Data JPA
- Supports ascending/descending
- Applied via findAll(Sort)

### Pagination
- Uses Pageable interface
- PageRequest.of(page, size)
- Returns Page with metadata
- Improves performance significantly

### Many-to-Many
- Join table: borrower_guarantor
- @JoinTable defines structure
- mappedBy indicates owner

### One-to-Many
- Foreign key in "many" side
- @JoinColumn specifies FK
- mappedBy in "one" side

### One-to-One
- unique = true ensures constraint
- Foreign key in one table
- Cascade for automatic operations

### existBy()
- Query derivation method
- Returns boolean
- Efficient existence check
- Used for validation

### Province Queries
- Custom JPQL queries
- Navigation through relationships
- Supports both code and name
- Can be paginated

---

## COMMON QUESTIONS & ANSWERS

**Q: Why pagination?**
A: Reduces memory, faster queries, better performance

**Q: What's the join table?**
A: borrower_guarantor with borrower_id and guarantor_id

**Q: How does existBy work?**
A: Spring parses method name, generates COUNT query

**Q: What's cascade?**
A: Operations on parent propagate to children

**Q: Difference between LAZY and EAGER?**
A: LAZY loads on access, EAGER loads immediately

---

## SETUP COMMANDS

```bash
# Build
mvn clean install

# Run
mvn spring-boot:run

# Test endpoint
curl http://localhost:8080/api/provinces
```

---

## DATABASE VERIFICATION

```sql
-- Check relationships
SELECT b.first_name, d.district_name, p.province_name
FROM borrowers b
JOIN districts d ON b.district_id = d.id
JOIN provinces p ON d.province_id = p.id;

-- Check Many-to-Many
SELECT * FROM borrower_guarantor;
```

---

## MARKS BREAKDOWN

1. ERD (6 tables) - 3 marks ✅
2. Location saving - 2 marks ✅
3. Sorting & Pagination - 5 marks ✅
4. Many-to-Many - 3 marks ✅
5. One-to-Many - 2 marks ✅
6. One-to-One - 2 marks ✅
7. existBy() - 2 marks ✅
8. Province queries - 4 marks ✅
9. Viva-voce - 7 marks

**Total: 30 marks**

---

## CONFIDENCE CHECKLIST

- [ ] All 6 tables created
- [ ] All relationships implemented
- [ ] Location saving works
- [ ] Sorting works
- [ ] Pagination works
- [ ] existBy() implemented
- [ ] Province queries work
- [ ] Can explain all concepts
- [ ] Application runs successfully
- [ ] Test data ready

---

**REMEMBER:** You've built a complete, working system. You understand the concepts. You can explain the logic. You're ready! 🚀
