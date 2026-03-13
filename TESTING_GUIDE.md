# TESTING GUIDE - Microloan Management System

## Testing Order (Follow this sequence)

### Step 1: Create Provinces (Location)

**Endpoint:** `POST http://localhost:8080/api/provinces`

**Test Case 1: Create Kigali Province**
```json
{
    "provinceCode": "KGL",
    "provinceName": "Kigali"
}
```

**Test Case 2: Create Eastern Province**
```json
{
    "provinceCode": "EST",
    "provinceName": "Eastern"
}
```

**Test Case 3: Create Southern Province**
```json
{
    "provinceCode": "STH",
    "provinceName": "Southern"
}
```

**Expected Response:** Status 200, Province object with generated ID

---

### Step 2: Check Province Existence (existBy() method)

**Endpoint:** `GET http://localhost:8080/api/provinces/exists/KGL`

**Expected Response:** `true`

**Endpoint:** `GET http://localhost:8080/api/provinces/exists/INVALID`

**Expected Response:** `false`

---

### Step 3: Create Districts (Location with Relationship)

**Endpoint:** `POST http://localhost:8080/api/districts`

**Test Case 1: Gasabo District**
```json
{
    "districtName": "Gasabo",
    "province": {
        "id": 1
    }
}
```

**Test Case 2: Kicukiro District**
```json
{
    "districtName": "Kicukiro",
    "province": {
        "id": 1
    }
}
```

**Test Case 3: Rwamagana District**
```json
{
    "districtName": "Rwamagana",
    "province": {
        "id": 2
    }
}
```

**Expected Response:** Status 200, District object with province relationship

---

### Step 4: Create Guarantors (for Many-to-Many)

**Endpoint:** `POST http://localhost:8080/api/guarantors`

**Test Case 1: First Guarantor**
```json
{
    "firstName": "Jean",
    "lastName": "Mukiza",
    "nationalId": "1199980012345678",
    "phoneNumber": "0788123456",
    "occupation": "Teacher"
}
```

**Test Case 2: Second Guarantor**
```json
{
    "firstName": "Marie",
    "lastName": "Uwera",
    "nationalId": "1199970012345679",
    "phoneNumber": "0788234567",
    "occupation": "Nurse"
}
```

**Test Case 3: Third Guarantor**
```json
{
    "firstName": "Paul",
    "lastName": "Nkusi",
    "nationalId": "1199960012345680",
    "phoneNumber": "0788345678",
    "occupation": "Engineer"
}
```

---

### Step 5: Create Borrowers (with Many-to-Many Relationship)

**Endpoint:** `POST http://localhost:8080/api/borrowers`

**Test Case 1: Borrower with One Guarantor**
```json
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

**Test Case 2: Borrower with Multiple Guarantors (Many-to-Many)**
```json
{
    "firstName": "Bob",
    "lastName": "Mugisha",
    "nationalId": "1199890012345679",
    "phoneNumber": "0788999999",
    "district": {
        "id": 1
    },
    "guarantors": [
        {
            "id": 1
        },
        {
            "id": 2
        }
    ]
}
```

**Test Case 3: Borrower in Different Province**
```json
{
    "firstName": "Claire",
    "lastName": "Mutesi",
    "nationalId": "1199900012345680",
    "phoneNumber": "0788777777",
    "district": {
        "id": 3
    },
    "guarantors": [
        {
            "id": 3
        }
    ]
}
```

**Test Case 4: More Borrowers for Pagination Testing**
```json
{
    "firstName": "David",
    "lastName": "Habimana",
    "nationalId": "1199910012345681",
    "phoneNumber": "0788666666",
    "district": {
        "id": 2
    },
    "guarantors": [
        {
            "id": 2
        }
    ]
}
```

```json
{
    "firstName": "Emma",
    "lastName": "Ingabire",
    "nationalId": "1199920012345682",
    "phoneNumber": "0788555555",
    "district": {
        "id": 1
    },
    "guarantors": [
        {
            "id": 1
        },
        {
            "id": 3
        }
    ]
}
```

---

### Step 6: Create Loans (One-to-Many Relationship)

**Endpoint:** `POST http://localhost:8080/api/loans`

