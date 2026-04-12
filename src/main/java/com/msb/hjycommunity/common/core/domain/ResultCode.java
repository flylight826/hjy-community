package com.msb.hjycommunity.common.core.domain;

import lombok.AllArgsConstructor;

/**
 * @author flylight
 * @version 1.0
 * @Date 2026/4/11 - 04 - 11 - 下午6:31
 * @Description com.msb.hjycommunity.common.core.domain
 */

public enum ResultCode {
    /**操作成功**/
    SUCCESS("200","操作成功"),

    /**操作失败**/
    ERROR("500","操作失败");

    /**
     * 自定义状态码
      **/
    private String code;

    public String getCode() {
        return code;
    }

    public String getMessage() {
        return message;
    }

    ResultCode(String code, String message) {
        this.code = code;
        this.message = message;
    }

    /**自定义描述**/
    private String message;
}
