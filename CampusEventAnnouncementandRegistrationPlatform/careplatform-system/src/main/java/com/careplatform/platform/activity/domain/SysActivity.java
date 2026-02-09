package com.careplatform.platform.activity.domain;

import java.math.BigDecimal;
import java.util.Date;
import com.fasterxml.jackson.annotation.JsonFormat;
import org.apache.commons.lang3.builder.ToStringBuilder;
import org.apache.commons.lang3.builder.ToStringStyle;
import com.careplatform.common.annotation.Excel;
import com.careplatform.common.core.domain.BaseEntity;

/**
 * 活动信息对象 sys_activity
 * 
 * @author torpedo
 * @date 2025-12-27
 */
public class SysActivity extends BaseEntity
{
    private static final long serialVersionUID = 1L;

    /** 活动ID */
    @Excel(name = "活动ID")
    private Long activityId;

    /** 活动名称 */
    @Excel(name = "活动名称")
    private String activityName;

    /** 活动类型 */
    @Excel(name = "活动类型")
    private Long activityType;

    /** 学分数 */
    @Excel(name = "学分数")
    private BigDecimal creditValue;

    /** 发起人 */
    @Excel(name = "发起人")
    private Long creatorId;

    /** 活动介绍 */
    @Excel(name = "活动介绍")
    private String description;

    /** 报名开始时间 */
    @JsonFormat(pattern = "yyyy-MM-dd HH:mm:ss", timezone = "Asia/Shanghai")
    @Excel(name = "报名开始时间", width = 30, dateFormat = "yyyy-MM-dd")
    private Date enrollStart;

    /** 报名结束时间 */
    @JsonFormat(pattern = "yyyy-MM-dd HH:mm:ss", timezone = "Asia/Shanghai")
    @Excel(name = "报名结束时间", width = 30, dateFormat = "yyyy-MM-dd")
    private Date enrollEnd;

    /** 活动时间 */
    @JsonFormat(pattern = "yyyy-MM-dd HH:mm:ss", timezone = "Asia/Shanghai")
    @Excel(name = "活动时间", width = 30, dateFormat = "yyyy-MM-dd")
    private Date activityTime;

    /** 活动结束时间 */
    @JsonFormat(pattern = "yyyy-MM-dd HH:mm:ss", timezone = "Asia/Shanghai")
    @Excel(name = "活动结束时间", width = 30, dateFormat = "yyyy-MM-dd")
    private Date activityEnd;

    /** 活动地点 */
    @Excel(name = "活动地点")
    private String location;

    /** 最大报名人数 */
    @Excel(name = "最大报名人数")
    private Long maxPeople;

    /** 已报名人数 */
    @Excel(name = "已报名人数")
    private Long enrolledCount;

    /** 状态 */
    @Excel(name = "状态")
    private String status;

    /** 活动图片路径 */
    @Excel(name = "活动图片路径")
    private String imagePath;

    /** 审核理由 */
    @Excel(name = "审核理由")
    private String auditReason;

    /** 审核人ID */
    @Excel(name = "审核人ID")
    private Long auditorId;

    @Excel(name = "是否结算")
    private Long creditSettled;

    @Excel(name = "审核时间")
    private Date auditTime;

    public Long getCreditSettled() {
        return creditSettled;
    }

    public void setCreditSettled(Long creditSettled) {
        this.creditSettled = creditSettled;
    }

    public void setActivityId(Long activityId) 
    {
        this.activityId = activityId;
    }

    public Long getActivityId() 
    {
        return activityId;
    }

    public void setActivityName(String activityName) 
    {
        this.activityName = activityName;
    }

    public String getActivityName() 
    {
        return activityName;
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

    public void setCreatorId(Long creatorId) 
    {
        this.creatorId = creatorId;
    }

    public Long getCreatorId() 
    {
        return creatorId;
    }

    public void setDescription(String description) 
    {
        this.description = description;
    }

    public String getDescription() 
    {
        return description;
    }

    public void setEnrollStart(Date enrollStart) 
    {
        this.enrollStart = enrollStart;
    }

    public Date getEnrollStart() 
    {
        return enrollStart;
    }

    public void setEnrollEnd(Date enrollEnd) 
    {
        this.enrollEnd = enrollEnd;
    }

    public Date getEnrollEnd() 
    {
        return enrollEnd;
    }

    public void setActivityTime(Date activityTime) 
    {
        this.activityTime = activityTime;
    }

    public Date getActivityTime() 
    {
        return activityTime;
    }

    public void setActivityEnd(Date activityEnd)
    {
        this.activityEnd = activityEnd;
    }

    public Date getActivityEnd()
    {
        return activityEnd;
    }


    public void setLocation(String location) 
    {
        this.location = location;
    }

    public String getLocation() 
    {
        return location;
    }

    public void setMaxPeople(Long maxPeople) 
    {
        this.maxPeople = maxPeople;
    }

    public Long getMaxPeople() 
    {
        return maxPeople;
    }

    public void setEnrolledCount(Long enrolledCount) 
    {
        this.enrolledCount = enrolledCount;
    }

    public Long getEnrolledCount() 
    {
        return enrolledCount;
    }

    public void setStatus(String status) 
    {
        this.status = status;
    }

    public String getStatus() 
    {
        return status;
    }

    public void setImagePath(String imagePath) 
    {
        this.imagePath = imagePath;
    }

    public String getImagePath() 
    {
        return imagePath;
    }

    @Override
    public String toString() {
        return new ToStringBuilder(this,ToStringStyle.MULTI_LINE_STYLE)
            .append("activityId", getActivityId())
            .append("activityName", getActivityName())
            .append("activityType", getActivityType())
            .append("creditValue", getCreditValue())
            .append("creatorId", getCreatorId())
            .append("description", getDescription())
            .append("enrollStart", getEnrollStart())
            .append("enrollEnd", getEnrollEnd())
            .append("activityTime", getActivityTime())
            .append("activityEnd", getActivityEnd())
            .append("location", getLocation())
            .append("maxPeople", getMaxPeople())
            .append("enrolledCount", getEnrolledCount())
            .append("status", getStatus())
            .append("imagePath", getImagePath())
            .append("createTime", getCreateTime())
            .append("updateTime", getUpdateTime())
            .append("auditReason", getAuditReason())
            .append("auditorId", getAuditorId())
                .append("auditTime", getAuditTime())
            .append("creditSettled", getCreditSettled())
            .toString();
    }

    public String getAuditReason() {
        return auditReason;
    }

    public void setAuditReason(String auditReason) {
        this.auditReason = auditReason;
    }

    public Long getAuditorId() {
        return auditorId;
    }

    public void setAuditorId(Long auditorId) {
        this.auditorId = auditorId;
    }

    public Date getAuditTime() {
        return auditTime;
    }

    public void setAuditTime(Date auditTime) {
        this.auditTime = auditTime;
    }
}