**Test Case 1: First Loan**
```json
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

**Test Case 2: Second Loan (Same Borrower - One-to-Many)**
```json
{
    "loanAmount": 300000,
    "interestRate": 10.0,
    "durationMonths": 6,
    "balance": 300000,
    "disbursementDate": "2025-01-15",
    "nextPaymentDate": "2025-02-15",
    "status": "ACTIVE",
    "borrower": {
        "id": 1
    }
}
```

**Test Case 3: Loan for Different Borrower**
```json
{
    "loanAmount": 1000000,
    "interestRate": 15.0,
    "durationMonths": 24,
    "balance": 1000000,
    "disbursementDate": "2025-01-01",
    "nextPaymentDate": "2025-02-01",
    "status": "ACTIVE",
    "borrower": {
        "id": 2
    }
}
```

**Test Case 4: Completed Loan**
```json
{
    "loanAmount": 200000,
    "interestRate": 8.0,
    "durationMonths": 12,
    "balance": 0,
    "disbursementDate": "2024-02-01",
    "nextPaymentDate": null,
    "status": "COMPLETED",
    "borrower": {
        "id": 3
    }
}
```

---

### Step 7: Test Sorting Functionality

**Endpoint:** `GET http://localhost:8080/api/borrowers/sorted`

**Test Case 1: Sort by First Name Ascending**
```
GET http://localhost:8080/api/borrowers/sorted?sortBy=firstName&direction=asc
```

**Test Case 2: Sort by First Name Descending**
```
GET http://localhost:8080/api/borrowers/sorted?sortBy=firstName&direction=desc
```

**Test Case 3: Sort by Last Name**
```
GET http://localhost:8080/api/borrowers/sorted?sortBy=lastName&direction=asc
```

**Expected Response:** List of borrowers sorted according to parameters

---

### Step 8: Test Pagination Functionality

**Endpoint:** `GET http://localhost:8080/api/borrowers/paginated`

**Test Case 1: First Page (2 items per page)**
```
GET http://localhost:8080/api/borrowers/paginated?page=0&size=2
```

**Expected Response:**
```json
{
    "content": [...],  // 2 borrowers
    "totalElements": 5,
    "totalPages": 3,
    "number": 0,
    "size": 2,
    "first": true,
    "last": false
}
```

**Test Case 2: Second Page**
```
GET http://localhost:8080/api/borrowers/paginated?page=1&size=2
```

**Test Case 3: Large Page Size**
```
GET http://localhost:8080/api/borrowers/paginated?page=0&size=10
```

---

### Step 9: Test Combined Sorting and Pagination

**Endpoint:** `GET http://localhost:8080/api/borrowers/sorted-paginated`

**Test Case 1: Sorted and Paginated**
```
GET http://localhost:8080/api/borrowers/sorted-paginated?page=0&size=3&sortBy=firstName&direction=asc
```

**Expected Response:** Page with 3 borrowers sorted by firstName ascending

---

### Step 10: Test Province-Based Queries

**Endpoint 1:** `GET http://localhost:8080/api/borrowers/province/code/{provinceCode}`

**Test Case 1: Get Borrowers from Kigali by Code**
```
GET http://localhost:8080/api/borrowers/province/code/KGL
```

**Expected Response:** List of borrowers from Kigali province (Alice, Bob, David, Emma)

**Test Case 2: Get Borrowers from Eastern by Code**
```
GET http://localhost:8080/api/borrowers/province/code/EST
```

**Expected Response:** List of borrowers from Eastern province (Claire)

**Endpoint 2:** `GET http://localhost:8080/api/borrowers/province/name/{provinceName}`

**Test Case 3: Get Borrowers from Kigali by Name**
```
GET http://localhost:8080/api/borrowers/province/name/Kigali
```

**Expected Response:** Same as Test Case 1

**Test Case 4: Paginated Province Query**
```
GET http://localhost:8080/api/borrowers/province/code/KGL/paginated?page=0&size=2
```

**Expected Response:** Paginated list of borrowers from Kigali

---

### Step 11: Test One-to-One Relationship (BorrowerProfile)

**Note:** BorrowerProfile is created automatically with cascade, but you can test by retrieving borrower details.

**Endpoint:** `GET http://localhost:8080/api/borrowers`

**Expected Response:** Borrowers with their profiles (if profiles were created)

---

### Step 12: Test Loan Pagination

