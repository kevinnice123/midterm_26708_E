package rw.auca.microloan.service;

import lombok.RequiredArgsConstructor;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.PageRequest;
import org.springframework.data.domain.Pageable;
import org.springframework.data.domain.Sort;
import org.springframework.stereotype.Service;
import rw.auca.microloan.model.Borrower;
import rw.auca.microloan.repository.BorrowerRepository;
import java.util.List;

@Service
@RequiredArgsConstructor
public class BorrowerService {
    
    private final BorrowerRepository borrowerRepository;
    
    public Borrower saveBorrower(Borrower borrower) {
        if (borrowerRepository.existsByNationalId(borrower.getNationalId())) {
            throw new RuntimeException("Borrower with this National ID already exists");
        }
        return borrowerRepository.save(borrower);
    }
    
    // Sorting Implementation - Sort borrowers by any field
    public List<Borrower> getAllBorrowersSorted(String sortBy, String direction) {
        Sort sort = direction.equalsIgnoreCase("desc") 
            ? Sort.by(sortBy).descending() 
            : Sort.by(sortBy).ascending();
        return borrowerRepository.findAll(sort);
    }
    
    // Pagination Implementation - Retrieve borrowers page by page
    public Page<Borrower> getAllBorrowersPaginated(int page, int size) {
        Pageable pageable = PageRequest.of(page, size);
        return borrowerRepository.findAll(pageable);
    }
    
    // Combined Sorting and Pagination
    public Page<Borrower> getAllBorrowersSortedAndPaginated(int page, int size, String sortBy, String direction) {
        Sort sort = direction.equalsIgnoreCase("desc") 
            ? Sort.by(sortBy).descending() 
            : Sort.by(sortBy).ascending();
        Pageable pageable = PageRequest.of(page, size, sort);
        return borrowerRepository.findAll(pageable);
    }
    
    // Retrieve all borrowers from a given province using province code
    public List<Borrower> getBorrowersByProvinceCode(String provinceCode) {
        return borrowerRepository.findAllByProvinceCode(provinceCode);
    }
    
    // Retrieve all borrowers from a given province using province name
    public List<Borrower> getBorrowersByProvinceName(String provinceName) {
        return borrowerRepository.findAllByProvinceName(provinceName);
    }
    
    // Paginated version for province code
    public Page<Borrower> getBorrowersByProvinceCodePaginated(String provinceCode, int page, int size) {
        Pageable pageable = PageRequest.of(page, size);
        return borrowerRepository.findAllByProvinceCode(provinceCode, pageable);
    }
    
    // Paginated version for province name
    public Page<Borrower> getBorrowersByProvinceNamePaginated(String provinceName, int page, int size) {
        Pageable pageable = PageRequest.of(page, size);
        return borrowerRepository.findAllByProvinceName(provinceName, pageable);
    }
    
    public List<Borrower> getAllBorrowers() {
        return borrowerRepository.findAll();
    }
}
