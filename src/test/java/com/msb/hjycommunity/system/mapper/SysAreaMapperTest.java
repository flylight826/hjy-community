package com.msb.hjycommunity.system.mapper;

import com.msb.hjycommunity.system.domain.SysArea;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.context.SpringBootTest;

import java.util.List;

import static org.junit.jupiter.api.Assertions.*;

/**
 * @author flylight
 * @version 1.0
 * @Date 2026/4/12 - 04 - 12 - 下午5:09
 * @Description com.msb.hjycommunity.system.mapper
 */
@SpringBootTest
class SysAreaMapperTest {
    @Autowired
    SysAreaMapper sysAreaMapper;

    @Test
    void findAll() {
        List<SysArea> sysAreas = sysAreaMapper.findAll();
        for (SysArea sysArea : sysAreas) {
            System.out.println(sysArea);
        }
    }
}