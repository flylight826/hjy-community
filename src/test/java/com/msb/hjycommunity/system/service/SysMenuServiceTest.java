package com.msb.hjycommunity.system.service;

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
 * @Date 2026/4/19 - 04 - 19 - 下午9:19
 * @Description com.msb.hjycommunity.system.service
 */
@SpringBootTest
class SysMenuServiceTest {

    @Autowired
    SysMenuService sysMenuService;
    @Test
    void selectMenuPermsByUserId() {
        for (String s : sysMenuService.selectMenuPermsByUserId(2L)) {
            System.out.println(s);
        }

    }
    @Test
    void selectMenuTreeByUserId(){
        List<SysMenu> sysMenus = sysMenuService.selectMenuTreeByUserId(1L);
        String jsonString = JSON.toJSONString(sysMenus);
        System.out.println(jsonString);
    }
}