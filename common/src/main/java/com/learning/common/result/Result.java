package com.learning.common.result;

import java.io.Serializable;

public class Result<T> implements Serializable {
    private long code;
    private String message;
    private T data;

    private Result() {}

    public static <T> Result<T> success(T data) {
        Result<T> r = new Result<>();
        r.code = ResultCode.SUCCESS.getCode();
        r.message = ResultCode.SUCCESS.getMessage();
        r.data = data;
        return r;
    }

    public static <T> Result<T> success() {
        return success(null);
    }

    public static <T> Result<T> failed(String message) {
        Result<T> r = new Result<>();
        r.code = ResultCode.FAILED.getCode();
        r.message = message;
        return r;
    }

    public static <T> Result<T> failed(ResultCode resultCode) {
        Result<T> r = new Result<>();
        r.code = resultCode.getCode();
        r.message = resultCode.getMessage();
        return r;
    }

    public static <T> Result<T> unauthorized(String message) {
        Result<T> r = new Result<>();
        r.code = ResultCode.UNAUTHORIZED.getCode();
        r.message = message;
        return r;
    }

    public long getCode() { return code; }
    public String getMessage() { return message; }
    public T getData() { return data; }
}
