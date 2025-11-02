package com.project.pet.auth.wx.domain;

import lombok.Data;

import javax.validation.constraints.NotBlank;

@Data
public class TokenRefreshRequest {
    @NotBlank(message = "token不能为空")
    private String token;
}