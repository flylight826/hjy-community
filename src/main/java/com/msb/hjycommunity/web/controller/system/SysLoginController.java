package com.msb.hjycommunity.web.controller.system;

import com.msb.hjycommunity.common.core.domain.BaseResponse;
import com.msb.hjycommunity.common.utils.ChainedMap;
import com.msb.hjycommunity.common.utils.ServletUtils;
import com.msb.hjycommunity.system.domain.LoginUser;
import com.msb.hjycommunity.system.domain.SysMenu;
import com.msb.hjycommunity.system.domain.SysUser;
import com.msb.hjycommunity.system.domain.vo.LoginBody;
import com.msb.hjycommunity.system.domain.vo.RouterVo;
import com.msb.hjycommunity.system.service.SysLoginService;
import com.msb.hjycommunity.system.service.SysMenuService;
import com.msb.hjycommunity.system.service.SysPermissionService;
import com.msb.hjycommunity.system.service.TokenService;
import com.msb.hjycommunity.system.service.impl.TokenServiceImpl;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RestController;

import java.util.List;
import java.util.Set;

/**
 * @author flylight
 * @version 1.0
 * @Date 2026/4/19 - 04 - 19 - 下午5:33
 * @Description com.msb.hjycommunity.web.controller.system
 */
@RestController
public class SysLoginController {
    @Autowired
    private SysLoginService sysLoginService;

    @Autowired
    private SysPermissionService sysPermissionService;

    @Autowired
    private TokenService tokenService;

    @Autowired
    private SysMenuService sysMenuService;


    @PostMapping("/login")
    public ChainedMap login(@RequestBody LoginBody loginBody) {
        String token = sysLoginService.login(loginBody.getUsername(), loginBody.getPassword(), loginBody.getCode(), loginBody.getUuid());
        return ChainedMap.create().set("token", token);
    }

    @GetMapping("/getInfo")
    public ChainedMap getInfo() {
        //用户信息
        LoginUser loginUser = tokenService.getLoginUser(ServletUtils.getRequest());
        SysUser sysUser = loginUser.getUser();
        //角色集合
        Set<String> rolePermission = sysPermissionService.getRolePermission(sysUser);
        //权限集合
        Set<String> menuPermission = sysPermissionService.getMenuPermission(sysUser);

        ChainedMap map = ChainedMap.create().set("code", 200).set("msg", "操作成功");
        map.put("user", sysUser);
        map.put("roles", rolePermission);
        map.put("permissions", menuPermission);
        return map;
    }

    /**
     * 获取路由信息
     *
     * @return 路由信息
     */
    @GetMapping("/getRouters")
    public BaseResponse getRouters() {
        //用户信息
        LoginUser loginUser = tokenService.getLoginUser(ServletUtils.getRequest());
        SysUser sysUser = loginUser.getUser();

        //获取菜单列表
        List<SysMenu> menuTreeByUserId = sysMenuService.selectMenuTreeByUserId(sysUser.getUserId());

        //转换为前端需要的路由列表
        List<RouterVo> routerVos = sysMenuService.buildMenus(menuTreeByUserId);
        return BaseResponse.success(routerVos);
    }

}
