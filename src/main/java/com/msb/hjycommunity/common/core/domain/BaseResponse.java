package com.msb.hjycommunity.common.core.domain;

import java.io.Serializable;

/**
 * @author flylight
 * @version 1.0
 * @Date 2026/4/11 - 04 - 11 - 下午6:35
 * @Description com.msb.hjycommunity.common.core.domain
 */
public class BaseResponse<T> implements Serializable {
    private static final long serialVersionUID = 1901152752394073986L;
    /*响应状态码*/
    private String code;
    /*响应结果描述*/
    private String message;
    /*返回的数据*/
    private T data;

    /**
     * 成功返回
     * @param data
     * @return: com.msb.hjycommunity.common.core.domain.BaseResponse<T>
     */
    public static <T> BaseResponse<T> success(T data) {
        BaseResponse<T> response = new BaseResponse<>();
        response.setCode(ResultCode.SUCCESS.getCode());
        response.setMessage(ResultCode.SUCCESS.getMessage());
        response.setData(data);
        return response;
    }

    /**
     * 失败返回
     * @param message
     * @return: com.msb.hjycommunity.common.core.domain.BaseResponse<T>
     */
    public static <T> BaseResponse<T> fail(String message) {
        BaseResponse<T> response = new BaseResponse<>();
        response.setCode(ResultCode.ERROR.getCode());
        response.setMessage(message);
        return response;
    }

    /**
     * 失败返回
     * @param code
     * @param message
     * @return
     * @param <T>
     */
    public static <T> BaseResponse<T> fail(String code, String message) {
        BaseResponse<T> response = new BaseResponse<>();
        response.setCode(code);
        response.setMessage(message);
        return response;
    }

    public String getCode() {
        return code;
    }

    public void setCode(String code) {
        this.code = code;
    }

    public String getMessage() {
        return message;
    }

    public void setMessage(String message) {
        this.message = message;
    }

    public T getData() {
        return data;
    }

    public void setData(T data) {
        this.data = data;
    }
}
