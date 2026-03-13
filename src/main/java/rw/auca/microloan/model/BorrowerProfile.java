package rw.auca.microloan.model;

import jakarta.persistence.*;
import lombok.*;

@Entity
@Table(name = "borrower_profiles")
@Data
@NoArgsConstructor
@AllArgsConstructor
public class BorrowerProfile {
    
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;
    
    private String occupation;
    
    private Double monthlyIncome;
    
    private String address;
    
    @Column(length = 500)
    private String notes;
    
    // One-to-One: One Profile belongs to one Borrower
    @OneToOne
    @JoinColumn(name = "borrower_id", unique = true, nullable = false)
    private Borrower borrower;
}
