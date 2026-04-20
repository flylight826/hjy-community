package com.msb.hjycommunity.common.core.domain;

import lombok.Data;

import java.io.Serializable;

/**
 * @author flylight
 * @version 1.0
 * @Date 2026/4/11 - 04 - 11 - 下午6:35
 * @Description com.msb.hjycommunity.common.core.domain
 */
@Data
public class BaseResponse<T> implements Serializable {
    private static final long serialVersionUID = 1901152752394073986L;
    /*响应状态码*/
    private int code;
    /*响应结果描述*/
    private String msg;
    /*返回的数据*/
    private T data;
    /*返回的数据*/
    private boolean success;

    /**
     * 成功返回
     *
     * @param data
     * @return: com.msb.hjycommunity.common.core.domain.BaseResponse<T>
     */
    public static <T> BaseResponse<T> success(T data) {
        BaseResponse<T> response = new BaseResponse<>();
        response.setCode(Integer.parseInt(ResultCode.SUCCESS.getCode()));
        response.setMsg(ResultCode.SUCCESS.getMessage());
        response.setData(data);
        response.setSuccess(true);
        return response;
    }

    /**
     * 失败返回
     *
     * @param message
     * @return: com.msb.hjycommunity.common.core.domain.BaseResponse<T>
     */
    public static <T> BaseResponse<T> fail(String message) {
        BaseResponse<T> response = new BaseResponse<>();
        response.setCode(Integer.parseInt(ResultCode.ERROR.getCode()));
        response.setMsg(message);
        return response;
    }

    /**
     * 失败返回
     *
     * @param code
     * @param message
     * @param <T>
     * @return
     */
    public static <T> BaseResponse<T> fail(String code, String message) {
        BaseResponse<T> response = new BaseResponse<>();
        response.setCode(Integer.parseInt(code));
        response.setMsg(message);
        return response;
    }

    public static <T> BaseResponse<T> fail(String code, String message, boolean success) {
        BaseResponse<T> response = new BaseResponse<>();
        response.setCode(Integer.parseInt(code));
        response.setMsg(message);
        response.setSuccess(success);
        return response;
    }


}
