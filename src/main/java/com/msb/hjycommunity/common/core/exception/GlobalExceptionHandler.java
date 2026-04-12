package com.msb.hjycommunity.common.core.exception;

import com.msb.hjycommunity.common.core.domain.BaseResponse;
import org.springframework.web.bind.annotation.ExceptionHandler;
import org.springframework.web.bind.annotation.ResponseBody;
import org.springframework.web.bind.annotation.RestControllerAdvice;

/**
 * @author flylight
 * @version 1.0
 * @Date 2026/4/11 - 04 - 11 - 下午7:50
 * @Description com.msb.hjycommunity.common.core.exception
 */
@RestControllerAdvice
public class GlobalExceptionHandler {
    /**
    * 基础异常
    * @param e
    * @return: com.msb.hjycommunity.common.core.domain.BaseResponse
    */
    @ExceptionHandler(BaseException.class)
    @ResponseBody
    public BaseResponse handleBaseException(BaseException e) {
        return BaseResponse.fail(e.getDefaultMessage());
    }
}
