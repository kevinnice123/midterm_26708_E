# VIVA-VOCE PREPARATION GUIDE

## Student Information
- **Name:** Niyomugabo Nice Kevin
- **Student ID:** 26708

---

## SECTION 1: Entity Relationship Diagram (ERD)

### Q1: Explain your ERD and the relationships between tables.

**Answer:**
My system has 6 main tables:

1. **Province** - Stores location data with province code and name
2. **District** - Stores district information linked to provinces
3. **Borrower** - Stores borrower personal information
4. **BorrowerProfile** - Stores additional borrower details
5. **Loan** - Stores loan information
6. **Guarantor** - Stores guarantor information

**Relationships:**
- Province to District: One-to-Many (one province has many districts)
- District to Borrower: One-to-Many (one district has many borrowers)
- Borrower to BorrowerProfile: One-to-One (each borrower has one profile)
- Borrower to Loan: One-to-Many (one borrower can have multiple loans)
- Borrower to Guarantor: Many-to-Many (borrowers can have multiple guarantors, guarantors can guarantee multiple borrowers)

### Q2: Why did you choose this structure?

**Answer:**
This structure reflects real-world microloan operations:
- Location hierarchy (Province → District) helps organize borrowers geographically
- One-to-One for BorrowerProfile separates core data from extended information
- One-to-Many for Loans allows tracking multiple loans per borrower
- Many-to-Many for Guarantors reflects reality where one person can guarantee multiple borrowers

---

## SECTION 2: Location Saving Implementation

### Q3: How do you save location data and handle relationships?

**Answer:**
I save locations in two levels:

**Province Saving:**
```java
public Province saveProvince(Province province) {
    if (provinceRepository.existsByProvinceCode(province.getProvinceCode())) {
        throw new RuntimeException("Province already exists");
    }
    return provinceRepository.save(province);
}
```

**District Saving:**
```java
public District saveDistrict(District district) {
    if (districtRepository.existsByDistrictName(district.getDistrictName())) {
        throw new RuntimeException("District already exists");
    }
    return districtRepository.save(district);
}
```

**Relationship Handling:**
- District has a `@ManyToOne` annotation with Province
- When saving District, I provide the Province ID in the request
- JPA automatically creates the foreign key relationship
- The `@JoinColumn(name = "province_id")` specifies the foreign key column

### Q4: What happens when you save a Province with Districts?

**Answer:**
With `cascade = CascadeType.ALL` on the Province entity:
- When I save a Province, all associated Districts are automatically saved
- When I update a Province, changes cascade to Districts
- When I delete a Province, all its Districts are also deleted
- This maintains referential integrity automatically

---

## SECTION 3: Sorting and Pagination

### Q5: How did you implement sorting?

**Answer:**
I use Spring Data JPA's Sort class:

```java
public List<Borrower> getAllBorrowersSorted(String sortBy, String direction) {
    Sort sort = direction.equalsIgnoreCase("desc") 
        ? Sort.by(sortBy).descending() 
        : Sort.by(sortBy).ascending();
    return borrowerRepository.findAll(sort);
}
```

**Explanation:**
- `Sort.by(sortBy)` creates a Sort object for the specified field
- `.ascending()` or `.descending()` sets the direction
- The repository's `findAll(Sort)` method applies the sorting
- Spring Data JPA translates this to SQL ORDER BY clause

### Q6: How did you implement pagination?

**Answer:**
I use Spring Data JPA's Pageable interface:

```java
public Page<Borrower> getAllBorrowersPaginated(int page, int size) {
    Pageable pageable = PageRequest.of(page, size);
    return borrowerRepository.findAll(pageable);
}
```

**Explanation:**
- `PageRequest.of(page, size)` creates a Pageable object
- `page` is zero-based (0 = first page)
- `size` is the number of records per page
- Returns a `Page` object with content and metadata

### Q7: How does pagination improve performance?

**Answer:**
Pagination improves performance in several ways:

1. **Reduced Memory Usage:** Only loads required records into memory instead of all records
2. **Faster Database Queries:** Uses SQL LIMIT and OFFSET to fetch only needed rows
3. **Better Network Performance:** Smaller response payloads reduce bandwidth usage
4. **Improved User Experience:** Faster page loads and responsive interface
5. **Scalability:** System can handle large datasets without performance degradation

**Example:** If we have 10,000 borrowers:
- Without pagination: Loads all 10,000 records (slow, memory-intensive)
- With pagination (size=10): Loads only 10 records per request (fast, efficient)

