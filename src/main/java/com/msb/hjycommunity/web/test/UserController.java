package com.msb.hjycommunity.web.test;

import com.msb.hjycommunity.common.core.domain.BaseResponse;
import com.msb.hjycommunity.common.core.exception.BaseException;
import org.apache.poi.ss.formula.functions.T;
import org.springframework.stereotype.Controller;
import org.springframework.validation.BindingResult;
import org.springframework.validation.FieldError;
import org.springframework.validation.annotation.Validated;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import java.util.List;

/**
 * @author flylight
 * @version 1.0
 * @Date 2026/4/11 - 04 - 11 - 下午6:44
 * @Description com.msb.hjycommunity.web.test
 */
@RestController
@RequestMapping("/user")
public class UserController {

    @RequestMapping("/queryUserById")
    public BaseResponse<User> queryUserById(String userId) {
        if (userId == null || userId.equals("")) {
            return BaseResponse.fail("查询用户信息失败！");
        }else {
            return BaseResponse.success(new User(userId,"txl"));
        }
    }

    /*@RequestMapping("/addUser")
    public BaseResponse addUser(@Validated User user, BindingResult bindingResult) {
        if (bindingResult.hasErrors()) {
            return BaseResponse.fail(bindingResult.getFieldError().getDefaultMessage());
        }
        return BaseResponse.success("ok...");
    }*/
    @RequestMapping("/addUser")
    public BaseResponse addUser(@Validated User user, BindingResult bindingResult){

        List<FieldError> fieldErrors = bindingResult.getFieldErrors();

        //如果参数校验失败，会将错误信息封装成对象组装在 BindingResult
        if(!fieldErrors.isEmpty()){
            return BaseResponse.fail(fieldErrors.get(0).getDefaultMessage());
        }

        return BaseResponse.success("OK");
    }
    @RequestMapping("/queryUser")
    public BaseResponse queryUser(User user){

        //模拟查询失败抛出异常
        throw new BaseException("500","测试异常类！");
    }
}
