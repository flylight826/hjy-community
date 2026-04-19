package com.msb.hjycommunity.system.service;

/**
 * @author flylight
 * @version 1.0
 * @Date 2026/4/19 - 04 - 19 - 下午5:17
 * @Description com.msb.hjycommunity.system.service
 */
public interface SysLoginService {
    public String login(String username, String password, String code, String uuid);
}
