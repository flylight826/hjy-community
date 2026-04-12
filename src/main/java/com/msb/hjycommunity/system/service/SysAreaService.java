package com.msb.hjycommunity.system.service;

import com.msb.hjycommunity.system.domain.dto.SysAreaDto;

import java.util.List;

/**
 * @author flylight
 * @version 1.0
 * @Date 2026/4/12 - 04 - 12 - 下午4:58
 * @Description com.msb.hjycommunity.system.service
 */
public interface SysAreaService {
    /**
     * 获取区域数据的完整树
     * @return
     */
    List<SysAreaDto> findAreaAsTree();
}
