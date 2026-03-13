-- MICROLOAN MANAGEMENT SYSTEM - DATABASE VERIFICATION SCRIPT
-- Student: Niyomugabo Nice Kevin (26708)

-- ============================================
-- DATABASE SETUP
-- ============================================

-- Create database (if not exists)
CREATE DATABASE IF NOT EXISTS microloan_db;
USE microloan_db;

-- ============================================
-- VERIFY TABLE STRUCTURE
-- ============================================

-- Show all tables
SHOW TABLES;

-- Expected tables:
-- 1. provinces
-- 2. districts
-- 3. borrowers
-- 4. borrower_profiles
-- 5. loans
-- 6. guarantors
-- 7. borrower_guarantor (join table)

-- ============================================
-- VERIFY TABLE STRUCTURES
-- ============================================

-- Province table structure
DESCRIBE provinces;

-- District table structure
DESCRIBE districts;

-- Borrower table structure
DESCRIBE borrowers;

-- BorrowerProfile table structure
DESCRIBE borrower_profiles;

-- Loan table structure
DESCRIBE loans;

-- Guarantor table structure
DESCRIBE guarantors;

-- Join table structure
DESCRIBE borrower_guarantor;

-- ============================================
-- VERIFY RELATIONSHIPS
-- ============================================

-- Check foreign keys in districts table
SELECT 
    TABLE_NAME,
    COLUMN_NAME,
    CONSTRAINT_NAME,
    REFERENCED_TABLE_NAME,
    REFERENCED_COLUMN_NAME
FROM INFORMATION_SCHEMA.KEY_COLUMN_USAGE
WHERE TABLE_SCHEMA = 'microloan_db'
AND TABLE_NAME = 'districts'
AND REFERENCED_TABLE_NAME IS NOT NULL;

-- Check foreign keys in borrowers table
SELECT 
    TABLE_NAME,
    COLUMN_NAME,
    CONSTRAINT_NAME,
    REFERENCED_TABLE_NAME,
    REFERENCED_COLUMN_NAME
FROM INFORMATION_SCHEMA.KEY_COLUMN_USAGE
WHERE TABLE_SCHEMA = 'microloan_db'
AND TABLE_NAME = 'borrowers'
AND REFERENCED_TABLE_NAME IS NOT NULL;

-- Check foreign keys in loans table
SELECT 
    TABLE_NAME,
    COLUMN_NAME,
    CONSTRAINT_NAME,
    REFERENCED_TABLE_NAME,
    REFERENCED_COLUMN_NAME
FROM INFORMATION_SCHEMA.KEY_COLUMN_USAGE
WHERE TABLE_SCHEMA = 'microloan_db'
AND TABLE_NAME = 'loans'
AND REFERENCED_TABLE_NAME IS NOT NULL;

-- ============================================
-- SAMPLE DATA QUERIES
-- ============================================

-- View all provinces
SELECT * FROM provinces;

-- View all districts with their provinces
SELECT 
    d.id,
    d.district_name,
    p.province_code,
    p.province_name
FROM districts d
JOIN provinces p ON d.province_id = p.id
ORDER BY p.province_name, d.district_name;

-- View all borrowers with location information
SELECT 
    b.id,
    b.first_name,
    b.last_name,
    b.national_id,
    b.phone_number,
    d.district_name,
    p.province_name
FROM borrowers b
JOIN districts d ON b.district_id = d.id
JOIN provinces p ON d.province_id = p.id
ORDER BY p.province_name, d.district_name, b.last_name;

-- View borrowers with their profiles (One-to-One)
SELECT 
    b.first_name,
    b.last_name,
    bp.occupation,
    bp.monthly_income,
    bp.address
FROM borrowers b
LEFT JOIN borrower_profiles bp ON b.id = bp.borrower_id;

-- View borrowers with their loans (One-to-Many)
SELECT 
    b.first_name,
    b.last_name,
    COUNT(l.id) AS total_loans,
    SUM(l.loan_amount) AS total_borrowed,
    SUM(l.balance) AS total_balance
