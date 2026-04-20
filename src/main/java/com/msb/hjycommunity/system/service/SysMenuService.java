package com.msb.hjycommunity.system.service;

import com.msb.hjycommunity.system.domain.SysMenu;
import com.msb.hjycommunity.system.domain.vo.RouterVo;

import java.util.List;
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

    /**
     * 根据用户ID 查询菜单树信息
     * @param userId
     * @return 菜单列表
     */
    public List<SysMenu> selectMenuTreeByUserId(Long userId);

    /**
     * 构建前端路由所需要的菜单
     * public List<RouterVo> buildMenus(List<SysMenu> menus);
     * @param menus 菜单列表
     * @return 路由列表
     */
    public List<RouterVo> buildMenus(List<SysMenu> menus);
}
