package com.msb.hjycommunity.common.core.exception;

import org.springframework.security.core.AuthenticationException;

/**
 * @author flylight
 * @version 1.0
 * @Date 2026/4/17 - 04 - 17 - 下午9:09
 * @Description com.msb.springsecurity_example2.exception
 */
public class CaptchaNotMatchException extends CustomException {
    public CaptchaNotMatchException() {
        super("验证码错误",400);
    }
}
