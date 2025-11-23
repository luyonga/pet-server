package com.project.pet.domain;

import com.baomidou.mybatisplus.extension.plugins.pagination.Page;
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
public class Response<T> {
    public static final String SUCCESS_CODE = "0";
    public static final String ERROR_CODE = "1";

    private String code = SUCCESS_CODE;
    private String msg;
    private T data;

    public Response(T data) {
        this.setData(data);
    }

    public static <T> Response<T> success(T data) {
        return new Response<>(data);
    }

    public boolean isSuccess() {
        return SUCCESS_CODE.equals(code);
    }

    public boolean isError() {
        return !isSuccess();
    }
}
