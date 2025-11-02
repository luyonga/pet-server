package com.project.pet.auth.wx.domain;

import lombok.Data;

import javax.validation.constraints.NotBlank;

@Data
public class UserInfoRequest {
    @NotBlank(message = "encryptedData不能为空")
    private String encryptedData;
    
    @NotBlank(message = "iv不能为空")
    private String iv;
}