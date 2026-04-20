package com.msb.hjycommunity.system.service.impl;

import com.baomidou.mybatisplus.core.toolkit.StringUtils;
import com.msb.hjycommunity.system.mapper.SysRoleMapper;
import com.msb.hjycommunity.system.service.SysRoleService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.Collections;
import java.util.HashSet;
import java.util.List;
import java.util.Set;

/**
 * @author flylight
 * @version 1.0
 * @Date 2026/4/19 - 04 - 19 - 下午9:13
 * @Description com.msb.hjycommunity.system.service.impl
 */
@Service
public class SysRoleServiceImpl implements SysRoleService {

    @Autowired
    private SysRoleMapper sysRoleMapper;

    @Override
    public Set<String> selectRolePermissionByUserId(Long userId) {
        List<String> roleList = sysRoleMapper.selectRolePermissionByUserId(userId);
        HashSet<String> roleSet = new HashSet<String>();
        for (String role : roleList) {
            if(StringUtils.isNotBlank(role)){
                roleSet.add(role);
            }
        }
        return roleSet;
    }
}
