package com.circleup.login.provider;

import com.circleup.login.model.AuthUser;
import com.circleup.login.repository.UserRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Component;

import java.util.Optional;

@Component
public class DatabaseProvider implements UserProvider{
    @Autowired
    private UserRepository userepo;

    public DatabaseProvider(UserRepository userepo) {

        this.userepo = userepo;
    }
    @Override
    public Optional<AuthUser> findByEmail(String email){
        return userepo.findByEmail(email);
    }

}