**Endpoint:** `GET http://localhost:8080/api/loans/paginated`

**Test Case:**
```
GET http://localhost:8080/api/loans/paginated?page=0&size=2&sortBy=disbursementDate
```

**Expected Response:** Paginated loans sorted by disbursement date

---

## Error Testing

### Test Duplicate Prevention (existBy() method)

**Test Case 1: Duplicate Province Code**
```json
POST http://localhost:8080/api/provinces
{
    "provinceCode": "KGL",
    "provinceName": "Kigali City"
}
```

**Expected Response:** Status 500, Error message "Province with code KGL already exists"

**Test Case 2: Duplicate Borrower National ID**
```json
POST http://localhost:8080/api/borrowers
{
    "firstName": "Test",
    "lastName": "User",
    "nationalId": "1199880012345678",
    "phoneNumber": "0788000000",
    "district": {"id": 1}
}
```

**Expected Response:** Error message "Borrower with this National ID already exists"

---

## Verification Queries

### Get All Data

1. **All Provinces:** `GET http://localhost:8080/api/provinces`
2. **All Districts:** `GET http://localhost:8080/api/districts`
3. **All Borrowers:** `GET http://localhost:8080/api/borrowers`
4. **All Loans:** `GET http://localhost:8080/api/loans`
5. **All Guarantors:** `GET http://localhost:8080/api/guarantors`

---

## Database Verification

After running all tests, verify in MySQL:

```sql
-- Check all tables
SHOW TABLES;

-- Verify Province data
SELECT * FROM provinces;

-- Verify District with Province relationship
SELECT d.*, p.province_name 
FROM districts d 
JOIN provinces p ON d.province_id = p.id;

-- Verify Borrower with District and Province
SELECT b.first_name, b.last_name, d.district_name, p.province_name
FROM borrowers b
JOIN districts d ON b.district_id = d.id
JOIN provinces p ON d.province_id = p.id;

-- Verify Many-to-Many relationship
SELECT b.first_name AS borrower, g.first_name AS guarantor
FROM borrower_guarantor bg
JOIN borrowers b ON bg.borrower_id = b.id
JOIN guarantors g ON bg.guarantor_id = g.id;

-- Verify One-to-Many (Borrower-Loan)
SELECT b.first_name, COUNT(l.id) AS loan_count
FROM borrowers b
LEFT JOIN loans l ON b.id = l.borrower_id
GROUP BY b.id;
```

---

## Testing Checklist

- [ ] Province creation (Location saving)
- [ ] District creation with Province relationship
- [ ] existBy() method for duplicate checking
- [ ] Guarantor creation
- [ ] Borrower creation with Many-to-Many relationship
- [ ] Loan creation with One-to-Many relationship
- [ ] Sorting by different fields
- [ ] Pagination with different page sizes
- [ ] Combined sorting and pagination
- [ ] Province-based queries (by code)
- [ ] Province-based queries (by name)
- [ ] Paginated province queries
- [ ] Error handling for duplicates
- [ ] All relationships verified in database

---

## Performance Testing

Test pagination performance with large datasets:

```
GET /api/borrowers/paginated?page=0&size=10
GET /api/borrowers/paginated?page=0&size=50
GET /api/borrowers/paginated?page=0&size=100
```

Compare response times to demonstrate pagination benefits.

---

## Postman Collection

You can import these requests into Postman by creating a collection with all the endpoints above. Save the collection for easy demonstration during viva-voce.

---

## Expected Results Summary

✅ All provinces saved successfully  
✅ Districts linked to provinces  
✅ Borrowers created with guarantors (Many-to-Many)  
✅ Multiple loans per borrower (One-to-Many)  
✅ Sorting works in both directions  
✅ Pagination returns correct page information  
✅ Province queries return correct borrowers  
✅ Duplicate prevention works  
✅ All relationships visible in database  

---

## Troubleshooting

**Issue:** Foreign key constraint error  
**Solution:** Ensure parent entities (Province, District, Guarantor) are created before child entities

**Issue:** Duplicate key error  
**Solution:** This is expected behavior - demonstrates existBy() validation

**Issue:** Empty results for province query  
**Solution:** Verify province code/name spelling matches exactly

**Issue:** Pagination returns empty content  
**Solution:** Check if page number exceeds total pages
