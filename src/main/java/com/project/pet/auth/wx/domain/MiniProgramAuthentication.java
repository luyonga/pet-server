package com.project.pet.auth.wx.domain;

import lombok.Getter;
import lombok.Setter;
import org.springframework.security.core.Authentication;
import org.springframework.security.core.GrantedAuthority;

import java.util.Collection;
import java.util.Collections;

/**
 * 小程序登录认证对象
 */
public class MiniProgramAuthentication implements Authentication {
    
    @Getter
    private MiniProgramUserInfo userInfo;
    private boolean authenticated = true;
    @Setter
    private Object details;
    
    public MiniProgramAuthentication(MiniProgramUserInfo userInfo) {
        this.userInfo = userInfo;
    }
    
    @Override
    public Collection<? extends GrantedAuthority> getAuthorities() {
        return Collections.emptyList();
    }
    
    @Override
    public Object getCredentials() {
        return null;
    }
    
    @Override
    public Object getDetails() {
        return details;
    }

    @Override
    public Object getPrincipal() {
        return userInfo;
    }
    
    @Override
    public boolean isAuthenticated() {
        return authenticated;
    }
    
    @Override
    public void setAuthenticated(boolean isAuthenticated) throws IllegalArgumentException {
        this.authenticated = isAuthenticated;
    }
    
    @Override
    public String getName() {
        return userInfo.getOpenid();
    }

}