package com.msb.hjycommunity.system.service;

import com.msb.hjycommunity.system.domain.dto.SysAreaDto;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.context.SpringBootTest;

import java.util.List;

import static org.junit.jupiter.api.Assertions.*;

/**
 * @author flylight
 * @version 1.0
 * @Date 2026/4/12 - 04 - 12 - 下午5:10
 * @Description com.msb.hjycommunity.system.service
 */
@SpringBootTest
class SysAreaServiceTest {

    @Autowired
    SysAreaService sysAreaService;
    @Test
    void findAreaAsTree() {
        List<SysAreaDto> sysAreas = sysAreaService.findAreaAsTree();
        for (SysAreaDto sysArea : sysAreas) {
            System.out.println(sysArea);
        }
    }
}