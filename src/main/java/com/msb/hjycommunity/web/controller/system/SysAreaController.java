package com.msb.hjycommunity.web.controller.system;

import com.msb.hjycommunity.common.core.controller.BaseController;
import com.msb.hjycommunity.common.core.domain.BaseResponse;
import com.msb.hjycommunity.system.service.SysAreaService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.security.access.prepost.PreAuthorize;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

/**
 * @author flylight
 * @version 1.0
 * @Date 2026/4/12 - 04 - 12 - 下午5:25
 * @Description com.msb.hjycommunity.web.controller.system
 */
@RestController
@RequestMapping("/system/area")
public class SysAreaController extends BaseController {

    @Autowired
    private SysAreaService sysAreaService;

    @GetMapping("/tree")
    public BaseResponse getAreaTree() {
        return BaseResponse.success(sysAreaService.findAreaAsTree());
    }
}
