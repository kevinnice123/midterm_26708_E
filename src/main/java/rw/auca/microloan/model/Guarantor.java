package rw.auca.microloan.model;

import com.fasterxml.jackson.annotation.JsonIgnore;
import jakarta.persistence.*;
import lombok.*;
import java.util.List;

@Entity
@Table(name = "guarantors")
@Data
@NoArgsConstructor
@AllArgsConstructor
public class Guarantor {
    
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;
    
    @Column(nullable = false)
    private String firstName;
    
    @Column(nullable = false)
    private String lastName;
    
    @Column(unique = true, nullable = false)
    private String nationalId;
    
    @Column(nullable = false)
    private String phoneNumber;
    
    private String occupation;
    
    // Many-to-Many: Guarantors can guarantee multiple Borrowers
    @ManyToMany(mappedBy = "guarantors")
    @JsonIgnore
    private List<Borrower> borrowers;
}
