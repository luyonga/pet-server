package com.project.pet.auth.domain;

import com.fasterxml.jackson.annotation.JsonIgnore;
import com.project.pet.domain.User;
import lombok.Data;
import org.springframework.security.core.GrantedAuthority;
import org.springframework.security.core.userdetails.UserDetails;

import java.io.Serializable;
import java.util.Collection;
import java.util.List;

/**
 * 用户
 *
 * @Author 邹强
 * @Date 2024/7/14
 * @Version 1.0.0
 */
@Data
public class PetUserDetail implements Serializable, UserDetails {
    private static final long serialVersionUID = 1L;

    private User user;

    @JsonIgnore
    @Override
    public Collection<? extends GrantedAuthority> getAuthorities() {
        return List.of();
    }

    @JsonIgnore
    @Override
    public String getPassword() {
        return this.getUser().getPassword();
    }

    @JsonIgnore
    @Override
    public String getUsername() {
        return this.getUser().getUsername();
    }

    @JsonIgnore
    @Override
    public boolean isAccountNonExpired() {
//        return this.getUser().getStatus() == "0";
        return true;
    }

    @JsonIgnore
    @Override
    public boolean isAccountNonLocked() {
//        return this.getUser().getStatus() == "0";
        return true;
    }

    @JsonIgnore
    @Override
    public boolean isCredentialsNonExpired() {
//        return this.getUser().getStatus() == "0";
        return true;
    }

    @JsonIgnore
    @Override
    public boolean isEnabled() {
//        return this.getUser().getStatus() == "0";
        return true;
    }
}