### Q8: Can you combine sorting and pagination?

**Answer:**
Yes, I implemented combined sorting and pagination:

```java
public Page<Borrower> getAllBorrowersSortedAndPaginated(
    int page, int size, String sortBy, String direction) {
    Sort sort = direction.equalsIgnoreCase("desc") 
        ? Sort.by(sortBy).descending() 
        : Sort.by(sortBy).ascending();
    Pageable pageable = PageRequest.of(page, size, sort);
    return borrowerRepository.findAll(pageable);
}
```

This creates a Pageable with both pagination and sorting parameters.

---

## SECTION 4: Many-to-Many Relationship

### Q9: Explain your Many-to-Many relationship implementation.

**Answer:**
I implemented Many-to-Many between Borrower and Guarantor:

**In Borrower Entity:**
```java
@ManyToMany
@JoinTable(
    name = "borrower_guarantor",
    joinColumns = @JoinColumn(name = "borrower_id"),
    inverseJoinColumns = @JoinColumn(name = "guarantor_id")
)
private List<Guarantor> guarantors;
```

**In Guarantor Entity:**
```java
@ManyToMany(mappedBy = "guarantors")
private List<Borrower> borrowers;
```

### Q10: Explain the join table structure.

**Answer:**
The join table `borrower_guarantor` has:
- `borrower_id`: Foreign key to borrowers table
- `guarantor_id`: Foreign key to guarantors table
- Composite primary key (borrower_id, guarantor_id)

**How it works:**
- `@JoinTable` annotation creates the join table
- `joinColumns` specifies the column for the owning side (Borrower)
- `inverseJoinColumns` specifies the column for the inverse side (Guarantor)
- `mappedBy` in Guarantor indicates Borrower owns the relationship
- JPA automatically manages insertions and deletions in the join table

### Q11: Why use Many-to-Many here?

**Answer:**
In real-world scenarios:
- One borrower may need multiple guarantors for different loans
- One guarantor may guarantee multiple borrowers
- This flexibility is captured by Many-to-Many relationship

---

## SECTION 5: One-to-Many Relationship

### Q12: Explain your One-to-Many relationship implementation.

**Answer:**
I have two One-to-Many relationships:

**Example 1: Province → District**

In Province:
```java
@OneToMany(mappedBy = "province", cascade = CascadeType.ALL)
private List<District> districts;
```

In District:
```java
@ManyToOne
@JoinColumn(name = "province_id", nullable = false)
private Province province;
```

**Example 2: Borrower → Loan**

In Borrower:
```java
@OneToMany(mappedBy = "borrower", cascade = CascadeType.ALL)
private List<Loan> loans;
```

In Loan:
```java
@ManyToOne
@JoinColumn(name = "borrower_id", nullable = false)
private Borrower borrower;
```

### Q13: Explain the foreign key usage.

**Answer:**
- The foreign key is stored in the "Many" side (District, Loan)
- `@JoinColumn(name = "province_id")` specifies the foreign key column name
- `nullable = false` makes the relationship mandatory
- `mappedBy` in the "One" side indicates which field owns the relationship
- The foreign key creates referential integrity in the database

---

## SECTION 6: One-to-One Relationship

### Q14: Explain your One-to-One relationship implementation.

**Answer:**
I implemented One-to-One between Borrower and BorrowerProfile:

**In Borrower:**
```java
@OneToOne(mappedBy = "borrower", cascade = CascadeType.ALL)
private BorrowerProfile profile;
```

**In BorrowerProfile:**
```java
@OneToOne
@JoinColumn(name = "borrower_id", unique = true, nullable = false)
private Borrower borrower;
```

### Q15: How are the entities connected?

**Answer:**
- BorrowerProfile has a foreign key `borrower_id` referencing Borrower
- `unique = true` ensures one-to-one constraint (each borrower_id appears only once)
- `mappedBy = "borrower"` indicates BorrowerProfile owns the relationship
- `cascade = CascadeType.ALL` means operations on Borrower cascade to Profile
- When I save a Borrower with a Profile, both are saved automatically

### Q16: Why separate Borrower and BorrowerProfile?

**Answer:**
Separation provides:
1. **Better Organization:** Core data vs. extended information
2. **Performance:** Can load Borrower without Profile (lazy loading)
3. **Flexibility:** Can add more profile fields without changing core Borrower table
4. **Security:** Can control access to sensitive profile information separately

---

## SECTION 7: existBy() Method

