package com.project.pet.domain;

import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

/**
 * 返回信息
 *
 * @Author 邹强
 * @Date 2024/7/9
 * @Version 1.0.0
 */
@Data
@AllArgsConstructor
@NoArgsConstructor
public class Response<T extends Object> {
    public static final String SUCCESS_CODE = "0";
    public static final String ERROR_CODE = "1";

    private String code;
    private String msg;
    private T data;

    public Response(T data) {
        this.setData(data);
    }

    public boolean success() {
        return SUCCESS_CODE.equals(code);
    }

    public boolean error() {
        return !success();
    }
}
