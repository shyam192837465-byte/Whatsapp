//package com.circleup.login.config;
package com.circleup.register;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.security.config.annotation.web.builders.HttpSecurity;
import org.springframework.security.config.http.SessionCreationPolicy;
import org.springframework.security.crypto.bcrypt.BCryptPasswordEncoder;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.security.web.SecurityFilterChain;
import jakarta.servlet.DispatcherType;



@Configuration

public class SecurityConfig{
    @Bean
    public PasswordEncoder passwordEncoder(){
        return new BCryptPasswordEncoder();

    }
    @Bean
    public SecurityFilterChain  securityFilterChain(HttpSecurity http) throws Exception {
        http.authorizeHttpRequests(auth->auth
                .dispatcherTypeMatchers(DispatcherType.ERROR).permitAll()
                .requestMatchers("/api/login","/health","/api/login/verify","/api/register","/h2-console/**").permitAll()
                .anyRequest().authenticated()
        );
        http.sessionManagement(session-> session
                .sessionCreationPolicy(SessionCreationPolicy.STATELESS));

        http.csrf(csrf->csrf.disable());
        http.headers(headers -> headers
                .frameOptions(frame -> frame.sameOrigin()));
        return http.build();
    }

}