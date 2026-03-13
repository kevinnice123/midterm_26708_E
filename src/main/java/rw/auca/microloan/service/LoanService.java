package rw.auca.microloan.service;

import lombok.RequiredArgsConstructor;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.PageRequest;
import org.springframework.data.domain.Pageable;
import org.springframework.data.domain.Sort;
import org.springframework.stereotype.Service;
import rw.auca.microloan.model.Loan;
import rw.auca.microloan.repository.LoanRepository;
import java.util.List;

@Service
@RequiredArgsConstructor
public class LoanService {
    
    private final LoanRepository loanRepository;
    
    public Loan saveLoan(Loan loan) {
        return loanRepository.save(loan);
    }
    
    public List<Loan> getAllLoans() {
        return loanRepository.findAll();
    }
    
    // Pagination and Sorting for Loans
    public Page<Loan> getAllLoansPaginated(int page, int size, String sortBy) {
        Pageable pageable = PageRequest.of(page, size, Sort.by(sortBy).descending());
        return loanRepository.findAll(pageable);
    }
}
