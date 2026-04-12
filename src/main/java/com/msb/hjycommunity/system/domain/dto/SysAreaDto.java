package com.msb.hjycommunity.system.domain.dto;

import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.io.Serializable;
import java.util.List;

/**
 * @author flylight
 * @version 1.0
 * @Date 2026/4/12 - 04 - 12 - 下午4:22
 * @Description com.msb.hjycommunity.system.domain.dto
 */
@AllArgsConstructor
@NoArgsConstructor
@Data
public class SysAreaDto  implements Serializable {
    private static final long serialVersionUID = -6455780937345574724L;

    private Integer code;

    private String name;

    private List<SysAreaDto> children;
}
