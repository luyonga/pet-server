package com.project.pet.auth;

import com.project.pet.auth.domain.PetUserDetail;
import com.project.pet.domain.User;
import com.project.pet.service.UserService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.security.core.userdetails.UserDetails;
import org.springframework.security.core.userdetails.UserDetailsService;
import org.springframework.security.core.userdetails.UsernameNotFoundException;
import org.springframework.stereotype.Service;

/**
 * 用户认证
 *
 * @Author 邹强
 * @Date 2024/7/7
 * @Version 1.0.0
 */
@Service
public class AuthorizeService implements UserDetailsService {

    @Autowired
    private UserService userService;

    @Override
    public UserDetails loadUserByUsername(String username) throws UsernameNotFoundException {
        User user = userService.getUserByUsername(username);
        if (user == null) {
            throw new UsernameNotFoundException(username);
        }
        PetUserDetail userDetail = new PetUserDetail();
        userDetail.setUser(user);

        return userDetail;
    }
}
