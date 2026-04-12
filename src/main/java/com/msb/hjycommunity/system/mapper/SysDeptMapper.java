package com.msb.hjycommunity.system.mapper;

import com.baomidou.mybatisplus.core.mapper.BaseMapper;
import com.msb.hjycommunity.system.domain.SysDept;

import java.util.List;

/**
 * @author flylight
 * @version 1.0
 * @Date 2026/4/12 - 04 - 12 - 下午9:00
 * @Description com.msb.hjycommunity.system.mapper
 */
public interface SysDeptMapper extends BaseMapper<SysDept> {
    /**
     * 查询部门管理数据
     * @param sysDept
     * @return
     */
    List<SysDept> selectDeptList(SysDept sysDept);
}
