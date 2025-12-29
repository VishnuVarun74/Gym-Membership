package com.examly.springapp.repository;

import com.examly.springapp.model.MembershipType;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;
import org.springframework.stereotype.Repository;
import java.util.List;

@Repository
public interface MembershipTypeRepository extends JpaRepository<MembershipType, Long> {
    
    @Query("SELECT m FROM MembershipType m WHERE m.typeName = :name")
    List<MembershipType> findByTypeName(@Param("name") String name);
    
    List<MembershipType> findByPriceBetween(Double min, Double max);
    
    List<MembershipType> findByDurationInMonthsGreaterThan(Integer duration);
    
    List<MembershipType> findByPriceLessThan(Double price);
}
