package com.msb.hjycommunity.system.mapper;


import com.alibaba.fastjson.JSON;
import com.msb.hjycommunity.system.domain.SysMenu;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.context.SpringBootTest;

import java.util.List;

import static org.junit.jupiter.api.Assertions.*;

/**
 * @author flylight
 * @version 1.0
 * @Date 2026/4/20 - 04 - 20 - 下午4:04
 * @Description com.msb.hjycommunity.system.mapper
 */
@SpringBootTest
class SysMenuMapperTest {

    @Autowired
    SysMenuMapper sysMenuMapper;

    @Test
    void selectMenuPermissionByUserId() {
        List<String> strings = sysMenuMapper.selectMenuPermissionByUserId(1L);
        for (String string : strings) {
            System.out.println(string);
        }
        List<String> strings1 = sysMenuMapper.selectMenuPermissionByUserId(2L);
        for (String string : strings1) {
            System.out.println(string);
        }

    }

    @Test
    void selectMenuTreeAll() {
        List<SysMenu> sysMenus = sysMenuMapper.selectMenuTreeAll();
        for (SysMenu sysMenu : sysMenus) {
            System.out.println(sysMenu);
        }
    }

    @Test
    void selectMenuTreeByUserId() {
        List<SysMenu> sysMenus = sysMenuMapper.selectMenuTreeByUserId(2L);
        for (SysMenu sysMenu : sysMenus) {
            System.out.println(sysMenu);
        }
    }
}