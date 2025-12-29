package com.examly.springapp.controller;

import com.examly.springapp.model.Membership;
import com.examly.springapp.service.MembershipService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;
import java.util.List;
import java.util.Optional;

@RestController
@RequestMapping
public class MembershipController {
    
    @Autowired
    private MembershipService membershipService;
    
    @PostMapping("/api/memberships")
    public ResponseEntity<Membership> createMembership(@RequestBody Membership membership) {
        Membership created = membershipService.createMembership(membership);
        return ResponseEntity.status(HttpStatus.CREATED).body(created);
    }
    
    @PutMapping("/api/memberships/{id}")
    public ResponseEntity<Membership> updateMembership(@PathVariable Long id, @RequestBody Membership membership) {
        Membership updated = membershipService.updateMembership(id, membership);
        return ResponseEntity.ok(updated);
    }
    
    @GetMapping("/api/memberships")
    public ResponseEntity<List<Membership>> getAllMemberships() {
        List<Membership> memberships = membershipService.getAllMemberships();
        return ResponseEntity.ok(memberships);
    }
    
    @GetMapping("/api/memberships/{id}")
    public ResponseEntity<Membership> getMembershipById(@PathVariable Long id) {
        Optional<Membership> membership = membershipService.getMembershipById(id);
        return membership.map(ResponseEntity::ok).orElse(ResponseEntity.notFound().build());
    }
    
    @GetMapping("/api/memberships/member/{memberId}")
    public ResponseEntity<List<Membership>> getMembershipsByMemberId(@PathVariable Long memberId) {
        List<Membership> memberships = membershipService.getMembershipsByMemberId(memberId);
        return ResponseEntity.ok(memberships);
    }
    
    @GetMapping("/api/memberships/status/{status}")
    public ResponseEntity<List<Membership>> getMembershipsByStatus(@PathVariable String status) {
        List<Membership> memberships = membershipService.getMembershipsByStatus(status);
        return ResponseEntity.ok(memberships);
    }
    
    @DeleteMapping("/api/memberships/{id}")
    public ResponseEntity<Void> deleteMembership(@PathVariable Long id) {
        membershipService.deleteMembership(id);
        return ResponseEntity.noContent().build();
    }
}
