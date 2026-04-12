package com.msb.hjycommunity.community.service;

import com.msb.hjycommunity.community.domain.dto.HjyCommunityDto;
import com.msb.hjycommunity.community.domain.entity.HjyCommunity;
import com.msb.hjycommunity.community.domain.vo.HjyCommunityVo;

import java.util.List;

/**
 * @author flylight
 * @version 1.0
 * @Date 2026/4/11 - 04 - 11 - 下午9:19
 * @Description com.msb.hjycommunity.community.service
 */
public interface HjyCommunityService {
    /**
     * 查询小区信息列表
     * @param hjyCommunity
     * @return: java.util.List<com.msb.hjycommunity.community.domain.dto.HjyCommunityDto>
     */
    List<HjyCommunityDto> selectHjyCommunityList(HjyCommunity hjyCommunity);

    /**
     * 增加小区
     * @param hjyCommunity
     * @return
     */
    int insertHjyCommunity(HjyCommunity hjyCommunity);

    /**
     * 根据小区id，回显数据
     * @param communityId
     * @return
     */
    HjyCommunity findHjyCommunityById(Long communityId);

    /**
     * 修改小区信息
     * @param hjyCommunity
     * @return
     */
    int updateHjyCommunity(HjyCommunity hjyCommunity);

    /**
     * 删除小区信息
     * @param communityIds
     * @return
     */
    int deleteHjyCommunityByIds(Long[] communityIds);

    /**
     * 获取小区下拉列表
     * @param hjyCommunity
     * @return
     */
    List<HjyCommunityVo> queryPullDown(HjyCommunity hjyCommunity);
}
