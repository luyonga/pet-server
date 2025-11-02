package com.project.pet.auth.wx.domain;

import lombok.Data;

@Data
public class LoginResult {
    private String token;
    private String openid;
    private Long expiresIn;
    
    public LoginResult(String token, String openid, Long expiresIn) {
        this.token = token;
        this.openid = openid;
        this.expiresIn = expiresIn;
    }
}