### Q17: How does existBy() work in Spring Data JPA?

**Answer:**
existBy() is a query derivation method in Spring Data JPA:

**Implementation:**
```java
boolean existsByProvinceCode(String provinceCode);
boolean existsByNationalId(String nationalId);
```

**How it works:**
1. Spring Data JPA parses the method name
2. `existsBy` indicates a boolean return checking existence
3. `ProvinceCode` specifies the field to check
4. Generates SQL: `SELECT COUNT(*) > 0 FROM provinces WHERE province_code = ?`
5. Returns true if record exists, false otherwise

### Q18: Where do you use existBy() in your project?

**Answer:**
I use existBy() for validation before saving:

```java
public Province saveProvince(Province province) {
    if (provinceRepository.existsByProvinceCode(province.getProvinceCode())) {
        throw new RuntimeException("Province already exists");
    }
    return provinceRepository.save(province);
}
```

**Benefits:**
- Prevents duplicate entries
- More efficient than fetching entire entity
- Provides clear validation logic
- Improves data integrity

---

## SECTION 8: Province-Based Queries

### Q19: How do you retrieve borrowers by province code?

**Answer:**
I use a custom JPQL query:

```java
@Query("SELECT b FROM Borrower b WHERE b.district.province.provinceCode = :provinceCode")
List<Borrower> findAllByProvinceCode(@Param("provinceCode") String provinceCode);
```

**Explanation:**
- JPQL (Java Persistence Query Language) query
- Navigation: `b.district.province.provinceCode`
  - Starts from Borrower (b)
  - Navigates to District (b.district)
  - Navigates to Province (b.district.province)
  - Accesses provinceCode field
- `@Param` binds method parameter to query parameter

### Q20: How do you retrieve borrowers by province name?

**Answer:**
Similar to province code, but using provinceName:

```java
@Query("SELECT b FROM Borrower b WHERE b.district.province.provinceName = :provinceName")
List<Borrower> findAllByProvinceName(@Param("provinceName") String provinceName);
```

### Q21: What SQL is generated for these queries?

**Answer:**
Spring Data JPA generates SQL with joins:

```sql
SELECT b.* 
FROM borrowers b
JOIN districts d ON b.district_id = d.id
JOIN provinces p ON d.province_id = p.id
WHERE p.province_code = ?
```

The query automatically handles the joins through the entity relationships.

### Q22: Can you paginate province-based queries?

**Answer:**
Yes, I implemented paginated versions:

```java
@Query("SELECT b FROM Borrower b WHERE b.district.province.provinceCode = :provinceCode")
Page<Borrower> findAllByProvinceCode(
    @Param("provinceCode") String provinceCode, 
    Pageable pageable
);
```

This combines custom queries with pagination for efficient data retrieval.

---

## SECTION 9: General Spring Boot & JPA Questions

### Q23: What is JPA?

**Answer:**
JPA (Java Persistence API) is a specification for ORM (Object-Relational Mapping) in Java:
- Maps Java objects to database tables
- Manages entity lifecycle (persist, merge, remove, find)
- Provides query capabilities (JPQL, Criteria API)
- Handles relationships between entities
- Hibernate is the most common JPA implementation

### Q24: What is Spring Data JPA?

**Answer:**
Spring Data JPA is a layer on top of JPA that:
- Simplifies data access layer implementation
- Provides repository interfaces with built-in CRUD operations
- Supports query derivation from method names
- Offers pagination and sorting support
- Reduces boilerplate code significantly

### Q25: Explain the difference between @OneToMany and @ManyToOne.

**Answer:**
- **@OneToMany:** Used on the "one" side (e.g., Province has many Districts)
  - Defines a collection (List, Set)
  - Uses `mappedBy` to indicate the owning side
  
- **@ManyToOne:** Used on the "many" side (e.g., District belongs to Province)
  - Defines a single object reference
  - Contains the foreign key (@JoinColumn)
  - Owns the relationship

They work together to create bidirectional relationships.

### Q26: What are cascade types?

**Answer:**
Cascade types define which operations propagate to related entities:

- **CascadeType.ALL:** All operations cascade
- **CascadeType.PERSIST:** Save operations cascade
- **CascadeType.MERGE:** Update operations cascade
- **CascadeType.REMOVE:** Delete operations cascade
- **CascadeType.REFRESH:** Refresh operations cascade
- **CascadeType.DETACH:** Detach operations cascade

Example: With `cascade = CascadeType.ALL` on Province → District, deleting a Province deletes all its Districts.

