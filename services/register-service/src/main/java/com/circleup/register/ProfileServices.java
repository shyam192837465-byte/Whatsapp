package com.circleup.register;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

@Service
public class ProfileServices {
    @Autowired
    public UserRepository userRepository;
    @Autowired
    public RegisterRequest registerRequest;
    public User getUserById(Long id)
    {
       return userRepository.findById(id).orElseThrow(()->new RuntimeException("User does not exist")) ;
    }
    public User updateUser(User user)
    {

             return userRepository.save(user);
    }

}
