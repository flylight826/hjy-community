package com.msb.hjycommunity.system.service;

import com.msb.hjycommunity.system.domain.LoginUser;
import javax.servlet.http.HttpServletRequest;

/**
 * @author flylight
 * @version 1.0
 * @Date 2026/4/19 - 04 - 19 - 下午5:26
 * @Description com.msb.hjycommunity.system.service
 */
public interface TokenService {

    /**
     * 创建令牌
     * @param loginUser
     * @return
     */
    public String createToken(LoginUser loginUser);

    /**
     * 刷新令牌有效期&缓存用户信息
     * @param loginUser
     */
    public void refreshToken(LoginUser loginUser);

    /**
     * 获取用户身份信息
     * @param request
     * @return
     */
    LoginUser getLoginUser(HttpServletRequest request);

    /**
     * 验证令牌有效期
     * @param loginUser
     */
    public void verifyToken(LoginUser loginUser);

    /**
     * 设置用户
     * @param loginUser
     */
    public void setLoginUser(LoginUser loginUser);

    /**
     * 删除用户
     * @param token
     */
    public void delLoginUser(String token);
}
