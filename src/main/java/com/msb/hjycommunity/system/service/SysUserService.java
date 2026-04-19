package com.msb.hjycommunity.system.service;

import com.msb.hjycommunity.system.domain.SysUser;

/**
 * @author flylight
 * @version 1.0
 * @Date 2026/4/19 - 04 - 19 - 下午4:49
 * @Description com.msb.hjycommunity.system.service
 */
public interface SysUserService {
    /**
     * 通过用户名查询用户
     * @param userName
     * @return: com.msb.hjycommunity.system.domain.SysUser
     */
    public SysUser selectUserByUserName(String userName);
}
