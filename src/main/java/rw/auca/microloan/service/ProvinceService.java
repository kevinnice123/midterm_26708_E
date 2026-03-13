package rw.auca.microloan.service;

import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;
import rw.auca.microloan.model.Province;
import rw.auca.microloan.repository.ProvinceRepository;
import java.util.List;

@Service
@RequiredArgsConstructor
public class ProvinceService {
    
    private final ProvinceRepository provinceRepository;
    
    // Save Location (Province) - Demonstrates data storage and relationship handling
    public Province saveProvince(Province province) {
        // Check if province already exists using existBy()
        if (provinceRepository.existsByProvinceCode(province.getProvinceCode())) {
            throw new RuntimeException("Province with code " + province.getProvinceCode() + " already exists");
        }
        return provinceRepository.save(province);
    }
    
    public List<Province> getAllProvinces() {
        return provinceRepository.findAll();
    }
    
    public Province getProvinceByCode(String code) {
        return provinceRepository.findByProvinceCode(code);
    }
    
    public Province getProvinceByName(String name) {
        return provinceRepository.findByProvinceName(name);
    }
    
    // Demonstrates existBy() usage
    public boolean checkProvinceExists(String code) {
        return provinceRepository.existsByProvinceCode(code);
    }
}
