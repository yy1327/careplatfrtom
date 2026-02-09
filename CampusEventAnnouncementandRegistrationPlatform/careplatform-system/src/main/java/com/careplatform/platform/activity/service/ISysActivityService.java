package com.careplatform.platform.activity.service;

import java.util.List;

import com.careplatform.common.core.domain.AjaxResult;
import com.careplatform.platform.activity.domain.SysActivity;
import com.careplatform.platform.activity.domain.dto.ActivityPublishDTO;
import com.careplatform.platform.activity.domain.dto.AuditActivityDTO;
import com.careplatform.platform.activity.domain.vo.SysActivityEnrollVO;
import com.careplatform.platform.activity.domain.vo.SysActivityVO;

/**
 * 活动信息Service接口
 * 
 * @author torpedo
 * @date 2025-12-27
 */
public interface ISysActivityService 
{
    /**
     * 查询活动信息
     * 
     * @param activityId 活动信息主键
     * @return 活动信息
     */
    public SysActivity selectSysActivityByActivityId(Long activityId);

    /**
     * 查询活动信息列表
     * 
      * @param sysActivityVO 活动信息
     * @return 活动信息集合
     */
    public List<SysActivityVO> selectSysActivityList(SysActivityVO sysActivityVO);

    /**
     * 新增活动信息
     * 
     * @param sysActivity 活动信息
     * @return 结果
     */
    public int insertSysActivity(SysActivity sysActivity);

    /**
     * 修改活动信息
     * 
     * @param sysActivity 活动信息
     * @return 结果
     */
    public int updateSysActivity(SysActivity sysActivity);

    /**
     * 批量删除活动信息
     * 
     * @param activityIds 需要删除的活动信息主键集合
     * @return 结果
     */
    public int deleteSysActivityByActivityIds(Long[] activityIds);

    /**
     * 删除活动信息信息
     * 
     * @param activityId 活动信息主键
     * @return 结果
     */
    public int deleteSysActivityByActivityId(Long activityId);
    /**
     * 查询我报名的活动列表
     * @param sysActivityEnrollVO  查询条件
     * @return 结果
     */
    List<SysActivityEnrollVO> selectMyEnrollActivityList(SysActivityEnrollVO sysActivityEnrollVO);

    /**
     * 活动审核
     * @param dto 审核参数
     * @return 响应结果
     */
    public AjaxResult auditActivity(AuditActivityDTO dto);

    /**
     * 发布活动
     *
     * @param dto 发布参数
     * @return 响应结果
     */
    public int publishActivity(ActivityPublishDTO dto);

    /**
     * 查询某活动详细信息
     */
    public SysActivityVO selectActivityDetailInfo(Long activityId);
}
