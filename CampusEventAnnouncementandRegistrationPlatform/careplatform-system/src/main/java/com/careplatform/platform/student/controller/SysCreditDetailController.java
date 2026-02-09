package com.careplatform.platform.student.controller;

import java.util.List;
import javax.servlet.http.HttpServletResponse;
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
import com.careplatform.platform.student.domain.SysCreditDetail;
import com.careplatform.platform.student.service.ISysCreditDetailService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.security.access.prepost.PreAuthorize;
import org.springframework.web.bind.annotation.*;

import javax.servlet.http.HttpServletResponse;
import java.util.List;

/**
 * 学分变化明细Controller
 * 
 * @author torpedo
 * @date 2025-12-27
 */
@RestController
@RequestMapping("/student/creditdetail")
public class SysCreditDetailController extends BaseController
{
    @Autowired
    private ISysCreditDetailService sysCreditDetailService;

    /**
     * 查询学分变化明细列表
     */
    @PreAuthorize("@ss.hasPermi('student:creditdetail:list')")
    @GetMapping("/list")
    public TableDataInfo list(SysCreditDetail sysCreditDetail)
    {
        startPage();
        List<SysCreditDetail> list = sysCreditDetailService.selectSysCreditDetailList(sysCreditDetail);
        return getDataTable(list);
    }

    /**
     * 导出学分变化明细列表
     */
    @PreAuthorize("@ss.hasPermi('student:creditdetail:export')")
    @Log(title = "学分变化明细", businessType = BusinessType.EXPORT)
    @PostMapping("/export")
    public void export(HttpServletResponse response, SysCreditDetail sysCreditDetail)
    {
        List<SysCreditDetail> list = sysCreditDetailService.selectSysCreditDetailList(sysCreditDetail);
        ExcelUtil<SysCreditDetail> util = new ExcelUtil<SysCreditDetail>(SysCreditDetail.class);
        util.exportExcel(response, list, "学分变化明细数据");
    }

    /**
     * 获取学分变化明细详细信息
     */
    @PreAuthorize("@ss.hasPermi('student:creditdetail:query')")
    @GetMapping(value = "/{detailId}")
    public AjaxResult getInfo(@PathVariable("detailId") Long detailId)
    {
        return success(sysCreditDetailService.selectSysCreditDetailByDetailId(detailId));
    }

    /**
     * 新增学分变化明细
     */
    @PreAuthorize("@ss.hasPermi('student:creditdetail:add')")
    @Log(title = "学分变化明细", businessType = BusinessType.INSERT)
    @PostMapping
    public AjaxResult add(@RequestBody SysCreditDetail sysCreditDetail)
    {
        return toAjax(sysCreditDetailService.insertSysCreditDetail(sysCreditDetail));
    }

    /**
     * 修改学分变化明细
     */
    @PreAuthorize("@ss.hasPermi('student:creditdetail:edit')")
    @Log(title = "学分变化明细", businessType = BusinessType.UPDATE)
    @PutMapping
    public AjaxResult edit(@RequestBody SysCreditDetail sysCreditDetail)
    {
        return toAjax(sysCreditDetailService.updateSysCreditDetail(sysCreditDetail));
    }

    /**
     * 删除学分变化明细
     */
    @PreAuthorize("@ss.hasPermi('student:creditdetail:remove')")
    @Log(title = "学分变化明细", businessType = BusinessType.DELETE)
	@DeleteMapping("/{detailIds}")
    public AjaxResult remove(@PathVariable Long[] detailIds)
    {
        return toAjax(sysCreditDetailService.deleteSysCreditDetailByDetailIds(detailIds));
    }
}
