package com.cigna.claimservice.controller;

import org.springframework.web.bind.annotation.*;
import org.springframework.http.ResponseEntity;
import com.cigna.claimservice.service.ClaimService;
import com.cigna.claimservice.model.Claim;

import java.util.List;
import java.util.Map;

@RestController
@RequestMapping("/claims")
public class ClaimController {
    private final ClaimService service;

    public ClaimController(ClaimService service) {
        this.service = service;
    }

    @PostMapping
    public ResponseEntity<?> createClaim(@RequestBody Map<String, Object> body) {
        String userId = (String) body.get("userId");
        String policyId = (String) body.get("policyId");
        String description = (String) body.get("description");
        Double amount = body.get("amount") == null ? 0.0 : Double.valueOf(body.get("amount").toString());

        try {
            Claim c = service.createClaim(userId, policyId, description, amount);
            return ResponseEntity.ok(c);
        } catch (IllegalArgumentException e) {
            return ResponseEntity.badRequest().body(e.getMessage());
        }
    }

    @GetMapping("/{claimId}")
    public ResponseEntity<Claim> getClaim(@PathVariable String claimId) {
        Claim c = service.getClaim(claimId);
        if (c == null) return ResponseEntity.notFound().build();
        return ResponseEntity.ok(c);
    }

    @GetMapping("/user/{userId}")
    public ResponseEntity<List<Claim>> getClaimsByUser(@PathVariable String userId) {
        return ResponseEntity.ok(service.getClaimsByUser(userId));
    }
}
