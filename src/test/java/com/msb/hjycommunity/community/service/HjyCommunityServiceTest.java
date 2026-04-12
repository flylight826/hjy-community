package com.msb.hjycommunity.community.service;

import com.msb.hjycommunity.community.domain.dto.HjyCommunityDto;
import com.msb.hjycommunity.community.domain.entity.HjyCommunity;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.context.SpringBootTest;
import org.springframework.test.context.ActiveProfiles;

import java.util.List;

import static org.junit.jupiter.api.Assertions.*;

/**
 * @author flylight
 * @version 1.0
 * @Date 2026/4/11 - 04 - 11 - 下午11:07
 * @Description com.msb.hjycommunity.community.service
 */
@SpringBootTest
class HjyCommunityServiceTest {
    @Autowired
    private HjyCommunityService hjyCommunityService;
    @Test
    void selectHjyCommunityList() {
        HjyCommunity hjyCommunity = new HjyCommunity();
        List<HjyCommunityDto> hjyCommunityDtos = hjyCommunityService.selectHjyCommunityList(hjyCommunity);
        for (HjyCommunityDto hjyCommunityDto:hjyCommunityDtos){
            System.out.println(hjyCommunityDto);
        }
    }
}