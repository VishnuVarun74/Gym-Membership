package com.examly.springapp.repository;

import com.examly.springapp.model.Membership;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;
import java.util.List;

@Repository
public interface MembershipRepository extends JpaRepository<Membership, Long> {
    List<Membership> findByMember_Id(Long memberId);
    List<Membership> findByStatus(String status);
}
