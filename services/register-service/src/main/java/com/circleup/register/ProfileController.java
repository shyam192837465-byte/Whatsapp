package com.circleup.register;

import lombok.RequiredArgsConstructor;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.security.core.Authentication;
import org.springframework.security.core.context.SecurityContextHolder;
import org.springframework.web.bind.annotation.*;

import javax.swing.text.html.Option;

@RestController
@RequestMapping("/api/profile")
@RequiredArgsConstructor
public class ProfileController {

    private final UserRepository userRepository;
    private final ProfileServices profileServices;
    @GetMapping("")
        public ResponseEntity<User> viewProfile()
        {
            Authentication authentication=SecurityContextHolder.getContext().getAuthentication();
            Long id = Long.parseLong(authentication.getPrincipal().toString());
            return new ResponseEntity<>(profileServices.getUserById(id), HttpStatus.OK);
        }

    @PatchMapping ("/me")
        public ResponseEntity<User> viewProfile(@RequestBody RegisterRequest registerRequest)
        {
            Authentication authentication=SecurityContextHolder.getContext().getAuthentication();
            Long id = Long.parseLong(authentication.getPrincipal().toString());
            User user=profileServices.getUserById(id);
            if (registerRequest.getName() != null)
                user.setName(registerRequest.getName());

            if (registerRequest.getEmail() != null)
                user.setEmail(registerRequest.getEmail());

            if (registerRequest.getAge() != null)
                user.setAge(registerRequest.getAge());

            if (registerRequest.getRegion() != null)
                user.setRegion(registerRequest.getRegion());


            return new ResponseEntity<>(profileServices.updateUser(user),HttpStatus.OK);
        }

}
