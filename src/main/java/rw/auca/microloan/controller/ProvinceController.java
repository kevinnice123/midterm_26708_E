package rw.auca.microloan.controller;

import lombok.RequiredArgsConstructor;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;
import rw.auca.microloan.model.Province;
import rw.auca.microloan.service.ProvinceService;
import java.util.List;

@RestController
@RequestMapping("/api/provinces")
@RequiredArgsConstructor
public class ProvinceController {
    
    private final ProvinceService provinceService;
    
    @PostMapping
    public ResponseEntity<Province> createProvince(@RequestBody Province province) {
        return ResponseEntity.ok(provinceService.saveProvince(province));
    }
    
    @GetMapping
    public ResponseEntity<List<Province>> getAllProvinces() {
        return ResponseEntity.ok(provinceService.getAllProvinces());
    }
    
    @GetMapping("/code/{code}")
    public ResponseEntity<Province> getProvinceByCode(@PathVariable String code) {
        return ResponseEntity.ok(provinceService.getProvinceByCode(code));
    }
    
    @GetMapping("/name/{name}")
    public ResponseEntity<Province> getProvinceByName(@PathVariable String name) {
        return ResponseEntity.ok(provinceService.getProvinceByName(name));
    }
    
    @GetMapping("/exists/{code}")
    public ResponseEntity<Boolean> checkProvinceExists(@PathVariable String code) {
        return ResponseEntity.ok(provinceService.checkProvinceExists(code));
    }
}
