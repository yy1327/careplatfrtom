package com.careplatform.platform.activity.controller;

import java.util.HashMap;
import java.util.List;
import java.util.Map;
import javax.servlet.http.HttpServletResponse;

import com.careplatform.platform.activity.domain.vo.SelectActivityEnrollStatusVO;
import org.springframework.beans.factory.annotation.Value;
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
import com.careplatform.platform.activity.domain.SysActivityEnroll;
import com.careplatform.platform.activity.domain.vo.SelectActivityEnrollStatusVO;
import com.careplatform.platform.activity.service.ISysActivityEnrollService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.security.access.prepost.PreAuthorize;
import org.springframework.web.bind.annotation.*;

import javax.servlet.http.HttpServletResponse;
import java.util.List;

/**
 * 报名信息Controller
 * 
 * @author torpedo
 * @date 2025-12-28
 */
@RestController
@RequestMapping("/activity/enrollinfo")
public class SysActivityEnrollController extends BaseController {
    @Autowired
    private ISysActivityEnrollService sysActivityEnrollService;

    // 从配置文件读取RuoYi的上传根路径（D:/ruoyi/uploadPath）
    @Value("${ruoyi.profile}")
    private String uploadRootPath;

    // 图片存储的子目录（根据你的实际图片存放位置调整，比如签到图片存在sign目录）
    // ******** 请根据实际情况修改这个目录 ********
    private static final String IMAGE_SUB_DIR = "sign";
    // 静态资源映射的访问前缀（对应你配置的/profile/**）
    private static final String IMAGE_ACCESS_PREFIX = "/profile/";

    /**
     * 查询报名信息列表
     */
    @PreAuthorize("@ss.hasPermi('activity:enrollinfo:list')")
    @GetMapping("/list")
    public TableDataInfo list(SysActivityEnroll sysActivityEnroll) {
        startPage();
        List<SysActivityEnroll> list = sysActivityEnrollService.selectSysActivityEnrollList(sysActivityEnroll);
        return getDataTable(list);
    }

    /**
     * 导出报名信息列表
     */
    @PreAuthorize("@ss.hasPermi('activity:enrollinfo:export')")
    @Log(title = "报名信息", businessType = BusinessType.EXPORT)
    @PostMapping("/export")
    public void export(HttpServletResponse response, SysActivityEnroll sysActivityEnroll) {
        List<SysActivityEnroll> list = sysActivityEnrollService.selectSysActivityEnrollList(sysActivityEnroll);
        ExcelUtil<SysActivityEnroll> util = new ExcelUtil<SysActivityEnroll>(SysActivityEnroll.class);
        util.exportExcel(response, list, "报名信息数据");
    }

    /**
     * 获取报名信息详细信息
     */
    @PreAuthorize("@ss.hasPermi('activity:enrollinfo:query')")
    @GetMapping(value = "/{enrollId}")
    public AjaxResult getInfo(@PathVariable("enrollId") Long enrollId) {
        return success(sysActivityEnrollService.selectSysActivityEnrollByEnrollId(enrollId));
    }

    /**
     * 新增报名信息
     */
    @PreAuthorize("@ss.hasPermi('activity:enrollinfo:add')")
    @Log(title = "报名信息", businessType = BusinessType.INSERT)
    @PostMapping
    public AjaxResult add(@RequestBody SysActivityEnroll sysActivityEnroll) {
        sysActivityEnrollService.insertSysActivityEnroll(sysActivityEnroll);
        // return toAjax(sysActivityEnrollService.insertSysActivityEnroll(sysActivityEnroll));
        return AjaxResult.success("报名成功");
    }

    /**
     * 修改报名信息
     */
    @PreAuthorize("@ss.hasPermi('activity:enrollinfo:edit')")
    @Log(title = "报名信息", businessType = BusinessType.UPDATE)
    @PutMapping
    public AjaxResult edit(@RequestBody SysActivityEnroll sysActivityEnroll) {
        return toAjax(sysActivityEnrollService.updateSysActivityEnroll(sysActivityEnroll));
    }

