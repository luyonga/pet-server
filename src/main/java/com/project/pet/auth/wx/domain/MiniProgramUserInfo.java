package com.project.pet.auth.wx.domain;

import lombok.Data;

@Data
public class MiniProgramUserInfo {
    private String openid;
    private String unionid;
    private String loginType;
    private String nickname;
    private String avatarUrl;

    private String userId;
    private String username;
}