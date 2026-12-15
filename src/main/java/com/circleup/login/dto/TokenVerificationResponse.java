package com.circleup.login.dto;

public class TokenVerificationResponse {
    private boolean vaild;
    private String userId;
    private String message;

    public TokenVerificationResponse(boolean vaild, String userId, String message) {
        this.vaild = vaild;
        this.userId = userId;
        this.message = message;
    }

    public boolean isValid() {
        return vaild;
    }

    public String getUserId() {
        return userId;
    }

    public String getMessage() {
        return message;
    }
}
