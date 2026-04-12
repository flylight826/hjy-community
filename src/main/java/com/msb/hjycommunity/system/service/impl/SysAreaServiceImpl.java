package com.msb.hjycommunity.system.service.impl;

import com.msb.hjycommunity.system.domain.SysArea;
import com.msb.hjycommunity.system.domain.dto.SysAreaDto;
import com.msb.hjycommunity.system.mapper.SysAreaMapper;
import com.msb.hjycommunity.system.service.SysAreaService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.Collections;
import java.util.List;
import java.util.stream.Collectors;

/**
 * @author flylight
 * @version 1.0
 * @Date 2026/4/12 - 04 - 12 - 下午4:59
 * @Description com.msb.hjycommunity.system.service.impl
 */
@Service
public class SysAreaServiceImpl implements SysAreaService {
    @Autowired
    private SysAreaMapper sysAreaMapper;

    @Override
    public List<SysAreaDto> findAreaAsTree() {
        //获取区域表数据
        List<SysArea> list = sysAreaMapper.findAll();
        return list.stream()
                .filter(area -> area.getParentCode().equals(0))
                .map(area -> {
                    SysAreaDto sysAreaDto = new SysAreaDto();
                    sysAreaDto.setCode(area.getCode());
                    sysAreaDto.setName(area.getName());
                    sysAreaDto.setChildren(getChildren(area, list));
                    return sysAreaDto;
                }).collect(Collectors.toList());
    }

    private List<SysAreaDto> getChildren(SysArea area, List<SysArea> list) {
        List<SysArea> collect = list.stream()
                .filter(child -> child.getParentCode().equals(area.getCode()))
                .collect(Collectors.toList());
        if (collect != null && collect.size() != 0) {
            return collect.stream().map(child -> {
                SysAreaDto childDto = new SysAreaDto();
                childDto.setCode(child.getCode());
                childDto.setName(child.getName());
                childDto.setChildren(getChildren(child, list));
                return childDto;
            }).collect(Collectors.toList());
        }
        return null;
    }


}
