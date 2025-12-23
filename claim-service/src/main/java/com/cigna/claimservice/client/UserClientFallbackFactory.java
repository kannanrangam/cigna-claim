package com.cigna.claimservice.client;

import com.cigna.claimservice.dto.UserDto;
import org.springframework.cloud.openfeign.FallbackFactory;
import org.springframework.http.ResponseEntity;
import org.springframework.stereotype.Component;

@Component
public class UserClientFallbackFactory implements FallbackFactory<UserClient> {

    @Override
    public UserClient create(Throwable cause) {
        return new UserClient() {

            @Override
            public ResponseEntity<UserDto> getUser(String userId) {
                System.out.println("User service DOWN: " + cause.getMessage());
                return ResponseEntity.status(503).body(null);
            }
        };
    }
}
