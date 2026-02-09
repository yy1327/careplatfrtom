package com.careplatform.platform.activity.mapper;

import java.util.List;

import com.careplatform.platform.activity.domain.SysActivityEnroll;
import com.careplatform.platform.activity.domain.vo.SelectActivityEnrollStatusVO;
import com.careplatform.platform.activity.domain.vo.SysCancelEnroll;
import org.apache.ibatis.annotations.Param;

/**
 * 报名信息Mapper接口
 * 
 * @author torpedo
 * @date 2025-12-28
 */
public interface SysActivityEnrollMapper 
{
    /**
     * 查询报名信息
     * 
     * @param enrollId 报名信息主键
     * @return 报名信息
     */
    public SysActivityEnroll selectSysActivityEnrollByEnrollId(Long enrollId);

    /**
     * 查询报名信息列表
     * 
     * @param sysActivityEnroll 报名信息
     * @return 报名信息集合
     */
    public List<SysActivityEnroll> selectSysActivityEnrollList(SysActivityEnroll sysActivityEnroll);

    /**
     * 新增报名信息
     * 
     * @param sysActivityEnroll 报名信息
     * @return 结果
     */
    public int insertSysActivityEnroll(SysActivityEnroll sysActivityEnroll);

    /**
     * 修改报名信息
     * 
     * @param sysActivityEnroll 报名信息
     * @return 结果
     */
    public int updateSysActivityEnroll(SysActivityEnroll sysActivityEnroll);

    /**
     * 删除报名信息
     * 
     * @param enrollId 报名信息主键
     * @return 结果
     */
    public int deleteSysActivityEnrollByEnrollId(Long enrollId);

    /**
     * 批量删除报名信息
     * 
     * @param enrollIds 需要删除的数据主键集合
     * @return 结果
     */
    public int deleteSysActivityEnrollByEnrollIds(Long[] enrollIds);

    /**
     * 查询用户是否报名
     *
     * @param activityId 活动id
     * @param userId 用户id
     * @return 是否报名
     */
    int selectEnrollCount(@Param("activityId") Long activityId,
                          @Param("userId") Long userId);


    /**
     * 签到
     *
     * @param enrollId 报名id
     * @return 是否成功
     */
    int signEnroll(Long enrollId);

    int unSignEnroll(Long enrollId);

    /**
     * 查询某活动的报名及签到状态列表
     * @param activityId 活动ID
     * @return 结果数
     */
    List<SelectActivityEnrollStatusVO> selectActivityEnrollStatus(Integer activityId);

    /**
     * 根据报名id查询活动信息
     * @param enrollIds 报名id
     * @return 活动信息
     */
    List<SysCancelEnroll> selectEnrollWithActivityByIds(Long[] enrollIds);

    /**
     * 更新报名人数
     * @param activityId 活动id
     * @param count 更新人数
     * @return 是否成功
     */
    int decreaseEnrolledCount(@Param("activityId") Long activityId,
                              @Param("count") int count);

    List<SysActivityEnroll> selectUnAwardedEnrollByActivity(Long activityId);

    public int markEnrollCreditAwarded(Long enrollId);
}
