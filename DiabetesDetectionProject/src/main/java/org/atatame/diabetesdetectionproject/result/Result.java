package org.atatame.diabetesdetectionproject.result;

import lombok.Data;

@Data
public class Result<T> {
    //状态码
    private Integer code;

    //提示信息
    private String message;

    //返回数据
    private T body;

    private static <T> Result<T> build(T body) {
        Result<T> result = new Result<T>();
        result.setBody(body);
        return result;
    }

    public static <T> Result<T> build(T body, ResultEnum resultEnum) {
        Result<T> result = build(body);
        result.setCode(resultEnum.getCode());
        result.setMessage(resultEnum.getMessage());
        return result;
    }

    public static <T> Result<T> ok(T body) {
        return build(body, ResultEnum.SUCCESS);
    }

    public static <T> Result<T> ok() {
        return build(null, ResultEnum.SUCCESS);
    }

    public static <T> Result<T> error() {
        return build(null, ResultEnum.FAIL);
    }

    public static <T> Result<T> error(ResultEnum resultEnum) {
        return build(null, resultEnum);
    }

    public static <T> Result<T> error(T error) {
        return build(error, ResultEnum.FAIL);
    }


    public static <T> Result<T> error(Integer code,String message) {//自定义错误
        Result<T> result = new Result<T>();
        result.setCode(code);
        result.setMessage(message);
        return result;
    }
}
