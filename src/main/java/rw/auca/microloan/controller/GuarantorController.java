package rw.auca.microloan.controller;

import lombok.RequiredArgsConstructor;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;
import rw.auca.microloan.model.Guarantor;
import rw.auca.microloan.service.GuarantorService;
import java.util.List;

@RestController
@RequestMapping("/api/guarantors")
@RequiredArgsConstructor
public class GuarantorController {
    
    private final GuarantorService guarantorService;
    
    @PostMapping
    public ResponseEntity<Guarantor> createGuarantor(@RequestBody Guarantor guarantor) {
        return ResponseEntity.ok(guarantorService.saveGuarantor(guarantor));
    }
    
    @GetMapping
    public ResponseEntity<List<Guarantor>> getAllGuarantors() {
        return ResponseEntity.ok(guarantorService.getAllGuarantors());
    }
}
