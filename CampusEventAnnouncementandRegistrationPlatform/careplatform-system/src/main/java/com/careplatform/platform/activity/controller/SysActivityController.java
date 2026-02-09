package com.careplatform.platform.activity.controller;

import java.util.List;
import javax.servlet.http.HttpServletResponse;

import com.careplatform.platform.activity.domain.SysActivity;
import com.careplatform.platform.activity.domain.dto.AuditActivityDTO;
import com.careplatform.platform.activity.domain.vo.SysActivityVO;
import org.springframework.security.access.prepost.PreAuthorize;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;
import com.careplatform.common.annotation.Log;
import com.careplatform.common.core.controller.BaseController;
import com.careplatform.common.core.domain.AjaxResult;
import com.careplatform.common.core.page.TableDataInfo;
import com.careplatform.common.enums.BusinessType;
import com.careplatform.common.utils.poi.ExcelUtil;
import com.careplatform.platform.activity.service.ISysActivityService;

/**
 * 活动信息Controller
 * 
 * @author torpedo
 * @date 2025-12-27
 */
@RestController
@RequestMapping("/activity/activityinfo")
public class SysActivityController extends BaseController
{
    @Autowired
    private ISysActivityService sysActivityService;

    /**
     * 查询活动信息列表
     */
    @PreAuthorize("@ss.hasPermi('activity:activityinfo:list')")
    @GetMapping("/list")
    public TableDataInfo list(SysActivityVO sysActivity)
    {
        startPage();
        List<SysActivityVO> list = sysActivityService.selectSysActivityList(sysActivity);
        return getDataTable(list);
    }

    /**
     * 导出活动信息列表
     */
    @PreAuthorize("@ss.hasPermi('activity:activityinfo:export')")
    @Log(title = "活动信息", businessType = BusinessType.EXPORT)
    @PostMapping("/export")
    public void export(HttpServletResponse response, SysActivityVO sysActivity)
    {
        List<SysActivityVO> list = sysActivityService.selectSysActivityList(sysActivity);
        ExcelUtil<SysActivityVO> util = new ExcelUtil<SysActivityVO>(SysActivityVO.class);
        util.exportExcel(response, list, "活动信息数据");
    }

    /**
     * 获取活动信息详细信息
     */
    @PreAuthorize("@ss.hasPermi('activity:activityinfo:query')")
    @GetMapping(value = "/{activityId}")
    public AjaxResult getInfo(@PathVariable("activityId") Long activityId)
    {
        return success(sysActivityService.selectSysActivityByActivityId(activityId));
    }

    /**
     * 新增活动信息
     */
    @PreAuthorize("@ss.hasPermi('activity:activityinfo:add')")
    @Log(title = "活动信息", businessType = BusinessType.INSERT)
    @PostMapping
    public AjaxResult add(@RequestBody SysActivity sysActivity)
    {
        return toAjax(sysActivityService.insertSysActivity(sysActivity));
    }

    /**
     * 修改活动信息
     */
    @PreAuthorize("@ss.hasPermi('activity:activityinfo:edit')")
    @Log(title = "活动信息", businessType = BusinessType.UPDATE)
    @PutMapping
    public AjaxResult edit(@RequestBody SysActivity sysActivity)
    {
        return toAjax(sysActivityService.updateSysActivity(sysActivity));
    }

    /**
     * 删除活动信息
     */
    @PreAuthorize("@ss.hasPermi('activity:activityinfo:remove')")
    @Log(title = "活动信息", businessType = BusinessType.DELETE)
	@DeleteMapping("/{activityIds}")
    public AjaxResult remove(@PathVariable Long[] activityIds)
    {
        return toAjax(sysActivityService.deleteSysActivityByActivityIds(activityIds));
    }

    /**
     * 管理员审核活动
     */
    @PreAuthorize("@ss.hasPermi('activity:activityinfo:audit')")
    @Log(title = "活动审核", businessType = BusinessType.UPDATE)
    @PostMapping("/audit")
    public AjaxResult auditActivity(@RequestBody AuditActivityDTO dto) {
        return sysActivityService.auditActivity(dto);
    }
}
