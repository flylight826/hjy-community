package com.msb.hjycommunity.system.mapper;

import com.msb.hjycommunity.system.domain.SysUser;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.context.SpringBootTest;

import static org.junit.jupiter.api.Assertions.*;

/**
 * @author flylight
 * @version 1.0
 * @Date 2026/4/19 - 04 - 19 - 下午4:48
 * @Description com.msb.hjycommunity.system.mapper
 */
@SpringBootTest
class SysUserMapperTest {
    @Autowired
    SysUserMapper sysUserMapper;
    @Test
    void selectUserByUserName() {
        SysUser sysUser = sysUserMapper.selectUserByUserName("admin");
        System.out.println(sysUser);
    }
}