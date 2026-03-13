package rw.auca.microloan.model;

import com.fasterxml.jackson.annotation.JsonIgnore;
import jakarta.persistence.*;
import lombok.*;
import java.util.List;
import java.util.UUID;

@Entity
@Table(name = "borrowers")
@Data
@NoArgsConstructor
@AllArgsConstructor
public class Borrower {
    
    @Id
    @GeneratedValue(strategy = GenerationType.UUID)
    private UUID id;
    
    @Column(nullable = false)
    private String firstName;
    
    @Column(nullable = false)
    private String lastName;
    
    @Column(unique = true, nullable = false)
    private String nationalId;
    
    @Column(nullable = false)
    private String phoneNumber;
    
    // Many-to-One: Many Borrowers belong to one District
    @ManyToOne
    @JoinColumn(name = "district_id", nullable = false)
    private District district;
    
    // One-to-One: One Borrower has one BorrowerProfile
    @OneToOne(mappedBy = "borrower", cascade = CascadeType.ALL)
    @JsonIgnore
    private BorrowerProfile profile;
    
    // One-to-Many: One Borrower can have many Loans
    @OneToMany(mappedBy = "borrower", cascade = CascadeType.ALL)
    @JsonIgnore
    private List<Loan> loans;
    
    // Many-to-Many: Borrowers can have multiple Guarantors
    @ManyToMany
    @JoinTable(
        name = "borrower_guarantor",
        joinColumns = @JoinColumn(name = "borrower_id"),
        inverseJoinColumns = @JoinColumn(name = "guarantor_id")
    )
    @JsonIgnore
    private List<Guarantor> guarantors;
}
