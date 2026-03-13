package rw.auca.microloan.repository;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;
import rw.auca.microloan.model.Province;

@Repository
public interface ProvinceRepository extends JpaRepository<Province, Long> {
    
    // existBy() implementation - Check if province exists by code
    boolean existsByProvinceCode(String provinceCode);
    
    // existBy() implementation - Check if province exists by name
    boolean existsByProvinceName(String provinceName);
    
    // Find province by code
    Province findByProvinceCode(String provinceCode);
    
    // Find province by name
    Province findByProvinceName(String provinceName);
}
