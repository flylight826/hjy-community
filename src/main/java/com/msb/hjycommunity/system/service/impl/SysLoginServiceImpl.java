package com.msb.hjycommunity.system.service.impl;

import com.msb.hjycommunity.common.core.exception.BaseException;
import com.msb.hjycommunity.common.core.exception.UserPasswordNotMatchException;
import com.msb.hjycommunity.common.utils.Constants;
import com.msb.hjycommunity.common.utils.RedisCache;
import com.msb.hjycommunity.common.core.exception.CaptchaNotMatchException;
import com.msb.hjycommunity.system.domain.LoginUser;
import com.msb.hjycommunity.system.service.SysLoginService;
import com.msb.hjycommunity.system.service.TokenService;
import org.apache.poi.ss.formula.functions.T;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.security.authentication.AuthenticationManager;
import org.springframework.security.authentication.UsernamePasswordAuthenticationToken;
import org.springframework.security.core.Authentication;
import org.springframework.stereotype.Service;

/**
 * @author flylight
 * @version 1.0
 * @Date 2026/4/19 - 04 - 19 - 下午5:17
 * @Description com.msb.hjycommunity.system.service.impl
 */
@Service
public class SysLoginServiceImpl implements SysLoginService {
    @Autowired
    private RedisCache redisCache;
    @Autowired
    private AuthenticationManager authenticationManager;
    @Autowired
    private TokenService tokenService;

    @Override
    public String login(String username, String password, String code, String uuid) {
        //1.从redis中获取验证码,判断是否正确
        String key = Constants.CAPTCHA_CODE_KEY + uuid;
        String cache = redisCache.getCacheObject(key);
        redisCache.deleteObject(key);

        if (cache == null || !code.equalsIgnoreCase(cache)) {
            throw new CaptchaNotMatchException();
        }

        //2.进行用户认证
        Authentication authentication = null;
        try {
            UsernamePasswordAuthenticationToken token = new UsernamePasswordAuthenticationToken(username, password);
            authentication = authenticationManager.authenticate(token);
        }catch (Exception e) {
                throw new UserPasswordNotMatchException();
        }

        //3. 获取经过身份验证的用户的主体信息
        LoginUser loginUser = (LoginUser)authentication.getPrincipal();


        return tokenService.createToken(loginUser);
    }
}
