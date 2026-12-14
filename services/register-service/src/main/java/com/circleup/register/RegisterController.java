package com.circleup.register;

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
import org.springframework.web.client.RestClient;

import lombok.RequiredArgsConstructor;

@RestController
@CrossOrigin(origins="*")
@RequiredArgsConstructor

public class RegisterController {
    
    private final BCryptPasswordEncoder passwordEncoder = new BCryptPasswordEncoder();
    private final RestClient restClient = RestClient.create("http://localhost:8084");
    private final UserRepository userRepository;

    @GetMapping("/health")
    public ResponseEntity<?> healthCheck(){
        return ResponseEntity.ok(Map.of("status","ok"));
    }

    @PostMapping("/api/register")
    public ResponseEntity<?> registerUser(@Valid @RequestBody RegisterRequest req){
        RuleConfigResponse rules;
        try{
            rules=restClient.get()
            .uri("/api/rules")
            .retrieve()
            .body(RuleConfigResponse.class);
        }catch(Exception e){
            return ResponseEntity.status(HttpStatus.SERVICE_UNAVAILABLE).body(Map.of("error","Rule config Service"));
        }
        if(rules==null||rules.getMinAge()==null||rules.getMaxAge()==null){
            return ResponseEntity.status(HttpStatus.SERVICE_UNAVAILABLE).body(Map.of("error","Invalid rule config"));
        }
        if(req.getAge()<rules.getMinAge()||req.getAge()>rules.getMaxAge()){
            return ResponseEntity.badRequest().body(Map.of("error", "Age must be between " + rules.getMinAge() + " and " + rules.getMaxAge()));
        }

        String normalizedEmail = req.getEmail().trim().toLowerCase();
        if(userRepository.findByEmail(normalizedEmail).isPresent()){
            return ResponseEntity.status(HttpStatus.CONFLICT).body(Map.of("error","Email already exists"));
        }
        String hashed = passwordEncoder.encode(req.getPassword());


        User user = User.builder()
                    .name(req.getName().trim())
                    .email(req.getEmail().trim())
                    .password(req.getPassword())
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
