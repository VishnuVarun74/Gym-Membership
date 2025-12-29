package com.examly.springapp.service;
import com.examly.springapp.model.Member;
import com.examly.springapp.repository.MemberRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.data.domain.PageRequest;
import org.springframework.stereotype.Service;
import java.util.List;
import java.util.Optional;

@Service
public class MemberServiceImpl implements MemberService {
    
    @Autowired
    private MemberRepository memberRepository;
    
    @Override
    public List<Member> getMembers(int page, int size) {
        return memberRepository.findAll(PageRequest.of(page, size)).getContent();
    }
    
    @Override
    public Member createMember(Member member) {
        return memberRepository.save(member);
    }
    
    @Override
    public Optional<Member> getMemberById(Long id) {
        return memberRepository.findById(id);
    }
    
    @Override
    public Member updateMember(Long id, Member member) {
        member.setId(id);
        return memberRepository.save(member);
    }
}