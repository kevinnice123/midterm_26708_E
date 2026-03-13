package rw.auca.microloan.service;

import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;
import rw.auca.microloan.model.District;
import rw.auca.microloan.repository.DistrictRepository;
import java.util.List;

@Service
@RequiredArgsConstructor
public class DistrictService {
    
    private final DistrictRepository districtRepository;
    
    // Save Location (District) - Demonstrates relationship handling with Province
    public District saveDistrict(District district) {
        if (districtRepository.existsByDistrictName(district.getDistrictName())) {
            throw new RuntimeException("District already exists");
        }
        // The district is saved with its relationship to Province (Many-to-One)
        return districtRepository.save(district);
    }
    
    public List<District> getAllDistricts() {
        return districtRepository.findAll();
    }
}
