package com.circleup.register;

import lombok.RequiredArgsConstructor;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import javax.swing.text.html.Option;

@RestController
@RequestMapping("/api/profile")
@RequiredArgsConstructor
public class ProfileController {
    private final UserRepository userRepository;
    private final ProfileServices profileServices;
    @GetMapping("/{id}")
        public ResponseEntity<User> viewProfile(@PathVariable Long id)
        {
            return new ResponseEntity<>(profileServices.getUserById(id), HttpStatus.OK);
        }

    @PatchMapping ("/me/{id}")
        public ResponseEntity<User> viewProfile(@PathVariable Long id,@RequestBody RegisterRequest registerRequest)
        {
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
