package com.circleup.login.provider;

import com.circleup.login.model.AuthUser;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Component;

import java.util.Optional;

@Component
public interface UserProvider {
    Optional<AuthUser> findByEmail(String email);

}
