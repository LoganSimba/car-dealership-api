package com.pluralsight.cardealershipapi.Repository;

import com.pluralsight.cardealershipapi.Model.Dealership;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

@Repository//annotation to let spring boot know it is a repository, that extends theJpaRepository
public interface DealershipRepository extends JpaRepository<Dealership, Integer> {
}
