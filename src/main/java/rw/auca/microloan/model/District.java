package rw.auca.microloan.model;

import com.fasterxml.jackson.annotation.JsonIgnore;
import jakarta.persistence.*;
import lombok.*;
import java.util.List;

@Entity
@Table(name = "districts")
@Data
@NoArgsConstructor
@AllArgsConstructor
public class District {
    
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;
    
    @Column(nullable = false)
    private String districtName;
    
    // Many-to-One: Many Districts belong to one Province
    @ManyToOne
    @JoinColumn(name = "province_id", nullable = false)
    private Province province;
    
    // One-to-Many: One District has many Borrowers
    @OneToMany(mappedBy = "district", cascade = CascadeType.ALL)
    @JsonIgnore
    private List<Borrower> borrowers;
}
