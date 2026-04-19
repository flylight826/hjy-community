package com.msb.hjycommunity.common.core.exception;

import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

/**
 * @author flylight
 * @version 1.0
 * @Date 2026/4/11 - 04 - 11 - 下午7:45
 * @Description com.msb.hjycommunity.common.core.exception
 */
public class BaseException extends RuntimeException {
    /**
    * 错误码
     */
    private String code;


    /**
    * 错误消息
     */
     private String defaultMessage;

    public String getCode() {
        return code;
    }

    public String getDefaultMessage() {
        return defaultMessage;
    }
    public BaseException(String code, String defaultMessage) {
        this.code = code;
        this.defaultMessage = defaultMessage;
    }
    public BaseException(){

    }
    public BaseException(String defaultMessage){
        this.defaultMessage = defaultMessage;
    }
}
