package com.examly.springapp.controller;

import com.examly.springapp.model.MembershipType;
import com.examly.springapp.service.MembershipTypeService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;
import java.util.List;
import java.util.Optional;

@RestController
@RequestMapping
public class MembershipTypeController {
    
    @Autowired
    private MembershipTypeService membershipTypeService;
    
    @PostMapping("/api/membership-types")
    public ResponseEntity<MembershipType> createMembershipType(@RequestBody MembershipType membershipType) {
        MembershipType created = membershipTypeService.createMembershipType(membershipType);
        return ResponseEntity.status(HttpStatus.CREATED).body(created);
    }
    
    @PutMapping("/api/membership-types/{id}")
    public ResponseEntity<MembershipType> updateMembershipType(@PathVariable Long id, @RequestBody MembershipType membershipType) {
        MembershipType updated = membershipTypeService.updateMembershipType(id, membershipType);
        return ResponseEntity.ok(updated);
    }
    
    @GetMapping("/api/membership-types")
    public ResponseEntity<List<MembershipType>> getAllMembershipTypes() {
        List<MembershipType> types = membershipTypeService.getAllMembershipTypes();
        return ResponseEntity.ok(types);
    }
    
    @GetMapping("/api/membership-types/{id}")
    public ResponseEntity<MembershipType> getMembershipTypeById(@PathVariable Long id) {
        Optional<MembershipType> type = membershipTypeService.getMembershipTypeById(id);
        return type.map(ResponseEntity::ok).orElse(ResponseEntity.notFound().build());
    }
    
    @GetMapping("/api/membership-types/name/{name}")
    public ResponseEntity<?> getMembershipTypesByName(@PathVariable String name) {
        List<MembershipType> types = membershipTypeService.getMembershipTypesByName(name);
        if (types.isEmpty()) {
            return ResponseEntity.status(HttpStatus.NO_CONTENT).body("No membership types found");
        }
        return ResponseEntity.ok(types);
    }
    
    @GetMapping("/api/membership-types/price")
    public ResponseEntity<List<MembershipType>> getMembershipTypesByPriceRange(@RequestParam Double min, @RequestParam Double max) {
        List<MembershipType> types = membershipTypeService.getMembershipTypesByPriceRange(min, max);
        return ResponseEntity.ok(types);
    }
    
    @GetMapping("/api/membership-types/duration-greater/{value}")
    public ResponseEntity<?> getMembershipTypesByDurationGreaterThan(@PathVariable Integer value) {
        List<MembershipType> types = membershipTypeService.getMembershipTypesByDurationGreaterThan(value);
        if (types.isEmpty()) {
            return ResponseEntity.status(HttpStatus.NO_CONTENT).body("No membership types found with duration greater than " + value);
        }
        return ResponseEntity.ok(types);
    }
    
    @GetMapping("/api/membership-types/price-less/{price}")
    public ResponseEntity<?> getMembershipTypesByPriceLessThan(@PathVariable Double price) {
        List<MembershipType> types = membershipTypeService.getMembershipTypesByPriceLessThan(price);
        if (types.isEmpty()) {
            return ResponseEntity.status(HttpStatus.NO_CONTENT).body("No membership types found");
        }
        return ResponseEntity.ok(types);
    }
    
}
