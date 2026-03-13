package rw.auca.microloan.repository;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;
import rw.auca.microloan.model.BorrowerProfile;

@Repository
public interface BorrowerProfileRepository extends JpaRepository<BorrowerProfile, Long> {
}
