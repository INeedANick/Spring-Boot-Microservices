package com.microservice.shoppingcart.client;

import com.microservice.shoppingcart.dto.UserDto;
import org.springframework.cloud.openfeign.FeignClient;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;

@FeignClient( name = "msvc-user", url = "localhost:8090/api/user" )
public interface UserClient {

    @GetMapping("/{id}")
    ResponseEntity<UserDto> findUserById(@PathVariable Long id);
}
