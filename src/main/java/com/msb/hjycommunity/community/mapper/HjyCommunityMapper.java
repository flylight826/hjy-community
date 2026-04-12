package com.msb.hjycommunity.community.mapper;

import com.baomidou.mybatisplus.core.mapper.BaseMapper;
import com.msb.hjycommunity.community.domain.dto.HjyCommunityDto;
import com.msb.hjycommunity.community.domain.entity.HjyCommunity;
import org.apache.ibatis.annotations.Select;

import java.util.List;

/**
 * @author flylight
 * @version 1.0
 * @Date 2026/4/11 - 04 - 11 - 下午9:17
 * @Description com.msb.hjycommunity.community.mapper
 */
public interface HjyCommunityMapper extends BaseMapper<HjyCommunity> {

    List<HjyCommunityDto> queryList(HjyCommunity hjyCommunity);
}
