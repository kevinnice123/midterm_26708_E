package rw.auca.microloan.model;

import jakarta.persistence.*;
import lombok.*;
import java.time.LocalDate;

@Entity
@Table(name = "loans")
@Data
@NoArgsConstructor
@AllArgsConstructor
public class Loan {
    
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;
    
    @Column(nullable = false)
    private Double loanAmount;
    
    @Column(nullable = false)
    private Double interestRate;
    
    @Column(nullable = false)
    private Integer durationMonths;
    
    @Column(nullable = false)
    private Double balance;
    
    @Column(nullable = false)
    private LocalDate disbursementDate;
    
    private LocalDate nextPaymentDate;
    
    @Enumerated(EnumType.STRING)
    private LoanStatus status;
    
    // Many-to-One: Many Loans belong to one Borrower
    @ManyToOne
    @JoinColumn(name = "borrower_id", nullable = false)
    private Borrower borrower;
    
    public enum LoanStatus {
        PENDING, ACTIVE, COMPLETED, DEFAULTED
    }
}
