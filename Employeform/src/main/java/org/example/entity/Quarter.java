package org.example.entity;

//public class Quarter {
//}

import com.fasterxml.jackson.annotation.JsonBackReference;
import jakarta.persistence.*;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

@Entity
@Data
@NoArgsConstructor
@AllArgsConstructor
public class Quarter {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    private String quarterName;
    private String receiptNumber;
    private Double amountPaidOrDeducted;
    private Double amountRemitted;

    @ManyToOne
    @JoinColumn(name = "financial_year_id")
    @JsonBackReference
    private FinancialYear financialYear; // <-- this field must exist
}