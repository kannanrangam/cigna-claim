package com.cigna.claimservice.service;

import com.cigna.claimservice.client.UserClient;
import com.cigna.claimservice.dto.UserDto;
import com.cigna.claimservice.model.Claim;
import com.cigna.claimservice.repository.ClaimRepository;
import org.springframework.http.ResponseEntity;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class ClaimService {
    private final ClaimRepository repo;
    private final UserClient userClient;

    public ClaimService(ClaimRepository repo, UserClient userClient) {
        this.repo = repo;
        this.userClient = userClient;
    }

    public Claim createClaim(String userId, String policyId, String description, Double amount) {
        // Validate user exists in user-service
        ResponseEntity<UserDto> resp = userClient.getUser(userId);
        if (!resp.getStatusCode().is2xxSuccessful() || resp.getBody() == null) {
            throw new IllegalArgumentException("User not found: " + userId);
        }
        Claim claim = Claim.create(userId, policyId, description, amount);
        return repo.save(claim);
    }

    public Claim getClaim(String claimId) {
        return repo.findById(Long.valueOf(claimId)).orElse(null);
    }

    public List<Claim> getClaimsByUser(String userId) {
        return repo.findByUserId(userId);
    }
}
