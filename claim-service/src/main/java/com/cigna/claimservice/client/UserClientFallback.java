package com.cigna.claimservice.client;

import com.cigna.claimservice.dto.UserDto;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.stereotype.Component;

@Component
public class UserClientFallback implements UserClient{
    @Override
    public ResponseEntity<UserDto> getUser(String userId) {
        // Fallback behavior when user-service is DOWN
        return ResponseEntity.status(HttpStatus.SERVICE_UNAVAILABLE)
                .body(null);
    }
}
