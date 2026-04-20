package com.msb.hjycommunity.system.service;

import java.util.Set;

/**
 * @author flylight
 * @version 1.0
 * @Date 2026/4/19 - 04 - 19 - 下午9:16
 * @Description com.msb.hjycommunity.system.service
 */
public interface SysMenuService {

    /**
     * 根据用户Id查询用户权限
     * @param userId
     * @return 角色菜单列表
     */
    public Set<String> selectMenuPermsByUserId(Long userId);
}
