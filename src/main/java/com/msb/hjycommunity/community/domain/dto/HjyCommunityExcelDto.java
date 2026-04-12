package com.msb.hjycommunity.community.domain.dto;

import cn.afterturn.easypoi.excel.annotation.Excel;
import cn.afterturn.easypoi.excel.annotation.ExcelTarget;
import com.baomidou.mybatisplus.annotation.FieldFill;
import com.baomidou.mybatisplus.annotation.TableField;
import com.fasterxml.jackson.annotation.JsonFormat;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.io.Serializable;
import java.util.Date;

/**
 * @author flylight
 * @version 1.0
 * @Date 2026/4/14 - 04 - 14 - 下午3:02
 * @Description com.msb.hjycommunity.community.domain.dto
 */
@AllArgsConstructor
@NoArgsConstructor
@Data
@ExcelTarget("community")
public class HjyCommunityExcelDto implements Serializable {
    private static final long serialVersionUID = 5157428281917580877L;

    /**
     * 小区id
     */
    @Excel(name = "序号")
    private Long communityId;
    /**
     * 小区名称
     */
    @Excel(name = "小区名称")
    private String communityName;
    /**
     * 小区编码
     */
    @Excel(name = "小区编码")
    private String communityCode;

    /**
     * 省名
     */
    @Excel(name = "省")
    private String communityProvinceName;

    /**
     * 市名
     */
    @Excel(name = "市")
    private String communityCityName;

    /**
     * 区县名
     */
    @Excel(name = "区/县")
    private String communityTownName;

    /** 创建时间 */
    @Excel(name="创建时间",exportFormat = "yyyy年MM月dd日")
    private Date createTime;

    /** 备注 */
    @Excel(name = "备注")
    private String remark;
}
