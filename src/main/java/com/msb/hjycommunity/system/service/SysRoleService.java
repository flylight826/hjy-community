package com.msb.hjycommunity.system.service;

import java.util.Set;

/**
 * @author flylight
 * @version 1.0
 * @Date 2026/4/19 - 04 - 19 - 下午9:13
 * @Description com.msb.hjycommunity.system.service
 */
public interface SysRoleService {

    /**
     * 根据用户ID查询角色信息
     * @param userId
     * @return 角色权限列表
     */
    public Set<String> selectRolePermissionByUserId(Long userId);
}
