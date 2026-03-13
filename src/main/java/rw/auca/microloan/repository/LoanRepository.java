package rw.auca.microloan.repository;

import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;
import rw.auca.microloan.model.Loan;

@Repository
public interface LoanRepository extends JpaRepository<Loan, Long> {
    
    // Pagination and Sorting support
    Page<Loan> findAll(Pageable pageable);
    
    Page<Loan> findByBorrowerId(Long borrowerId, Pageable pageable);
}