FROM borrowers b
LEFT JOIN loans l ON b.id = l.borrower_id
GROUP BY b.id, b.first_name, b.last_name
ORDER BY total_borrowed DESC;

-- View all loans with borrower information
SELECT 
    l.id,
    b.first_name,
    b.last_name,
    l.loan_amount,
    l.interest_rate,
    l.duration_months,
    l.balance,
    l.disbursement_date,
    l.status
FROM loans l
JOIN borrowers b ON l.borrower_id = b.id
ORDER BY l.disbursement_date DESC;

-- View borrowers with their guarantors (Many-to-Many)
SELECT 
    b.first_name AS borrower_first_name,
    b.last_name AS borrower_last_name,
    g.first_name AS guarantor_first_name,
    g.last_name AS guarantor_last_name,
    g.occupation AS guarantor_occupation
FROM borrower_guarantor bg
JOIN borrowers b ON bg.borrower_id = b.id
JOIN guarantors g ON bg.guarantor_id = g.id
ORDER BY b.last_name, g.last_name;

-- Count guarantors per borrower
SELECT 
    b.first_name,
    b.last_name,
    COUNT(bg.guarantor_id) AS number_of_guarantors
FROM borrowers b
LEFT JOIN borrower_guarantor bg ON b.id = bg.borrower_id
GROUP BY b.id, b.first_name, b.last_name
ORDER BY number_of_guarantors DESC;

-- Count borrowers per guarantor
SELECT 
    g.first_name,
    g.last_name,
    COUNT(bg.borrower_id) AS number_of_borrowers
FROM guarantors g
LEFT JOIN borrower_guarantor bg ON g.id = bg.guarantor_id
GROUP BY g.id, g.first_name, g.last_name
ORDER BY number_of_borrowers DESC;

