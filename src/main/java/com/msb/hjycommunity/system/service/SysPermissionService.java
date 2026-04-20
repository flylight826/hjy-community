package com.msb.hjycommunity.system.service;

import com.msb.hjycommunity.system.domain.SysUser;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.HashSet;
import java.util.Set;

/**
 * @author flylight
 * @version 1.0
 * @Date 2026/4/20 - 04 - 20 - 下午3:13
 * @Description com.msb.hjycommunity.system.service
 */
@Service
public class SysPermissionService {

    @Autowired
    private SysRoleService sysRoleService;

    @Autowired
    private SysMenuService sysMenuService;

    /**
     * 获取角色数据权限
     * @param user
     * @return 角色权限信息
     */
    public Set<String> getRolePermission(SysUser user){
        Set<String> roles = new HashSet<>();
        if(user.isAdmin()){
            roles.add("admin");
        }else {
            roles = sysRoleService.selectRolePermissionByUserId(user.getUserId());
        }
        return roles;
    }

    /**
     * 获取菜单数据权限
     * @param user
     * @return 菜单权限信息
     */
    public Set<String> getMenuPermission(SysUser user){
        Set<String> perms = new HashSet<>();
        if(user.isAdmin()){
            perms.add("*:*:*");
        }else {
            perms = sysMenuService.selectMenuPermsByUserId(user.getUserId());
        }
        return perms;
    }
}
