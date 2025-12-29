package com.examly.springapp.service;

import com.examly.springapp.model.Membership;
import java.util.List;
import java.util.Optional;

public interface MembershipService {
    Membership createMembership(Membership membership);
    Membership updateMembership(Long id, Membership membership);
    List<Membership> getAllMemberships();
    Optional<Membership> getMembershipById(Long id);
    List<Membership> getMembershipsByMemberId(Long memberId);
    List<Membership> getMembershipsByStatus(String status);
    void deleteMembership(Long id);
}
