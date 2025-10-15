

//public interface FinancialYearRepository {
//}



//import org.example.customerid.entity.FinancialYear;
package org.example.repository;
import org.example.entity.FinancialYear;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

@Repository
public interface FinancialYearRepository extends JpaRepository<FinancialYear, Long> {}
