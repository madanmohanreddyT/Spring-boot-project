
//public interface QuarterRepository {
//}



///import org.example.customerid.entity.Quarter;

package org.example.repository;

import org.example.entity.Quarter;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

@Repository
public interface QuarterRepository extends JpaRepository<Quarter, Long> {}