package rw.auca.microloan.service;

import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;
import rw.auca.microloan.model.Borrower;
import rw.auca.microloan.model.BorrowerProfile;
import rw.auca.microloan.repository.BorrowerProfileRepository;
import rw.auca.microloan.repository.BorrowerRepository;
import java.util.List;
import java.util.UUID;

@Service
@RequiredArgsConstructor
public class BorrowerProfileService {
    
    private final BorrowerProfileRepository borrowerProfileRepository;
    private final BorrowerRepository borrowerRepository;
    
    public BorrowerProfile saveBorrowerProfile(BorrowerProfile profile) {
        Borrower borrower = borrowerRepository.findById(profile.getBorrower().getId())
            .orElseThrow(() -> new RuntimeException("Borrower not found"));
        profile.setBorrower(borrower);
        return borrowerProfileRepository.save(profile);
    }
    
    public List<BorrowerProfile> getAllBorrowerProfiles() {
        return borrowerProfileRepository.findAll();
    }
}
