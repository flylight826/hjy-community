package com.msb.hjycommunity.community.domain.vo;

import com.baomidou.mybatisplus.annotation.TableId;
import com.fasterxml.jackson.annotation.JsonFormat;
import com.msb.hjycommunity.common.core.domain.BaseEntity;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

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
public class HjyCommunityVo implements Serializable {


    private static final long serialVersionUID = 792563151838878557L;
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

}
