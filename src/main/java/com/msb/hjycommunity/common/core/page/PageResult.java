package com.msb.hjycommunity.common.core.page;

import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.io.Serializable;
import java.util.List;

/**
 * @author flylight
 * @version 1.0
 * @Date 2026/4/11 - 04 - 11 - 下午9:30
 * @Description com.msb.hjycommunity.common.core.page
 */
@AllArgsConstructor
@NoArgsConstructor
@Data
public class PageResult implements Serializable {

    private static final long serialVersionUID = 3569196449974963450L;
    /** 总记录数 */
    private Long total;

    /** 列表数据 */
    private List<?> rows;

    /** 消息状态码 */
    private int code;

    /** 消息内容 */
    private String msg;

    /**
     * 分页
     * @param total 列表数据
     * @param rows  总记录数
     * @return: null
     */
    public PageResult(Long total, List<?> rows) {
        this.total = total;
        this.rows = rows;
    }
}
