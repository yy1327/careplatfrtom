package com.careplatform.platform.activitycenter.controller;

import com.careplatform.common.annotation.Log;
import com.careplatform.common.core.controller.BaseController;
import com.careplatform.common.core.domain.AjaxResult;
import com.careplatform.common.core.page.TableDataInfo;
import com.careplatform.common.enums.BusinessType;
import com.careplatform.platform.activity.domain.SysActivityEnroll;
import com.careplatform.platform.activity.domain.dto.ActivityPublishDTO;
import com.careplatform.platform.activity.domain.vo.SysActivityVO;
import com.careplatform.platform.activity.service.ISysActivityCommentService;
import com.careplatform.platform.activity.service.ISysActivityEnrollService;
import com.careplatform.platform.activity.service.ISysActivityService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.security.access.prepost.PreAuthorize;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/activitycenter/activitylist")
public class ActivityListController extends BaseController {
    @Autowired
    private ISysActivityService sysActivityService;
    @Autowired
    private ISysActivityEnrollService sysActivityEnrollService;
    @Autowired
    private ISysActivityCommentService sysActivityCommentService;

    /**
     * 查询活动信息列表
     */
    @PreAuthorize("@ss.hasPermi('activitycenter:activitylist:list')")
    @GetMapping("/list")
    public TableDataInfo list(SysActivityVO sysActivity)
    {
        startPage();

        List<SysActivityVO> list = sysActivityService.selectSysActivityList(sysActivity);

        return getDataTable(list);
    }

    /**
     * 查询某活动详细信息
     * @param activityId 活动信息ID
     * @return 详细信息
     */
    @PreAuthorize("@ss.hasPermi('activitycenter:activitylist:query')")
    @GetMapping(value = "/{activityId}")
    public AjaxResult getInfo(@PathVariable Long activityId)
        {
        return AjaxResult.success(sysActivityService.selectActivityDetailInfo(activityId));
    }

    /**
     * 新增报名信息
     */
    @PreAuthorize("@ss.hasPermi('activitycenter:activitylist:enroll')")
    @Log(title = "报名信息", businessType = BusinessType.INSERT)
    @PostMapping("enroll")
    public AjaxResult add(@RequestBody SysActivityEnroll sysActivityEnroll)
    {
        return toAjax(sysActivityEnrollService.insertSysActivityEnroll(sysActivityEnroll));
    }

    /**
     * 活动发布
     */
    @PreAuthorize("@ss.hasPermi('activity:activitylist:publish')")
    @Log(title = "活动发布", businessType = BusinessType.INSERT)
    @PostMapping("publish")
    public AjaxResult publish(@RequestBody ActivityPublishDTO dto) {

        if (dto.getEnrollStart().after(dto.getEnrollEnd())) {
            return AjaxResult.error("报名开始时间不能晚于结束时间");
        }

        sysActivityService.publishActivity(dto);
        return AjaxResult.success("发布成功，等待审核");
    }
}

