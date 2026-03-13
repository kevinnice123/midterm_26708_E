package rw.auca.microloan.controller;

import lombok.RequiredArgsConstructor;
import org.springframework.data.domain.Page;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;
import rw.auca.microloan.model.Borrower;
import rw.auca.microloan.service.BorrowerService;
import java.util.List;

@RestController
@RequestMapping("/api/borrowers")
@RequiredArgsConstructor
public class BorrowerController {
    
    private final BorrowerService borrowerService;
    
    @PostMapping
    public ResponseEntity<Borrower> createBorrower(@RequestBody Borrower borrower) {
        return ResponseEntity.ok(borrowerService.saveBorrower(borrower));
    }
    
    @GetMapping
    public ResponseEntity<List<Borrower>> getAllBorrowers() {
        return ResponseEntity.ok(borrowerService.getAllBorrowers());
    }
    
    // Sorting endpoint
    @GetMapping("/sorted")
    public ResponseEntity<List<Borrower>> getBorrowersSorted(
            @RequestParam(defaultValue = "firstName") String sortBy,
            @RequestParam(defaultValue = "asc") String direction) {
        return ResponseEntity.ok(borrowerService.getAllBorrowersSorted(sortBy, direction));
    }
    
    // Pagination endpoint
    @GetMapping("/paginated")
    public ResponseEntity<Page<Borrower>> getBorrowersPaginated(
            @RequestParam(defaultValue = "0") int page,
            @RequestParam(defaultValue = "10") int size) {
        return ResponseEntity.ok(borrowerService.getAllBorrowersPaginated(page, size));
    }
    
    // Combined Sorting and Pagination endpoint
    @GetMapping("/sorted-paginated")
    public ResponseEntity<Page<Borrower>> getBorrowersSortedAndPaginated(
            @RequestParam(defaultValue = "0") int page,
            @RequestParam(defaultValue = "10") int size,
            @RequestParam(defaultValue = "firstName") String sortBy,
            @RequestParam(defaultValue = "asc") String direction) {
        return ResponseEntity.ok(borrowerService.getAllBorrowersSortedAndPaginated(page, size, sortBy, direction));
    }
    
    // Retrieve borrowers by province code
    @GetMapping("/province/code/{provinceCode}")
    public ResponseEntity<List<Borrower>> getBorrowersByProvinceCode(@PathVariable String provinceCode) {
        return ResponseEntity.ok(borrowerService.getBorrowersByProvinceCode(provinceCode));
    }
    
    // Retrieve borrowers by province name
    @GetMapping("/province/name/{provinceName}")
    public ResponseEntity<List<Borrower>> getBorrowersByProvinceName(@PathVariable String provinceName) {
        return ResponseEntity.ok(borrowerService.getBorrowersByProvinceName(provinceName));
    }
    
    // Paginated version for province code
    @GetMapping("/province/code/{provinceCode}/paginated")
    public ResponseEntity<Page<Borrower>> getBorrowersByProvinceCodePaginated(
            @PathVariable String provinceCode,
            @RequestParam(defaultValue = "0") int page,
            @RequestParam(defaultValue = "10") int size) {
        return ResponseEntity.ok(borrowerService.getBorrowersByProvinceCodePaginated(provinceCode, page, size));
    }
    
    // Paginated version for province name
    @GetMapping("/province/name/{provinceName}/paginated")
    public ResponseEntity<Page<Borrower>> getBorrowersByProvinceNamePaginated(
            @PathVariable String provinceName,
            @RequestParam(defaultValue = "0") int page,
            @RequestParam(defaultValue = "10") int size) {
        return ResponseEntity.ok(borrowerService.getBorrowersByProvinceNamePaginated(provinceName, page, size));
    }
}
