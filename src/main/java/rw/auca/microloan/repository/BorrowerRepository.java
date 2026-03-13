package rw.auca.microloan.repository;

import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;
import org.springframework.stereotype.Repository;
import rw.auca.microloan.model.Borrower;
import java.util.List;
import java.util.UUID;

@Repository
public interface BorrowerRepository extends JpaRepository<Borrower, UUID> {
    
    // Pagination and Sorting - Returns paginated and sorted results
    Page<Borrower> findAll(Pageable pageable);
    
    // existBy() implementation
    boolean existsByNationalId(String nationalId);
    
    // Retrieve all borrowers from a given province using province code
    @Query("SELECT b FROM Borrower b WHERE b.district.province.provinceCode = :provinceCode")
    List<Borrower> findAllByProvinceCode(@Param("provinceCode") String provinceCode);
    
    // Retrieve all borrowers from a given province using province name
    @Query("SELECT b FROM Borrower b WHERE b.district.province.provinceName = :provinceName")
    List<Borrower> findAllByProvinceName(@Param("provinceName") String provinceName);
    
    // Pagination version for province code
    @Query("SELECT b FROM Borrower b WHERE b.district.province.provinceCode = :provinceCode")
    Page<Borrower> findAllByProvinceCode(@Param("provinceCode") String provinceCode, Pageable pageable);
    
    // Pagination version for province name
    @Query("SELECT b FROM Borrower b WHERE b.district.province.provinceName = :provinceName")
    Page<Borrower> findAllByProvinceName(@Param("provinceName") String provinceName, Pageable pageable);
}