-- ============================================
-- PROVINCE-BASED QUERIES (Requirement #8)
-- ============================================

-- Get all borrowers from Kigali province (by code)
SELECT 
    b.first_name,
    b.last_name,
    b.national_id,
    d.district_name,
    p.province_name
FROM borrowers b
JOIN districts d ON b.district_id = d.id
JOIN provinces p ON d.province_id = p.id
WHERE p.province_code = 'KGL'
ORDER BY b.last_name;

-- Get all borrowers from Kigali province (by name)
SELECT 
    b.first_name,
    b.last_name,
    b.national_id,
    d.district_name,
    p.province_name
FROM borrowers b
JOIN districts d ON b.district_id = d.id
JOIN provinces p ON d.province_id = p.id
WHERE p.province_name = 'Kigali'
ORDER BY b.last_name;

-- Count borrowers per province
SELECT 
    p.province_code,
    p.province_name,
    COUNT(b.id) AS total_borrowers
FROM provinces p
LEFT JOIN districts d ON p.id = d.province_id
LEFT JOIN borrowers b ON d.id = b.district_id
GROUP BY p.id, p.province_code, p.province_name
ORDER BY total_borrowers DESC;

-- ============================================
-- LOAN STATISTICS
-- ============================================

-- Total loans by status
SELECT 
    status,
    COUNT(*) AS loan_count,
    SUM(loan_amount) AS total_amount,
    SUM(balance) AS total_balance
FROM loans
GROUP BY status;

-- Active loans with high balance
SELECT 
    b.first_name,
    b.last_name,
    l.loan_amount,
    l.balance,
    l.interest_rate,
    l.next_payment_date
FROM loans l
JOIN borrowers b ON l.borrower_id = b.id
WHERE l.status = 'ACTIVE' AND l.balance > 0
ORDER BY l.balance DESC;

-- Loans by province
SELECT 
    p.province_name,
    COUNT(l.id) AS total_loans,
    SUM(l.loan_amount) AS total_disbursed,
    SUM(l.balance) AS total_outstanding
FROM loans l
JOIN borrowers b ON l.borrower_id = b.id
JOIN districts d ON b.district_id = d.id
JOIN provinces p ON d.province_id = p.id
GROUP BY p.id, p.province_name
ORDER BY total_disbursed DESC;

-- ============================================
-- DATA INTEGRITY CHECKS
-- ============================================

-- Check for borrowers without districts (should be 0)
SELECT COUNT(*) AS borrowers_without_district
FROM borrowers
WHERE district_id IS NULL;

-- Check for districts without provinces (should be 0)
SELECT COUNT(*) AS districts_without_province
FROM districts
WHERE province_id IS NULL;

-- Check for loans without borrowers (should be 0)
SELECT COUNT(*) AS loans_without_borrower
FROM loans
WHERE borrower_id IS NULL;

-- Check for duplicate national IDs in borrowers (should be 0)
SELECT 
    national_id,
    COUNT(*) AS count
FROM borrowers
GROUP BY national_id
HAVING COUNT(*) > 1;

-- Check for duplicate province codes (should be 0)
SELECT 
    province_code,
    COUNT(*) AS count
FROM provinces
GROUP BY province_code
HAVING COUNT(*) > 1;

-- ============================================
-- PAGINATION SIMULATION (for demonstration)
-- ============================================

-- First page (5 records per page)
SELECT * FROM borrowers
ORDER BY first_name
LIMIT 5 OFFSET 0;

-- Second page
SELECT * FROM borrowers
ORDER BY first_name
LIMIT 5 OFFSET 5;

-- Third page
SELECT * FROM borrowers
ORDER BY first_name
LIMIT 5 OFFSET 10;

-- ============================================
-- SORTING EXAMPLES (for demonstration)
-- ============================================

-- Sort by first name ascending
SELECT * FROM borrowers
ORDER BY first_name ASC;

-- Sort by first name descending
SELECT * FROM borrowers
ORDER BY first_name DESC;

-- Sort by last name ascending
SELECT * FROM borrowers
ORDER BY last_name ASC;

-- ============================================
-- CLEANUP (USE WITH CAUTION)
-- ============================================

-- Uncomment to delete all data (for testing)
-- SET FOREIGN_KEY_CHECKS = 0;
-- TRUNCATE TABLE borrower_guarantor;
-- TRUNCATE TABLE loans;
-- TRUNCATE TABLE borrower_profiles;
-- TRUNCATE TABLE borrowers;
-- TRUNCATE TABLE guarantors;
-- TRUNCATE TABLE districts;
-- TRUNCATE TABLE provinces;
-- SET FOREIGN_KEY_CHECKS = 1;

-- Uncomment to drop all tables (for complete reset)
-- DROP TABLE IF EXISTS borrower_guarantor;
-- DROP TABLE IF EXISTS loans;
-- DROP TABLE IF EXISTS borrower_profiles;
-- DROP TABLE IF EXISTS borrowers;
-- DROP TABLE IF EXISTS guarantors;
-- DROP TABLE IF EXISTS districts;
-- DROP TABLE IF EXISTS provinces;

-- ============================================
-- USEFUL QUERIES FOR VIVA-VOCE
-- ============================================

-- Show complete data hierarchy
SELECT 
    p.province_name,
    d.district_name,
    b.first_name,
    b.last_name,
    l.loan_amount,
    l.status
FROM provinces p
LEFT JOIN districts d ON p.id = d.province_id
LEFT JOIN borrowers b ON d.id = b.district_id
LEFT JOIN loans l ON b.id = l.borrower_id
ORDER BY p.province_name, d.district_name, b.last_name;

-- Show all relationships in one query
SELECT 
    'Province-District' AS relationship_type,
    COUNT(*) AS count
FROM districts
UNION ALL
SELECT 
    'District-Borrower',
    COUNT(*)
FROM borrowers
UNION ALL
SELECT 
    'Borrower-Profile',
    COUNT(*)
FROM borrower_profiles
UNION ALL
SELECT 
    'Borrower-Loan',
    COUNT(*)
FROM loans
UNION ALL
SELECT 
    'Borrower-Guarantor',
    COUNT(*)
FROM borrower_guarantor;

-- ============================================
-- END OF SCRIPT
-- ============================================
