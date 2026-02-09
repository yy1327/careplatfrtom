package com.careplatform.platform.activity.controller;

import com.careplatform.common.core.controller.BaseController;
import com.careplatform.common.core.domain.AjaxResult;
import com.careplatform.common.annotation.Log;
import com.careplatform.common.enums.BusinessType;
import com.careplatform.platform.activity.service.impl.SysActivityCreditServiceImpl;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.security.access.prepost.PreAuthorize;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/activity/credit")
public class SysActivityCreditController extends BaseController {

    @Autowired
    private SysActivityCreditServiceImpl creditService;

    /**
     * 活动学分结算
     */
    @PreAuthorize("@ss.hasPermi('activity:credit:award')")
    @Log(title = "活动学分结算", businessType = BusinessType.UPDATE)
    @PostMapping("/award/{activityId}")
    public AjaxResult awardCredit(@PathVariable Long activityId) {

        creditService.awardCredit(activityId);

        return AjaxResult.success("学分结算完成");
    }
}
