package com.msb.hjycommunity.system.service.impl;

import com.msb.hjycommunity.system.domain.SysDept;
import com.msb.hjycommunity.system.mapper.SysDeptMapper;
import com.msb.hjycommunity.system.service.SysDeptService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.Collections;
import java.util.List;

/**
 * @author flylight
 * @version 1.0
 * @Date 2026/4/12 - 04 - 12 - 下午9:05
 * @Description com.msb.hjycommunity.system.service.impl
 */
@Service
public class SysDeptServiceImpl implements SysDeptService {
    @Autowired
    private SysDeptMapper sysDeptMapper;

    @Override
    public List<SysDept> findAll(SysDept sysDept) {
        return sysDeptMapper.selectDeptList(sysDept);
    }
}
