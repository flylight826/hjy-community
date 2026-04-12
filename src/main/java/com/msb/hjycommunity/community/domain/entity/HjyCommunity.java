package com.msb.hjycommunity.community.domain.entity;

import com.baomidou.mybatisplus.annotation.TableField;
import com.baomidou.mybatisplus.annotation.TableId;
import com.fasterxml.jackson.annotation.JsonFormat;
import com.msb.hjycommunity.common.core.domain.BaseEntity;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.util.Date;
import java.io.Serializable;

/**
 * 小区 (HjyCommunity)实体类
 *
 * @author makejava
 * @since 2026-04-11 18:10:12
 */
@AllArgsConstructor
@NoArgsConstructor
@Data
public class HjyCommunity extends BaseEntity {

    private static final long serialVersionUID = 6127248009460408967L;
    /**
     * 小区id
     */
    @TableId
    @JsonFormat(shape = JsonFormat.Shape.STRING)
    private Long communityId;
    /**
     * 小区名称
     */
    private String communityName;
    /**
     * 小区编码
     */
    private String communityCode;
    /**
     * 省区划码
     */
    private String communityProvinceCode;
    /**
     * 市区划码
     */
    private String communityCityCode;
    /**
     * 区县区划码
     */
    private String communityTownCode;
    /**
     * 详细地址
     */
    private String communityDetailedAddress;
    /**
     * 经度
     */
    private String communityLongitude;
    /**
     * 纬度
     */
    private String communityLatitude;
    /**
     * 物业id
     */
    @JsonFormat(shape = JsonFormat.Shape.STRING)
    private Long deptId;
    /**
     * 排序
     */
    @JsonFormat(shape = JsonFormat.Shape.STRING)
    private Integer communitySort;

}
