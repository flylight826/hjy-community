package com.msb.hjycommunity.community.domain.dto;

import com.baomidou.mybatisplus.annotation.TableId;
import com.fasterxml.jackson.annotation.JsonFormat;
import com.msb.hjycommunity.common.core.domain.BaseEntity;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

/**
 * @author flylight
 * @version 1.0
 * @Date 2026/4/11 - 04 - 11 - 下午8:51
 * @Description com.msb.hjycommunity.community.domain.dto
 */
@AllArgsConstructor
@NoArgsConstructor
@Data
public class HjyCommunityDto extends BaseEntity {

    private static final long serialVersionUID = -4052511496580174139L;
    /**
     * 小区id
     */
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
     * 省名
     */
    private String communityProvinceName;
    /**
     * 市区划码
     */
    private String communityCityCode;
    /**
     * 市名
     */
    private String communityCityName;
    /**
     * 区县区划码
     */
    private String communityTownCode;
    /**
     * 区县名
     */
    private String communityTownName;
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
    // @JsonFormat(shape = JsonFormat.Shape.STRING)
    private Long deptId;
    /**
     * 排序
     */
    // @JsonFormat(shape = JsonFormat.Shape.STRING)
    private Integer communitySort;
}
