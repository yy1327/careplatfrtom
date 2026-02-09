package com.careplatform.platform.activity.service;

import java.util.List;
import com.careplatform.platform.activity.domain.SysActivityEnroll;
import com.careplatform.platform.activity.domain.vo.SelectActivityEnrollStatusVO;

/**
 * 报名信息Service接口
 * 
 * @author torpedo
 * @date 2025-12-28
 */
public interface ISysActivityEnrollService 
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
     * 批量删除报名信息
     * 
     * @param enrollIds 需要删除的报名信息主键集合
     * @return 结果
     */
    public int deleteSysActivityEnrollByEnrollIds(Long[] enrollIds);

    /**
     * 删除报名信息信息
     * 
     * @param enrollId 报名信息主键
     * @return 结果
     */
    public int deleteSysActivityEnrollByEnrollId(Long enrollId);

    /**
     * 签到
     *
     * @param enrollId 报名记录ID
     * @return 签到结果
     */
    public int signEnroll(Long enrollId);

    public int unsignEnroll(Long enrollId);

    /**
     * 查询某活动的报名及签到状态列表
     */
    public List<SelectActivityEnrollStatusVO> selectActivityEnrollStatus(Integer activityId);

    public void scansignEnroll(Long enrollId);
}
