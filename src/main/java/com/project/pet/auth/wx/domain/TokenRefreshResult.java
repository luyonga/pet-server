package com.project.pet.auth.wx.domain;

import lombok.Data;

@Data
public class TokenRefreshResult {
    private String token;
    private Long expiresIn;
    
    public TokenRefreshResult(String token, Long expiresIn) {
        this.token = token;
        this.expiresIn = expiresIn;
    }
}