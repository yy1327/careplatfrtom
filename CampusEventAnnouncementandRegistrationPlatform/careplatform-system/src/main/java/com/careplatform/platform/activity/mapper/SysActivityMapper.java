package com.careplatform.platform.activity.mapper;

import java.util.List;

import com.careplatform.platform.activity.domain.SysActivity;
import com.careplatform.platform.activity.domain.vo.SysActivityEnrollVO;
import com.careplatform.platform.activity.domain.vo.SysActivityVO;

/**
 * 活动信息Mapper接口
 * 
 * @author torpedo
 * @date 2025-12-27
 */
public interface SysActivityMapper 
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
     * @param sysActivity 活动信息
     * @return 活动信息集合
     */
    public List<SysActivityVO> selectSysActivityList(SysActivityVO sysActivity);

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
     * 删除活动信息
     * 
     * @param activityId 活动信息主键
     * @return 结果
     */
    public int deleteSysActivityByActivityId(Long activityId);

    /**
     * 批量删除活动信息
     * 
     * @param activityIds 需要删除的数据主键集合
     * @return 结果
     */
    public int deleteSysActivityByActivityIds(Long[] activityIds);

    /**
     * 查询我报名的活动列表
      * @param sysActivityEnrollVO  查询条件
     * @return 列表
     */
    List<SysActivityEnrollVO> selectMyEnrollActivityList(SysActivityEnrollVO sysActivityEnrollVO);


    /**
     * 递增报名人数
     * @param activityId 活动ID
     * @return 影响行数
     */
    int increaseEnrolledCount(Long activityId);

    /**
     * 递减报名人数
     * @param activityId 活动ID
     * @return 影响行数
     */
    int decreaseEnrolledCount(Long activityId);

    /**
     * 查询活动详情信息
     * @param activityId 活动ID
     * @return 活动详情信息
     */
    public SysActivityVO selectActivityDetailInfo(Long activityId);

    public int setActivityCreditSettled(Long activityId);
}
