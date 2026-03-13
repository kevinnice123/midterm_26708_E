# ENTITY RELATIONSHIP DIAGRAM (ERD)

## Visual Representation

```
┌─────────────────────┐
│     PROVINCE        │
├─────────────────────┤
│ PK: id              │
│     provinceCode    │ (Unique)
│     provinceName    │
└─────────────────────┘
          │
          │ 1
          │
          │ N
          ▼
┌─────────────────────┐
│     DISTRICT        │
├─────────────────────┤
│ PK: id              │
│     districtName    │
│ FK: province_id     │
└─────────────────────┘
          │
          │ 1
          │
          │ N
          ▼
┌─────────────────────┐         ┌─────────────────────┐
│     BORROWER        │◄───1:1──│  BORROWER_PROFILE   │
├─────────────────────┤         ├─────────────────────┤
│ PK: id              │         │ PK: id              │
│     firstName       │         │     occupation      │
│     lastName        │         │     monthlyIncome   │
│     nationalId      │ (Unique)│     address         │
│     phoneNumber     │         │     notes           │
│ FK: district_id     │         │ FK: borrower_id     │ (Unique)
└─────────────────────┘         └─────────────────────┘
          │
          │ 1
          │
          │ N
          ▼
┌─────────────────────┐
│       LOAN          │
├─────────────────────┤
│ PK: id              │
│     loanAmount      │
│     interestRate    │
│     durationMonths  │
│     balance         │
│     disbursementDate│
│     nextPaymentDate │
│     status          │
│ FK: borrower_id     │
└─────────────────────┘


┌─────────────────────┐         ┌──────────────────────┐         ┌─────────────────────┐
│     BORROWER        │◄───N:M──│ BORROWER_GUARANTOR   │───N:M──►│     GUARANTOR       │
├─────────────────────┤         ├──────────────────────┤         ├─────────────────────┤
│ PK: id              │         │ FK: borrower_id      │         │ PK: id              │
│     ...             │         │ FK: guarantor_id     │         │     firstName       │
└─────────────────────┘         └──────────────────────┤         │     lastName        │
                                                                  │     nationalId      │ (Unique)
                                                                  │     phoneNumber     │
                                                                  │     occupation      │
                                                                  └─────────────────────┘
```

## Relationship Summary

### 1. Province → District (One-to-Many)
- **Cardinality:** 1:N
- **Foreign Key:** district.province_id → province.id
- **Logic:** One province contains multiple districts

### 2. District → Borrower (One-to-Many)
- **Cardinality:** 1:N
- **Foreign Key:** borrower.district_id → district.id
- **Logic:** One district has multiple borrowers

### 3. Borrower → BorrowerProfile (One-to-One)
- **Cardinality:** 1:1
- **Foreign Key:** borrower_profile.borrower_id → borrower.id (Unique)
- **Logic:** Each borrower has exactly one profile

### 4. Borrower → Loan (One-to-Many)
- **Cardinality:** 1:N
- **Foreign Key:** loan.borrower_id → borrower.id
- **Logic:** One borrower can have multiple loans

### 5. Borrower ↔ Guarantor (Many-to-Many)
- **Cardinality:** N:M
- **Join Table:** borrower_guarantor
  - borrower_id (FK → borrower.id)
  - guarantor_id (FK → guarantor.id)
- **Logic:** Borrowers can have multiple guarantors, guarantors can guarantee multiple borrowers

## Database Schema

### Table: provinces
| Column        | Type         | Constraints           |
|---------------|--------------|----------------------|
| id            | BIGINT       | PRIMARY KEY, AUTO_INCREMENT |
| province_code | VARCHAR(255) | UNIQUE, NOT NULL     |
| province_name | VARCHAR(255) | NOT NULL             |

### Table: districts
| Column        | Type         | Constraints           |
|---------------|--------------|----------------------|
| id            | BIGINT       | PRIMARY KEY, AUTO_INCREMENT |
| district_name | VARCHAR(255) | NOT NULL             |
| province_id   | BIGINT       | FOREIGN KEY, NOT NULL |

### Table: borrowers
| Column        | Type         | Constraints           |
|---------------|--------------|----------------------|
| id            | BIGINT       | PRIMARY KEY, AUTO_INCREMENT |
| first_name    | VARCHAR(255) | NOT NULL             |
| last_name     | VARCHAR(255) | NOT NULL             |
| national_id   | VARCHAR(255) | UNIQUE, NOT NULL     |
| phone_number  | VARCHAR(255) | NOT NULL             |
| district_id   | BIGINT       | FOREIGN KEY, NOT NULL |

### Table: borrower_profiles
| Column         | Type         | Constraints           |
|----------------|--------------|----------------------|
| id             | BIGINT       | PRIMARY KEY, AUTO_INCREMENT |
| occupation     | VARCHAR(255) |                      |
| monthly_income | DOUBLE       |                      |
| address        | VARCHAR(255) |                      |
| notes          | VARCHAR(500) |                      |
| borrower_id    | BIGINT       | FOREIGN KEY, UNIQUE, NOT NULL |

### Table: loans
| Column            | Type         | Constraints           |
|-------------------|--------------|----------------------|
| id                | BIGINT       | PRIMARY KEY, AUTO_INCREMENT |
| loan_amount       | DOUBLE       | NOT NULL             |
| interest_rate     | DOUBLE       | NOT NULL             |
| duration_months   | INT          | NOT NULL             |
| balance           | DOUBLE       | NOT NULL             |
| disbursement_date | DATE         | NOT NULL             |
| next_payment_date | DATE         |                      |
| status            | VARCHAR(50)  | ENUM                 |
| borrower_id       | BIGINT       | FOREIGN KEY, NOT NULL |

### Table: guarantors
| Column        | Type         | Constraints           |
|---------------|--------------|----------------------|
| id            | BIGINT       | PRIMARY KEY, AUTO_INCREMENT |
| first_name    | VARCHAR(255) | NOT NULL             |
| last_name     | VARCHAR(255) | NOT NULL             |
| national_id   | VARCHAR(255) | UNIQUE, NOT NULL     |
| phone_number  | VARCHAR(255) | NOT NULL             |
| occupation    | VARCHAR(255) |                      |

### Table: borrower_guarantor (Join Table)
| Column        | Type         | Constraints           |
|---------------|--------------|----------------------|
| borrower_id   | BIGINT       | FOREIGN KEY          |
| guarantor_id  | BIGINT       | FOREIGN KEY          |
| PRIMARY KEY (borrower_id, guarantor_id) |

## Indexes
- Primary keys on all id columns
- Unique indexes on: province_code, national_id (borrowers), national_id (guarantors), borrower_id (borrower_profiles)
- Foreign key indexes automatically created by JPA

## Cascade Operations
- Province → District: CASCADE ALL
- District → Borrower: CASCADE ALL
- Borrower → BorrowerProfile: CASCADE ALL
- Borrower → Loan: CASCADE ALL
- Borrower ↔ Guarantor: No cascade (manual management)
