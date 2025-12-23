package com.cigna.claimservice.client;

import com.cigna.claimservice.dto.UserDto;
import org.springframework.cloud.openfeign.FeignClient;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;

@FeignClient(name = "user-service", path="/users")
public interface UserClient {
    @GetMapping("/{userId}")
    ResponseEntity<UserDto> getUser(@PathVariable("userId") String userId);
}
