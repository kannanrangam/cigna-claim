package com.cigna.claimservice.model;

import jakarta.persistence.*;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.io.Serializable;
import java.time.Instant;

@Entity
@Table(name = "claims")
@Data
@AllArgsConstructor
@NoArgsConstructor
@Builder
public class Claim implements Serializable {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long claimId;

    private String userId;
    private String policyId;
    private String description;
    private Double amount;
    private String status;
    private Instant createdAt;

    public static Claim create(String userId, String policyId, String description, Double amount) {
        return Claim.builder()
                .userId(userId)
                .policyId(policyId)
                .description(description)
                .amount(amount)
                .status("SUBMITTED")
                .createdAt(Instant.now())
                .build();
    }
}
