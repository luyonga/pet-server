package com.project.pet.domain;

/**
 * @Author 邹强
 * @Date 2024/7/9
 * @Version 1.0.0
 */
public class ResponseFactory {
    public static Response success() {
        Response Response = new Response();
        Response.setCode(Response.SUCCESS_CODE);
        return Response;
    }

    public static Response success(String msg) {
        Response Response = new Response();
        Response.setCode(Response.SUCCESS_CODE);
        Response.setMsg(msg);
        return Response;
    }

    public static <T> Response<T> success(T data, String msg) {
        Response<T> Response = new Response<>();
        Response.setCode(Response.SUCCESS_CODE);
        Response.setMsg(msg);
        Response.setData(data);
        return Response;
    }

    public static Response error() {
        Response Response = new Response();
        Response.setCode(Response.ERROR_CODE);
        return Response;
    }

    public static Response error(String msg) {
        Response Response = new Response();
        Response.setCode(Response.ERROR_CODE);
        Response.setMsg(msg);
        return Response;
    }
}
