package com.circleup.controller;

import java.util.Map;

import jakarta.validation.Valid;


import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.security.crypto.bcrypt.BCryptPasswordEncoder;
import org.springframework.web.bind.annotation.CrossOrigin;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RestController;


import com.circleup.models.RegisterRequest;
import com.circleup.models.User;
import com.circleup.repository.UserRepository;

import lombok.RequiredArgsConstructor;

@RestController
@CrossOrigin(origins="*")
@RequiredArgsConstructor

public class RegisterController {
    
    private final BCryptPasswordEncoder passwordEncoder = new BCryptPasswordEncoder();
    private final UserRepository userRepository;

    @GetMapping("/health")
    public ResponseEntity<?> healthCheck(){
        return ResponseEntity.ok(Map.of("status","ok"));
    }

    @PostMapping("/api/register")
    public ResponseEntity<?> registerUser(@Valid @RequestBody RegisterRequest req){
        
        String normalizedEmail = req.getEmail().trim().toLowerCase();
        if(userRepository.findByEmail(normalizedEmail).isPresent()){
            return ResponseEntity.status(HttpStatus.CONFLICT).body(Map.of("error","Email already exists"));
        }
        String hashed = passwordEncoder.encode(req.getPassword());


        User user = User.builder()
                    .name(req.getName().trim())
                    .email(req.getEmail().trim())
                    .password(hashed)
                    .age(req.getAge())
                    .region(req.getRegion().trim())
                    .build();


        User saved=userRepository.save(user);
        return ResponseEntity.status(HttpStatus.CREATED).body(Map.of(
            "id",saved.getId(),
            "name",saved.getName(),
            "email",saved.getEmail(),
            "age",saved.getAge(),
            "region",saved.getRegion()
        ));
    }
}
