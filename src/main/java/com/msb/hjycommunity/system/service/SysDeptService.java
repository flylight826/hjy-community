package com.msb.hjycommunity.system.service;

import com.msb.hjycommunity.system.domain.SysDept;

import java.util.List;

/**
 * @author flylight
 * @version 1.0
 * @Date 2026/4/12 - 04 - 12 - 下午9:04
 * @Description com.msb.hjycommunity.system.service
 */
public interface SysDeptService {
    /**
     * 查询部门管理数据
     * @param sysDept 部门信息
     * @return 部门信息集合
     */
    List<SysDept> findAll(SysDept sysDept);
}
