package rw.auca.microloan.repository;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;
import rw.auca.microloan.model.District;

@Repository
public interface DistrictRepository extends JpaRepository<District, Long> {
    
    boolean existsByDistrictName(String districtName);
}
