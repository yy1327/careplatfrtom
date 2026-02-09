package com.careplatform.platform.student.domain;

import java.math.BigDecimal;
import org.apache.commons.lang3.builder.ToStringBuilder;
import org.apache.commons.lang3.builder.ToStringStyle;
import com.careplatform.common.annotation.Excel;
import com.careplatform.common.core.domain.BaseEntity;

/**
 * 学分变化明细对象 sys_credit_detail
 * 
 * @author torpedo
 * @date 2025-12-27
 */
public class SysCreditDetail extends BaseEntity
{
    private static final long serialVersionUID = 1L;

    /** 学分明细ID */
    private Long detailId;

    /** 用户ID */
    @Excel(name = "用户ID")
    private Long userId;

    /** 活动ID */
    @Excel(name = "活动ID")
    private Long activityId;

    /** 活动类型 */
    @Excel(name = "活动类型")
    private Long activityType;

    /** 获得学分 */
    @Excel(name = "获得学分")
    private BigDecimal creditValue;

    public void setDetailId(Long detailId) 
    {
        this.detailId = detailId;
    }

    public Long getDetailId() 
    {
        return detailId;
    }

    public void setUserId(Long userId)
    {
        this.userId = userId;
    }

    public Long getUserId()
    {
        return userId;
    }

    public void setActivityId(Long activityId) 
    {
        this.activityId = activityId;
    }

    public Long getActivityId() 
    {
        return activityId;
    }

    public void setActivityType(Long activityType) 
    {
        this.activityType = activityType;
    }

    public Long getActivityType() 
    {
        return activityType;
    }

    public void setCreditValue(BigDecimal creditValue) 
    {
        this.creditValue = creditValue;
    }

    public BigDecimal getCreditValue() 
    {
        return creditValue;
    }

    @Override
    public String toString() {
        return new ToStringBuilder(this,ToStringStyle.MULTI_LINE_STYLE)
            .append("detailId", getDetailId())
            .append("userId", getUserId())
            .append("activityId", getActivityId())
            .append("activityType", getActivityType())
            .append("creditValue", getCreditValue())
            .append("createTime", getCreateTime())
            .toString();
    }
}
