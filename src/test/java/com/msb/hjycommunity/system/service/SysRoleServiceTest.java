package com.msb.hjycommunity.system.service;

import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.context.SpringBootTest;

import java.util.Set;

import static org.junit.jupiter.api.Assertions.*;

/**
 * @author flylight
 * @version 1.0
 * @Date 2026/4/19 - 04 - 19 - 下午9:18
 * @Description com.msb.hjycommunity.system.service
 */
@SpringBootTest
class SysRoleServiceTest {

    @Autowired
    SysRoleService sysRoleService;
    @Test
    void selectRolePermissionByUserId() {
        Set<String> strings = sysRoleService.selectRolePermissionByUserId(1L);
        for (String string : strings) {
            System.out.println(string);
        }
    }
}