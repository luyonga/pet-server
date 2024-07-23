//package com.project.pet.domain;
//
//import lombok.AllArgsConstructor;
//import lombok.Data;
//import lombok.NoArgsConstructor;
//import org.springframework.security.core.GrantedAuthority;
//import org.springframework.security.core.userdetails.UserDetails;
//
//import java.time.LocalDateTime;
//import java.util.Collection;
//
///**
// * Spring Security用户
// *
// * @Author 邹强
// * @Date 2024/7/7
// * @Version 1.0.0
// */
//@Data
//@AllArgsConstructor
//@NoArgsConstructor
//public class PetUserDetails implements UserDetails {
//    private String id;
//    private String username;
//    private String name;
//    private String headUrl;
//    private String gender;
//    private String email;
//    private String phoneNo;
//    private String status;
//    private LocalDateTime loginTime;
//
//    @Override
//    public Collection<? extends GrantedAuthority> getAuthorities() {
//        return null;
//    }
//
//    @Override
//    public String getPassword() {
//        return null;
//    }
//
//    @Override
//    public boolean isAccountNonExpired() {
//        return false;
//    }
//
//    @Override
//    public boolean isAccountNonLocked() {
//        return false;
//    }
//
//    @Override
//    public boolean isCredentialsNonExpired() {
//        return false;
//    }
//
//    @Override
//    public boolean isEnabled() {
//        return false;
//    }
//}
