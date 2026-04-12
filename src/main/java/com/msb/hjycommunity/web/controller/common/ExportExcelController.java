package com.msb.hjycommunity.web.controller.common;

import cn.afterturn.easypoi.excel.entity.ExportParams;
import com.msb.hjycommunity.common.core.controller.BaseController;
import com.msb.hjycommunity.common.core.domain.BaseResponse;
import com.msb.hjycommunity.common.utils.ExcelUtils;
import com.msb.hjycommunity.community.domain.dto.HjyCommunityExcelDto;
import com.msb.hjycommunity.community.domain.dto.HjyCommunityDto;
import com.msb.hjycommunity.community.domain.entity.HjyCommunity;
import com.msb.hjycommunity.community.service.HjyCommunityService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;

import javax.servlet.http.HttpServletResponse;
import java.util.List;
import java.util.stream.Collectors;

/**
 * @author flylight
 * @version 1.0
 * @Date 2026/4/14 - 04 - 14 - 下午3:17
 * @Description com.msb.hjycommunity.web.controller.common
 */
@Controller
@RequestMapping("/exportExcel")
public class ExportExcelController extends BaseController {
    @Autowired
    private HjyCommunityService hjyCommunityService;

    /**
     * 导出小区数据
     * @param hjyCommunity
     * @param response
     * @return
     */
    @GetMapping("/exportCommunityExcel")
    public BaseResponse exportCommunityExcel(HjyCommunity hjyCommunity, HttpServletResponse response) {
        startPage();
        List<HjyCommunityDto> list = hjyCommunityService.selectHjyCommunityList(hjyCommunity);

        List<HjyCommunityExcelDto> excelDtoList = list.stream().map(hjyCommunityDto -> {
            HjyCommunityExcelDto hjyCommunityExcelDto = new HjyCommunityExcelDto();
            hjyCommunityExcelDto.setCommunityId(hjyCommunityDto.getCommunityId());
            hjyCommunityExcelDto.setCommunityName(hjyCommunityDto.getCommunityName());
            hjyCommunityExcelDto.setCommunityCode(hjyCommunityDto.getCommunityCode());
            hjyCommunityExcelDto.setCommunityProvinceName(hjyCommunityDto.getCommunityProvinceName());
            hjyCommunityExcelDto.setCommunityCityName(hjyCommunityDto.getCommunityCityName());
            hjyCommunityExcelDto.setCommunityTownName(hjyCommunityDto.getCommunityTownName());
            hjyCommunityExcelDto.setCreateTime(hjyCommunityDto.getCreateTime());
            hjyCommunityExcelDto.setRemark(hjyCommunityDto.getRemark());
            return hjyCommunityExcelDto;
        }).collect(Collectors.toList());

        ExcelUtils.exportExcel("小区信息.xls",excelDtoList,HjyCommunityExcelDto.class,response
                ,new ExportParams("小区信息列表","小区信息"));
        return BaseResponse.success("导出成功");
    }
}
