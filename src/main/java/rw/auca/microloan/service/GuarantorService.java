package rw.auca.microloan.service;

import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;
import rw.auca.microloan.model.Guarantor;
import rw.auca.microloan.repository.GuarantorRepository;
import java.util.List;

@Service
@RequiredArgsConstructor
public class GuarantorService {
    
    private final GuarantorRepository guarantorRepository;
    
    public Guarantor saveGuarantor(Guarantor guarantor) {
        if (guarantorRepository.existsByNationalId(guarantor.getNationalId())) {
            throw new RuntimeException("Guarantor already exists");
        }
        return guarantorRepository.save(guarantor);
    }
    
    public List<Guarantor> getAllGuarantors() {
        return guarantorRepository.findAll();
    }
}
