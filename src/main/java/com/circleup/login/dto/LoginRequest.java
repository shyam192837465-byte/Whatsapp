package com.circleup.login.dto;

//import com.fasterxml.jackson.annotation.JsonTypeId;
import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.Id;
import jakarta.validation.constraints.Email;
import jakarta.validation.constraints.NotBlank;
import lombok.Data;
import lombok.RequiredArgsConstructor;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Component;




@RequiredArgsConstructor

@Data
public class LoginRequest {




    @Email
    @NotBlank
    private String email;
    @NotBlank
    private String password;

}
