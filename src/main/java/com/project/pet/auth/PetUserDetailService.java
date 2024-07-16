package com.project.pet.auth;

import com.project.pet.domain.PetUserDetails;
import org.springframework.security.core.userdetails.UserDetails;
import org.springframework.security.core.userdetails.UserDetailsService;
import org.springframework.security.core.userdetails.UsernameNotFoundException;
import org.springframework.stereotype.Component;

/**
 * 用户认证
 *
 * @Author 邹强
 * @Date 2024/7/7
 * @Version 1.0.0
 */
@Component
public class PetUserDetailService implements UserDetailsService {
    @Override
    public UserDetails loadUserByUsername(String username) throws UsernameNotFoundException {
        PetUserDetails petUserDetails = new PetUserDetails();

        petUserDetails.setUsername("root");
        petUserDetails.setName("qzou");
        return petUserDetails;
    }
}
