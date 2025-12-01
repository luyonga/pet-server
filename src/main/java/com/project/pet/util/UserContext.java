package com.project.pet.util;

import com.project.pet.domain.User;
import org.springframework.security.core.context.SecurityContextHolder;

public class UserContext {
    public static User get(){
        return (User)SecurityContextHolder.getContext().getAuthentication().getPrincipal();
    }
}