    /**
     * 删除报名信息
     */
    @PreAuthorize("@ss.hasPermi('activity:enrollinfo:remove')")
    @Log(title = "报名信息", businessType = BusinessType.DELETE)
    @DeleteMapping("/{enrollIds}")
    public AjaxResult remove(@PathVariable Long[] enrollIds) {
        sysActivityEnrollService.deleteSysActivityEnrollByEnrollIds(enrollIds);
        //return toAjax(sysActivityEnrollService.deleteSysActivityEnrollByEnrollIds(enrollIds));
        return AjaxResult.success("取消成功");
    }

    /**
     * 签到管理
     */
    @PreAuthorize("@ss.hasPermi('activity:enrollinfo:sign')")
    @PostMapping("/sign/{enrollId}")
    public AjaxResult sign(@PathVariable Long enrollId) {
        sysActivityEnrollService.signEnroll(enrollId);
        return AjaxResult.success("签到成功");
    }

    @PreAuthorize("@ss.hasPermi('activity:enrollinfo:sign')")
    @PostMapping("/unsign/{enrollId}")
    public AjaxResult unsign(@PathVariable Long enrollId)
    {
        sysActivityEnrollService.unsignEnroll(enrollId);
        return AjaxResult.success("状态设置成功");
    }

    /**
     * 二维码签到
     */
/*  TODO：待完善
    @PreAuthorize("@ss.hasPermi('activity:enrollinfo:qrcode')")
    @PostMapping("/qrcode/{activityId}")
    public AjaxResult qrcode(@PathVariable Long activityId)
        {
        sysActivityEnrollService.signEnroll(activityId);
        return AjaxResult.success("签到成功");
        }*/

    /**
     * 二维码签到（返回签到结果+图片URL）
     */
    @PostMapping("/scansign/{enrollId}")
    public AjaxResult scansign(@PathVariable Long enrollId)
    {
        try {
            System.out.println("===== 二维码签到请求开始 =====");
            System.out.println("请求参数 enrollId: " + enrollId);

            // 1. 执行原有签到逻辑
            sysActivityEnrollService.scansignEnroll(enrollId);

            // 2. 拼接已生成图片的文件名（******** 核心：替换为你的实际图片命名规则 ********）
            // 示例：假设图片名是 enrollId + "_qrcode.png"，请根据实际生成逻辑修改
            String imageFileName =  "1.png";
            System.out.println("图片文件名: " + imageFileName);

            // 4. 拼接图片的访问URL（包含sign子目录）
            String imageUrl = IMAGE_ACCESS_PREFIX + IMAGE_SUB_DIR + "/" + imageFileName;
            System.out.println("生成的图片URL: " + imageUrl);

            Map<String, Object> resultData = buildResultData(enrollId, imageUrl);
            System.out.println("返回的结果数据: " + resultData);

            // 6. 返回签到成功结果+图片URL
            AjaxResult result = AjaxResult.success("签到成功", resultData);
            System.out.println("返回的AjaxResult: " + result);
            System.out.println("===== 二维码签到请求结束 =====");
            return result;
        } catch (Exception e) {
            // 捕获所有异常，返回友好的错误信息
            System.err.println("二维码签到异常详情：");
            e.printStackTrace();
            return AjaxResult.error(e.getMessage() != null ? e.getMessage() : "签到失败");
        }
    }

    /**
     * 构建返回结果数据（封装字段，便于维护）
     */
    private Map<String, Object> buildResultData(Long enrollId, String imageUrl ) {
        Map<String, Object> resultData = new HashMap<>();
        resultData.put("enrollId", enrollId);       // 报名ID
        resultData.put("imageUrl", imageUrl);       // 图片访问URL
        resultData.put("imageExist", true);         // 图片是否存在

        return resultData;
    }

    /**
     * 查询某活动的报名及签到状态列表
     */
    @PreAuthorize("@ss.hasPermi('activity:enrollinfo:enrollstatus')")
    @GetMapping("selectActivityEnrollStatus")
    public TableDataInfo selectActivityEnrollStatus(Integer activityId) {
        startPage();
        List<SelectActivityEnrollStatusVO> list = sysActivityEnrollService.selectActivityEnrollStatus(activityId);
        return getDataTable(list);
    }
}
