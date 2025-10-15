package org.example.entity;

//public class Employee {
//}

import jakarta.persistence.*;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.util.ArrayList;
import java.util.List;

@Entity
@Data
@NoArgsConstructor
@AllArgsConstructor
public class Employee {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    private String empId;
    private String firstName;
    private String lastName;
    @Column(name = "email_address")
    private String emailAddress;
    private String pan;
    private String tan;
    private String address;

    @OneToMany(cascade = CascadeType.ALL, fetch = FetchType.LAZY)
//    private List<FinancialYear> financialYears;

    private List<FinancialYear> financialYears = new ArrayList<>();

}