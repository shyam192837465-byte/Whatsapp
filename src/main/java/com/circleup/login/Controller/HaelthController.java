package com.circleup.login.Controller;

import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
public class HaelthController {
    @GetMapping("/health")
    public String health(){
        return "Login Service is running";
    }
}
