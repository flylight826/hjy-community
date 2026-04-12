package com.msb.hjycommunity.system.domain;

import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.io.Serializable;

/**
 * 区域表(SysArea)实体类
 *
 * @author makejava
 * @since 2026-04-12 16:20:53
 */
@AllArgsConstructor
@NoArgsConstructor
@Data
public class SysArea implements Serializable {
    private static final long serialVersionUID = 578901934780836856L;
/**
     * 城市编码
     */
    private Integer code;
/**
     * 城市名称
     */
    private String name;
/**
     * 城市父ID
     */
    private Integer parentCode;

}

