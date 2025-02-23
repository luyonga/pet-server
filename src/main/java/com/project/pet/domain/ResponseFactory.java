package com.project.pet.domain;

/**
 * @Author 邹强
 * @Date 2024/7/9
 * @Version 1.0.0
 */
public class ResponseFactory {
    public static Response success() {
        Response response = new Response();
        response.setCode(Response.SUCCESS_CODE);
        return response;
    }

    public static <T> Response<T> success(T data) {
        Response<T> response = new Response<T>();
        response.setCode(Response.SUCCESS_CODE);
        response.setData(data);
        return response;
    }

    public static <T> Response<T> success(T data, String msg) {
        Response<T> response = new Response<>();
        response.setCode(Response.SUCCESS_CODE);
        response.setMsg(msg);
        response.setData(data);
        return response;
    }

    public static Response error() {
        Response response = new Response();
        response.setCode(Response.ERROR_CODE);
        return response;
    }

    public static <T> Response<T> error(T data) {
        Response<T> response = new Response<T>();
        response.setCode(Response.ERROR_CODE);
        response.setData(data);
        return response;
    }

    public static <T> Response<T> error(T data, String msg) {
        Response<T> response = new Response<T>();
        response.setCode(Response.ERROR_CODE);
        response.setData(data);
        response.setMsg(msg);
        return response;
    }
}
