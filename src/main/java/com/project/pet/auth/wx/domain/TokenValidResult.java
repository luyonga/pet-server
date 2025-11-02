package com.project.pet.auth.wx.domain;

import lombok.Data;

@Data
public class TokenValidResult {
    private boolean valid;
    
    public TokenValidResult(boolean valid) {
        this.valid = valid;
    }
}
