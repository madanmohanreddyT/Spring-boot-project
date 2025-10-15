package org.example.entity;
//
//public class FinancialYear {
//}

import com.fasterxml.jackson.annotation.JsonBackReference;
import com.fasterxml.jackson.annotation.JsonManagedReference;
import jakarta.persistence.*;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.time.LocalDate;
import java.util.ArrayList;
import java.util.List;

@Entity
@Data
@NoArgsConstructor
@AllArgsConstructor
public class FinancialYear {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    private String year;

    @ManyToOne
    @JoinColumn(name = "employee_id")
    @JsonBackReference
    private Employee employee;


    /** The corresponding assessment year (example: 2024–25) */
    private String assessmentYear;

    /** Start date of this financial year */
    private LocalDate fromDate;

    /** End date of this financial year */
    private LocalDate toDate;

    @OneToMany(mappedBy = "financialYear", cascade = CascadeType.ALL, fetch = FetchType.EAGER)
    @JsonManagedReference
    private List<Quarter> quarters = new ArrayList<>();
}