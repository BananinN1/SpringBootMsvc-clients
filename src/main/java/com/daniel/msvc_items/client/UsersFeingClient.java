package com.daniel.msvc_items.client;

import java.util.List;

import org.springframework.boot.autoconfigure.security.SecurityProperties.User;
import org.springframework.cloud.openfeign.FeignClient;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;

@FeignClient(url = "http://localhost:8001/Api/Users", name = "msvc-users")
public interface UsersFeingClient {

    @GetMapping("/api/products")
    public ResponseEntity<List<User>> list();

    @GetMapping("/api/products/{id}")
    public ResponseEntity<User> detail(@PathVariable Long id);


}
