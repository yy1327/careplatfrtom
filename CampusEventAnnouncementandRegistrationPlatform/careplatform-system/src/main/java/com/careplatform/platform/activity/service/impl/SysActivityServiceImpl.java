package com.careplatform.platform.activity.service.impl;

import java.util.List;

import com.careplatform.common.core.domain.AjaxResult;
import com.careplatform.common.utils.DateUtils;
import com.careplatform.common.utils.SecurityUtils;
import com.careplatform.common.utils.bean.BeanUtils;
import com.careplatform.platform.activity.domain.SysActivity;
import com.careplatform.platform.activity.domain.dto.ActivityPublishDTO;
import com.careplatform.platform.activity.domain.dto.AuditActivityDTO;
import com.careplatform.platform.activity.domain.vo.SysActivityEnrollVO;
import com.careplatform.platform.activity.domain.vo.SysActivityVO;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import com.careplatform.platform.activity.mapper.SysActivityMapper;
import com.careplatform.platform.activity.service.ISysActivityService;
import org.springframework.transaction.annotation.Transactional;

/**
 * 活动信息Service业务层处理
 * 
 * @author torpedo
 * @date 2025-12-27
 */
@Service
public class SysActivityServiceImpl implements ISysActivityService 
{
    @Autowired
    private SysActivityMapper sysActivityMapper;

    /**
     * 查询活动信息
     * 
     * @param activityId 活动信息主键
     * @return 活动信息
     */
    @Override
    public SysActivity selectSysActivityByActivityId(Long activityId)
    {
        return sysActivityMapper.selectSysActivityByActivityId(activityId);
    }

    /**
     * 查询活动信息列表
     * 
     * @param sysActivity 活动信息
     * @return 活动信息
     */
    @Override
    public List<SysActivityVO> selectSysActivityList(SysActivityVO sysActivity)
    {
        return sysActivityMapper.selectSysActivityList(sysActivity);
    }

    /**
     * 新增活动信息
     * 
     * @param sysActivity 活动信息
     * @return 结果
     */
    @Override
    public int insertSysActivity(SysActivity sysActivity)
    {
        sysActivity.setCreateTime(DateUtils.getNowDate());
        return sysActivityMapper.insertSysActivity(sysActivity);
    }

    /**
     * 修改活动信息
     * 
     * @param sysActivity 活动信息
     * @return 结果
     */
    @Override
    public int updateSysActivity(SysActivity sysActivity)
    {
        sysActivity.setUpdateTime(DateUtils.getNowDate());
        return sysActivityMapper.updateSysActivity(sysActivity);
    }

    /**
     * 批量删除活动信息
     * 
     * @param activityIds 需要删除的活动信息主键
     * @return 结果
     */
    @Override
    public int deleteSysActivityByActivityIds(Long[] activityIds)
    {
        return sysActivityMapper.deleteSysActivityByActivityIds(activityIds);
    }

    /**
     * 删除活动信息信息
     * 
     * @param activityId 活动信息主键
     * @return 结果
     */
    @Override
    public int deleteSysActivityByActivityId(Long activityId)
    {
        return sysActivityMapper.deleteSysActivityByActivityId(activityId);
    }

    @Override
    public List<SysActivityEnrollVO> selectMyEnrollActivityList(SysActivityEnrollVO sysActivityEnrollVO) {
        return sysActivityMapper.selectMyEnrollActivityList(sysActivityEnrollVO);
    }

    @Transactional
    public AjaxResult auditActivity(AuditActivityDTO dto) {
        SysActivity activity = sysActivityMapper.selectSysActivityByActivityId(dto.getActivityId());
        if(activity == null) {
            return AjaxResult.error("活动不存在");
        }
        if(!activity.getStatus().equals("5")) { // 5=未审核
            return AjaxResult.error("活动状态不可审核");
        }

        if(dto.getApproved()) {
            activity.setStatus("0"); // 审核通过，初始状态未开始
            activity.setAuditReason("审核通过，允许开展活动");
        } else {
            activity.setStatus("6"); // 审核不通过
            activity.setAuditReason(dto.getAuditReason());
        }

        activity.setAuditorId(SecurityUtils.getUserId());
        activity.setAuditTime(DateUtils.getNowDate());

        sysActivityMapper.updateSysActivity(activity);
        return AjaxResult.success("审核完成");
    }

    @Override
    @Transactional
    public int publishActivity(ActivityPublishDTO dto) {

        SysActivity activity = new SysActivity();
        BeanUtils.copyProperties(dto, activity);

        // 当前登录用户作为发起人
        activity.setCreatorId(SecurityUtils.getUserId());
        activity.setCreateTime(DateUtils.getNowDate());
        activity.setAuditorId(SecurityUtils.getUserId());
        activity.setStatus("5"); // 默认状态为未审核
        activity.setAuditReason("活动未审核");

        return sysActivityMapper.insertSysActivity(activity);
    }

    @Override
    public SysActivityVO selectActivityDetailInfo(Long activityId) {
        return sysActivityMapper.selectActivityDetailInfo(activityId);
    }
}
