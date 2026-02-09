package com.careplatform.platform.student.controller;

import java.util.List;
import javax.servlet.http.HttpServletResponse;

import com.careplatform.platform.student.domain.SysStudentCredit;
import com.careplatform.platform.student.service.ISysStudentCreditService;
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
import com.careplatform.platform.student.domain.SysStudentCredit;
import com.careplatform.platform.student.service.ISysStudentCreditService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.security.access.prepost.PreAuthorize;
import org.springframework.web.bind.annotation.*;

import javax.servlet.http.HttpServletResponse;
import java.util.List;

/**
 * 学分汇总Controller
 * 
 * @author torpedo
 * @date 2025-12-28
 */
@RestController
@RequestMapping("/student/totalcredit")
public class SysStudentCreditController extends BaseController
{
    @Autowired
    private ISysStudentCreditService sysStudentCreditService;

    /**
     * 查询学分汇总列表
     */
    @PreAuthorize("@ss.hasPermi('student:totalcredit:list')")
    @GetMapping("/list")
    public TableDataInfo list(SysStudentCredit sysStudentCredit)
    {
        startPage();
        List<SysStudentCredit> list = sysStudentCreditService.selectSysStudentCreditList(sysStudentCredit);
        return getDataTable(list);
    }

    /**
     * 导出学分汇总列表
     */
    @PreAuthorize("@ss.hasPermi('student:totalcredit:export')")
    @Log(title = "学分汇总", businessType = BusinessType.EXPORT)
    @PostMapping("/export")
    public void export(HttpServletResponse response, SysStudentCredit sysStudentCredit)
    {
        List<SysStudentCredit> list = sysStudentCreditService.selectSysStudentCreditList(sysStudentCredit);
        ExcelUtil<SysStudentCredit> util = new ExcelUtil<SysStudentCredit>(SysStudentCredit.class);
        util.exportExcel(response, list, "学分汇总数据");
    }

    /**
     * 获取学分汇总详细信息
     */
    @PreAuthorize("@ss.hasPermi('student:totalcredit:query')")
    @GetMapping(value = "/{creditId}")
    public AjaxResult getInfo(@PathVariable("creditId") Long creditId)
    {
        return success(sysStudentCreditService.selectSysStudentCreditByCreditId(creditId));
    }

    /**
     * 新增学分汇总
     */
    @PreAuthorize("@ss.hasPermi('student:totalcredit:add')")
    @Log(title = "学分汇总", businessType = BusinessType.INSERT)
    @PostMapping
    public AjaxResult add(@RequestBody SysStudentCredit sysStudentCredit)
    {
        return toAjax(sysStudentCreditService.insertSysStudentCredit(sysStudentCredit));
    }

    /**
     * 修改学分汇总
     */
    @PreAuthorize("@ss.hasPermi('student:totalcredit:edit')")
    @Log(title = "学分汇总", businessType = BusinessType.UPDATE)
    @PutMapping
    public AjaxResult edit(@RequestBody SysStudentCredit sysStudentCredit)
    {
        return toAjax(sysStudentCreditService.updateSysStudentCredit(sysStudentCredit));
    }

    /**
     * 删除学分汇总
     */
    @PreAuthorize("@ss.hasPermi('student:totalcredit:remove')")
    @Log(title = "学分汇总", businessType = BusinessType.DELETE)
	@DeleteMapping("/{creditIds}")
    public AjaxResult remove(@PathVariable Long[] creditIds)
    {
        return toAjax(sysStudentCreditService.deleteSysStudentCreditByCreditIds(creditIds));
    }
}
