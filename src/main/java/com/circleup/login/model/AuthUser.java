package com.circleup.login.model;

import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.Id;
import jakarta.persistence.Table;

@Entity
@Table(name="auth_user")

public class AuthUser {
    @Id
    @GeneratedValue
    //specided authenticted user
    private String userid;
    private String email;
    private String passwordHash;


    public AuthUser() {

    }

    public AuthUser(String userid, String email, String passwordHash) {
        this.userid = userid;
        this.email = email;
        this.passwordHash = passwordHash;
    }

    public String getEmail() {
        return email;
    }

    public void setEmail(String email) {
        this.email = email;
    }

    public String getUserid() {
        return userid;
    }

    public void setUserid(String userid) {
        this.userid = userid;
    }

    public String getPasswordHash() {
        return passwordHash;
    }

    public void setPasswordHash(String passwordHash) {
        this.passwordHash = passwordHash;
    }

    public String getUserId() {
        return userid;
    }
}
