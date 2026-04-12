package com.msb.hjycommunity.web.test;

import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

import javax.validation.constraints.NotBlank;

/**
 * @author flylight
 * @version 1.0
 * @Date 2026/4/11 - 04 - 11 - 下午6:42
 * @Description com.msb.hjycommunity.web.test
 */
@AllArgsConstructor
@NoArgsConstructor
@Data
public class User {
    @NotBlank(message = "userId不能为空且至少有一个非空字符")
    private String userId;

    private String username;

}
