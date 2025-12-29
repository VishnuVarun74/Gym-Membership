package com.examly.springapp.service;

import com.examly.springapp.model.Member;
import java.util.List;
import java.util.Optional;

public interface MemberService {
    List<Member> getMembers(int page, int size);
    Member createMember(Member member);
    Optional<Member> getMemberById(Long id);
    Member updateMember(Long id, Member member);
}
