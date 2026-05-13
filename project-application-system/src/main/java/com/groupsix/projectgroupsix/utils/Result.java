package com.groupsix.projectgroupsix.utils;


/**
 * @CreateTime: 2022-11-22  16:36
 * @Description: 通用结果集封装
 */
public class Result<T> {

    private static final Integer SUCCESS = 200;

    private static final Integer FAIL = 500;

    private Integer code;

    private String message;

    private T Data;

    public Result(Integer code) {
        this.code = code;
    }

    public Result(Integer code, String message) {
        super();
        this.code = code;
        this.message = message;
    }

    public Result(Integer code, String message, T data) {
        super();
        this.code = code;
        this.message = message;
        Data = data;
    }

    public Result() {

    }

    public Integer getCode() {
        return code;
    }

    public void setCode(Integer code) {
        this.code = code;
    }

    public String getMessage() {
        return message;
    }

    public void setMessage(String message) {
        this.message = message;
    }

    public T getData() {
        return Data;
    }

    public void setData(T data) {
        Data = data;
    }

    public static <T> Result<T> ok(T object) {
        return new Result<T>(SUCCESS, "", object);
    }

    public static <T> Result<T> ok() {
        return new Result<T>(SUCCESS);
    }

    public static <T> Result<T> ok(String msg,T object) {
        return new Result<T>(SUCCESS,msg,object);
    }

    public static <T> Result<T> error(String message) {
        return new Result<T>(FAIL, message);
    }

    public static <T> Result<T> error() {
        return new Result<T>(FAIL);
    }

    public static <T> Result<T> error(String message, T object) {
        return new Result<T>(FAIL, message, object);
    }

    public static <T> Result<T> error(Integer code, String message) {
        return new Result<T>(code, message);
    }

    public static <T> Result<T> error(Integer code, String message, T object) {
        return new Result<T>(code, message, object);
    }
}

