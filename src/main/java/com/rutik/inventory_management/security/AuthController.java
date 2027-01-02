package com.rutik.inventory_management.security;

import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping("/auth")
@RequiredArgsConstructor
public class AuthController {
    private final AuthService service;

//    @PostMapping("/signup")
//    ResponseEntity<LoginResponse> signUp(@Valid @RequestBody UserSignupRequest request){
//        return ResponseEntity.ok(service.signUp(request));
//    }

    @PostMapping("/login")
    ResponseEntity<LoginResponse> login(@Valid @RequestBody LoginRequest request){
        LoginResponse response = service.login(request);

        return ResponseEntity.ok(response);
    }
}
