package com.msb.hjycommunity.web.controller.system;

import com.msb.hjycommunity.common.core.domain.BaseResponse;
import com.msb.hjycommunity.system.domain.SysDept;
import com.msb.hjycommunity.system.service.SysDeptService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.security.access.prepost.PreAuthorize;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

/**
 * @author flylight
 * @version 1.0
 * @Date 2026/4/12 - 04 - 12 - 下午9:06
 * @Description com.msb.hjycommunity.web.controller.system
 */
@RestController
@RequestMapping("/system/dept")
public class SysDeptController {
    @Autowired
    private SysDeptService sysDeptService;

    @GetMapping("/list")
    @PreAuthorize("@pe.hasPerms('system:dept:list')")
    public BaseResponse findAll(SysDept sysDept) {
        return BaseResponse.success(sysDeptService.findAll(sysDept));
    }

}
