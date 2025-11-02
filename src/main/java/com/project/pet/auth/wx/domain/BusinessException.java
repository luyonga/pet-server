package com.project.pet.auth.wx.domain;

import lombok.Getter;

@Getter
public class BusinessException extends RuntimeException{

    private final String code;
    public BusinessException(String code, String msg) {
        super(msg);
        this.code=code;
    }
}