### Q27: What is the difference between LAZY and EAGER fetching?

**Answer:**
- **LAZY:** Related entities loaded only when accessed
  - Better performance for large datasets
  - Default for @OneToMany and @ManyToMany
  - May cause LazyInitializationException if accessed outside transaction
  
- **EAGER:** Related entities loaded immediately with parent
  - Simpler to use (no lazy loading issues)
  - Default for @ManyToOne and @OneToOne
  - Can cause performance issues with large datasets

### Q28: What is a repository in Spring Data JPA?

**Answer:**
A repository is an interface that provides data access methods:
- Extends JpaRepository or CrudRepository
- Provides built-in methods (save, findAll, findById, delete, etc.)
- Supports custom query methods through naming conventions
- Can use @Query for complex queries
- No implementation needed - Spring Data JPA generates it automatically

### Q29: How does Spring Boot auto-configuration work?

**Answer:**
Spring Boot auto-configuration:
- Automatically configures beans based on classpath dependencies
- Uses @EnableAutoConfiguration annotation
- Configures DataSource, EntityManagerFactory, TransactionManager automatically
- Reads application.properties for configuration
- Can be overridden with custom configurations

### Q30: What is the purpose of @Transactional?

**Answer:**
@Transactional manages database transactions:
- Ensures operations are atomic (all or nothing)
- Automatically commits on success, rolls back on exception
- Manages database connections
- Can be applied to methods or classes
- Spring automatically applies it to repository methods

---

## SECTION 10: Project-Specific Questions

### Q31: Why did you choose MySQL?

**Answer:**
MySQL is suitable for this project because:
- Widely used and well-documented
- Good performance for relational data
- Strong support for foreign keys and constraints
- Easy to set up and use
- Free and open-source

### Q32: How would you handle loan repayments?

**Answer:**
I would add a Repayment entity with One-to-Many relationship to Loan:
- Track payment date, amount, and balance after payment
- Update loan balance after each payment
- Mark loan as COMPLETED when balance reaches zero
- Generate repayment schedule based on loan terms

### Q33: How would you secure this application?

**Answer:**
Security measures would include:
- Spring Security for authentication and authorization
- JWT tokens for API authentication
- Role-based access control (ADMIN, LOAN_OFFICER, VIEWER)
- Password encryption with BCrypt
- Input validation to prevent SQL injection
- HTTPS for secure communication

### Q34: How would you deploy this application?

**Answer:**
Deployment options:
1. **Traditional:** Package as JAR, deploy to server with Java runtime
2. **Docker:** Containerize application and database
3. **Cloud:** Deploy to AWS, Azure, or Google Cloud
4. **Kubernetes:** For scalable, orchestrated deployment

Steps:
- Build with `mvn clean package`
- Configure production database
- Set environment variables
- Run with `java -jar application.jar`

### Q35: What improvements would you make?

**Answer:**
Future improvements:
1. Add authentication and authorization
2. Implement loan repayment tracking
3. Add reporting and analytics
4. Create a frontend (React, Angular, or Vue)
5. Add email notifications for payment reminders
6. Implement loan approval workflow
7. Add audit logging for all operations
8. Create mobile application
9. Add SMS integration for notifications
10. Implement automated interest calculation

---

## DEMONSTRATION TIPS

### Before Viva-Voce:
1. ✅ Ensure MySQL is running
2. ✅ Start the Spring Boot application
3. ✅ Have Postman ready with test requests
4. ✅ Have database client open (MySQL Workbench)
5. ✅ Review all documentation files

### During Demonstration:
1. Show ERD diagram and explain relationships
2. Demonstrate creating Province (location saving)
3. Show existBy() validation by trying to create duplicate
4. Create Districts with Province relationship
5. Create Borrowers with Guarantors (Many-to-Many)
6. Create multiple Loans for one Borrower (One-to-Many)
7. Demonstrate sorting with different fields
8. Show pagination with different page sizes
9. Query borrowers by province code and name
10. Show database tables and relationships

### Key Points to Emphasize:
- Clear understanding of relationships
- Proper use of JPA annotations
- Efficient query implementation
- Performance benefits of pagination
- Data integrity with existBy() validation
- Clean code structure and organization

---

## CONFIDENCE BOOSTERS

Remember:
- You built a complete, working system
- All requirements are implemented
- Your code is well-structured and documented
- You understand the concepts behind the implementation
- You can explain both the "what" and the "why"

Good luck with your viva-voce! 🎓
