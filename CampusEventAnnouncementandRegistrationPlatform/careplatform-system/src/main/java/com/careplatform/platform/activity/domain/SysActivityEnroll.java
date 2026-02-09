package com.careplatform.platform.activity.domain;

import com.careplatform.common.annotation.Excel;
import com.careplatform.common.core.domain.BaseEntity;
import com.fasterxml.jackson.annotation.JsonFormat;
import org.apache.commons.lang3.builder.ToStringBuilder;
import org.apache.commons.lang3.builder.ToStringStyle;

import java.util.Date;

/**
 * 报名信息对象 sys_activity_enroll
 * 
 * @author torpedo
 * @date 2025-12-28
 */
public class SysActivityEnroll extends BaseEntity
{
    private static final long serialVersionUID = 1L;

    /** 报名ID */
    private Long enrollId;

    /** 活动ID */
    @Excel(name = "活动ID")
    private Long activityId;

    /** 用户ID */
    @Excel(name = "用户ID")
    private Long userId;

    /** 报名时间 */
    @JsonFormat(pattern = "yyyy-MM-dd")
    @Excel(name = "报名时间", width = 30, dateFormat = "yyyy-MM-dd")
    private Date enrollTime;

    /** 参与状态 */
    @Excel(name = "参与状态")
    private Long participationStatus;

    public void setEnrollId(Long enrollId) 
    {
        this.enrollId = enrollId;
    }

    public Long getEnrollId() 
    {
        return enrollId;
    }

    public void setActivityId(Long activityId) 
    {
        this.activityId = activityId;
    }

    public Long getActivityId() 
    {
        return activityId;
    }

    public void setUserId(Long userId) 
    {
        this.userId = userId;
    }

    public Long getUserId() 
    {
        return userId;
    }

    public void setEnrollTime(Date enrollTime) 
    {
        this.enrollTime = enrollTime;
    }

    public Date getEnrollTime() 
    {
        return enrollTime;
    }

    public void setParticipationStatus(Long participationStatus) 
    {
        this.participationStatus = participationStatus;
    }

    public Long getParticipationStatus() 
    {
        return participationStatus;
    }

    @Override
    public String toString() {
        return new ToStringBuilder(this,ToStringStyle.MULTI_LINE_STYLE)
            .append("enrollId", getEnrollId())
            .append("activityId", getActivityId())
            .append("userId", getUserId())
            .append("enrollTime", getEnrollTime())
            .append("participationStatus", getParticipationStatus())
            .toString();
    }
}
