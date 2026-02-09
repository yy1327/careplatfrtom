package com.careplatform.platform.activitycenter.controller;

import com.careplatform.common.core.controller.BaseController;
import com.careplatform.common.core.page.TableDataInfo;
import com.careplatform.platform.activity.domain.vo.SysActivityEnrollVO;
import com.careplatform.platform.activity.service.ISysActivityService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.security.access.prepost.PreAuthorize;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import java.util.List;

@RestController
@RequestMapping("/activitycenter/myenroll")
public class ActivityMyEnrollController extends BaseController {
    @Autowired
    private ISysActivityService sysActivityService;

    /**
     * 查询活动信息列表
     */
    @PreAuthorize("@ss.hasPermi('activitycenter:myenroll:list')")
    @GetMapping("/list")
    public TableDataInfo list(SysActivityEnrollVO sysActivityEnrollVO) {

        Long userId = getUserId();
        startPage();

        sysActivityEnrollVO.setUserId(userId);
        List<SysActivityEnrollVO> list =
                sysActivityService.selectMyEnrollActivityList(sysActivityEnrollVO);

        return getDataTable(list);
    }
}
