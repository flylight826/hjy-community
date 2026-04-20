package com.msb.hjycommunity.system.service.impl;

import com.baomidou.mybatisplus.core.toolkit.StringUtils;
import com.msb.hjycommunity.system.mapper.SysMenuMapper;
import com.msb.hjycommunity.system.service.SysMenuService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.Collections;
import java.util.HashSet;
import java.util.List;
import java.util.Set;

/**
 * @author flylight
 * @version 1.0
 * @Date 2026/4/19 - 04 - 19 - 下午9:16
 * @Description com.msb.hjycommunity.system.service.impl
 */
@Service
public class SysMenuServiceImpl implements SysMenuService {

    @Autowired
    private SysMenuMapper sysMenuMapper;

    @Override
    public Set<String> selectMenuPermsByUserId(Long userId) {
        List<String> menuList = sysMenuMapper.selectMenuPermissionByUserId(userId);
        HashSet<String> menuSet = new HashSet<String>();
        for (String menu : menuList) {
            if(StringUtils.isNotBlank(menu)){
                menuSet.add(menu);
            }
        }
        return menuSet;
    }
}
