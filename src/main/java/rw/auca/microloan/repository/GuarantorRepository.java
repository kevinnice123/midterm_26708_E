package rw.auca.microloan.repository;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;
import rw.auca.microloan.model.Guarantor;

@Repository
public interface GuarantorRepository extends JpaRepository<Guarantor, Long> {
    
    boolean existsByNationalId(String nationalId);
}
