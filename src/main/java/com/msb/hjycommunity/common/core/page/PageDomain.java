package com.msb.hjycommunity.common.core.page;

import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

/**
 * @author flylight
 * @version 1.0
 * @Date 2026/4/11 - 04 - 11 - 下午9:30
 * @Description com.msb.hjycommunity.common.core.page
 */
@AllArgsConstructor
@NoArgsConstructor
@Data
public class PageDomain {
    /** 当前记录起始索引 */
    private Integer pageSize;
    /** 每页显示记录数 */
    private Integer pageNum;
}
