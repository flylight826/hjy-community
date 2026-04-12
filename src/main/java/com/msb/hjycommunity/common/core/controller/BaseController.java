package com.msb.hjycommunity.common.core.controller;

import com.github.pagehelper.PageHelper;
import com.github.pagehelper.PageInfo;
import com.msb.hjycommunity.common.constant.HttpStatus;
import com.msb.hjycommunity.common.core.domain.BaseResponse;
import com.msb.hjycommunity.common.core.page.PageDomain;
import com.msb.hjycommunity.common.core.page.PageResult;
import com.msb.hjycommunity.common.utils.ServletUtils;
import com.msb.hjycommunity.community.domain.dto.HjyCommunityDto;

import java.util.List;

/**
 * @author flylight
 * @version 1.0
 * @Date 2026/4/12 - 04 - 12 - 下午3:30
 * @Description com.msb.hjycommunity.common.core.controller
 */
public class BaseController {

    /**
     * 当前记录起始索引
     */
    private static final String PAGESIZE = "pageSize";

    /**
     * 每页显示记录数
     */
    private static final String PAGENUM = "pageNum";

    /*封装分页数据*/
    public static PageDomain getPageDomain() {
        PageDomain pageDomain = new PageDomain();
        pageDomain.setPageNum(ServletUtils.getParameterToInt(PAGENUM));
        pageDomain.setPageSize(ServletUtils.getParameterToInt(PAGESIZE));
        return pageDomain;
    }

    /**
     * 调用PageHelper的startPage，设置分页参数
     */
    protected  void startPage(){
        PageDomain pageDomain = this.getPageDomain();
        Integer pageSize = pageDomain.getPageSize();
        Integer pageNum = pageDomain.getPageNum();
        if(pageSize != null && pageNum != null){
            PageHelper.startPage(pageNum, pageSize);
        }
    }

    /**
     * 响应分页数据
     * @param list
     * @return:
     */
    protected  PageResult getData(List<?> list){
        //封装数据
        PageResult pageResult = new PageResult();
        pageResult.setCode(HttpStatus.SUCCESS);
        pageResult.setMsg("查询成功");
        pageResult.setTotal(new PageInfo(list).getTotal());
        pageResult.setRows(list);

        return pageResult;
    }

    /**
     * 响应增删改操作
     * @param rows
     * @return
     */
    protected BaseResponse toAjex(int rows){
        return rows != 0 ? BaseResponse.success(rows) : BaseResponse.fail("操作失败");
    }
}
