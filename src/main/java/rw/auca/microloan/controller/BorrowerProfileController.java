package rw.auca.microloan.controller;

import lombok.RequiredArgsConstructor;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;
import rw.auca.microloan.model.BorrowerProfile;
import rw.auca.microloan.service.BorrowerProfileService;
import java.util.List;

@RestController
@RequestMapping("/api/borrower-profiles")
@RequiredArgsConstructor
public class BorrowerProfileController {
    
    private final BorrowerProfileService borrowerProfileService;
    
    @PostMapping
    public ResponseEntity<BorrowerProfile> createBorrowerProfile(@RequestBody BorrowerProfile profile) {
        return ResponseEntity.ok(borrowerProfileService.saveBorrowerProfile(profile));
    }
    
    @GetMapping
    public ResponseEntity<List<BorrowerProfile>> getAllBorrowerProfiles() {
        return ResponseEntity.ok(borrowerProfileService.getAllBorrowerProfiles());
    }
}
