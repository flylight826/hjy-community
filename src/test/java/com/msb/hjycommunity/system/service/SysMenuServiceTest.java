package com.msb.hjycommunity.system.service;

import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.context.SpringBootTest;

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
}