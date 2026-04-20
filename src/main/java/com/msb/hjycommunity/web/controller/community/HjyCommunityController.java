package com.msb.hjycommunity.web.controller.community;

import com.msb.hjycommunity.common.core.controller.BaseController;
import com.msb.hjycommunity.common.core.domain.BaseResponse;
import com.msb.hjycommunity.common.core.page.PageResult;
import com.msb.hjycommunity.community.domain.dto.HjyCommunityDto;
import com.msb.hjycommunity.community.domain.entity.HjyCommunity;
import com.msb.hjycommunity.community.domain.vo.HjyCommunityVo;
import com.msb.hjycommunity.community.service.HjyCommunityService;
import lombok.extern.slf4j.Slf4j;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.security.access.prepost.PreAuthorize;
import org.springframework.web.bind.annotation.*;

import java.util.List;

/**
 * @author flylight
 * @version 1.0
 * @Date 2026/4/11 - 04 - 11 - 下午11:27
 * @Description com.msb.hjycommunity.web.controller
 */
@RestController
@RequestMapping("/community")
@Slf4j
public class HjyCommunityController extends BaseController {
    @Autowired
    private HjyCommunityService hjyCommunityService;

    /**
     * 多条件分页查询
     * @param hjyCommunity
     * @return
     */
    @GetMapping("/list")
    @PreAuthorize("@pe.hasPerms('system:community:list')")
    public PageResult list(HjyCommunity hjyCommunity) {
        // 使用BaseController的startPage方法
        startPage();
        // 使用hjyCommunityService的selectHjyCommunityList得到list
        List<HjyCommunityDto> list = hjyCommunityService.selectHjyCommunityList(hjyCommunity);

        //响应数据
        return getData(list);

    }

    /**
     * 增加小区
     * @param hjyCommunity
     * @return
     */
    @PostMapping()
    public BaseResponse insert(@RequestBody HjyCommunity hjyCommunity) {
        return toAjex(hjyCommunityService.insertHjyCommunity(hjyCommunity));
    }

    /**
     * 根据小区id，回显数据
     * @param communityId
     * @return
     */
    @GetMapping("/{communityId}")
    public BaseResponse get(@PathVariable Long communityId) {
        return BaseResponse.success(hjyCommunityService.findHjyCommunityById(communityId));
    }

    /**
     * 修改小区信息
     * @param hjyCommunity
     * @return
     */
    @PutMapping()
    public BaseResponse update(@RequestBody HjyCommunity hjyCommunity) {
        return toAjex(hjyCommunityService.updateHjyCommunity(hjyCommunity));
    }

    /**
     * 删除小区信息
     * @param communityIds
     * @return
     */
    @DeleteMapping("{communityIds}")
    public BaseResponse delete(@PathVariable Long[] communityIds) {
        return toAjex(hjyCommunityService.deleteHjyCommunityByIds(communityIds));
    }

    /**
     * 获取小区下拉列表
     * @param hjyCommunity
     * @return
     */
    @GetMapping("/queryPullDown")
    public  BaseResponse queryPullDown(HjyCommunity hjyCommunity) {
        //打印入参日志
        log.info("log() called with parameters => [hjyCommunity = {}]", hjyCommunity);

        List<HjyCommunityVo> voList = null;
        try {
            voList = hjyCommunityService.queryPullDown(hjyCommunity);
        }catch (Exception e){
            log.warn("获取小区下拉列表失败!!! {}",e);
        }


        //打印返回结果
        log.info("log() returned : {}", voList);
        return BaseResponse.success(voList);
    }
}
