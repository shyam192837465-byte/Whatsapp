package com.circleup.register;

import java.util.Map;
import java.util.Optional;

import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.security.crypto.bcrypt.BCryptPasswordEncoder;
import org.springframework.web.bind.annotation.*;


import lombok.RequiredArgsConstructor;




@RestController
@RequiredArgsConstructor
@CrossOrigin(origins = "*")
public class LoginController {

    private final UserRepository userRepository;
    private final BCryptPasswordEncoder passwordEncoder = new BCryptPasswordEncoder();
    private final JwtUtil jwtUtil;
    @PostMapping("/api/login")
    public ResponseEntity<?> loginUser(@RequestBody RegisterRequest body){

        String verifyPassword=body.getPassword();
        String verifyMail=body.getEmail().trim();
        if(verifyPassword==null||verifyMail==null){
            return ResponseEntity.status(HttpStatus.BAD_REQUEST).body(
                    Map.of("error", "Email and password are required")
            );
        }

        Optional<User> userDetail=userRepository.findByEmail(verifyMail);
        if(userDetail.isEmpty()){
            return ResponseEntity.status(HttpStatus.NOT_FOUND).body(Map.of("error","email doesn't exists"));
        }
        User dbUser = userDetail.get();
        if (!passwordEncoder.matches(verifyPassword, dbUser.getPassword())) {
            return ResponseEntity.status(HttpStatus.UNAUTHORIZED)
                    .body(Map.of("error", "Wrong password."));
        }
        String token=jwtUtil.generateToken(dbUser);


        return ResponseEntity.ok(Map.of(
                "message", "Login successful",
                "id", dbUser.getId(),
                "name", dbUser.getName(),
                "email", dbUser.getEmail(),
                "token",token
        ));
    }
    @GetMapping("/api/login/verify")
    public ResponseEntity<String> verifyToken(@RequestHeader(value = "Authorization") String auth) {
        if(auth==null){
            return ResponseEntity.status(401).body("Token is missing");
        }
        else if(!auth.startsWith("Bearer ")){
            return ResponseEntity.status(401).body("Invalid fromat");
        }
        else {
            String token = auth.substring(7);
            if (token.isBlank()) {
                return ResponseEntity.status(401).body("Token cannot be null");
            }

            if (!jwtUtil.validateToken(token)) {
                return ResponseEntity.status(401).body("Invalid or expired token");
            }

            return ResponseEntity.ok("Token is valid");
        }

    }

}
