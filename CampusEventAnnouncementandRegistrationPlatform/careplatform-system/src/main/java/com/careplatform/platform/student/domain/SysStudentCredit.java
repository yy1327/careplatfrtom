package com.careplatform.platform.student.domain;

import java.math.BigDecimal;
import org.apache.commons.lang3.builder.ToStringBuilder;
import org.apache.commons.lang3.builder.ToStringStyle;
import com.careplatform.common.annotation.Excel;
import com.careplatform.common.core.domain.BaseEntity;

/**
 * 学分汇总对象 sys_student_credit
 * 
 * @author torpedo
 * @date 2025-12-28
 */
public class SysStudentCredit extends BaseEntity
{
    private static final long serialVersionUID = 1L;

    /** 学分ID */
    private Long creditId;

    /** 用户ID */
    @Excel(name = "用户ID")
    private Long userId;

    /** 信誉积分 */
    @Excel(name = "信誉积分")
    private Long reputationScore;

    /** 总学分 */
    @Excel(name = "总学分")
    private BigDecimal totalCredit;

    /** 主题引领学分 */
    @Excel(name = "主题引领学分")
    private BigDecimal themeCredit;

    /** 文化健康学分 */
    @Excel(name = "文化健康学分")
    private BigDecimal cultureCredit;

    /** 创新创业学分 */
    @Excel(name = "创新创业学分")
    private BigDecimal innovationCredit;

    /** 社会实践学分 */
    @Excel(name = "社会实践学分")
    private BigDecimal practiceCredit;

    public void setCreditId(Long creditId) 
    {
        this.creditId = creditId;
    }

    public Long getCreditId() 
    {
        return creditId;
    }

    public void setUserId(Long userId)
    {
        this.userId = userId;
    }

    public Long getUserId()
    {
        return userId;
    }

    public void setReputationScore(Long reputationScore) 
    {
        this.reputationScore = reputationScore;
    }

    public Long getReputationScore() 
    {
        return reputationScore;
    }

    public void setTotalCredit(BigDecimal totalCredit) 
    {
        this.totalCredit = totalCredit;
    }

    public BigDecimal getTotalCredit() 
    {
        return totalCredit;
    }

    public void setThemeCredit(BigDecimal themeCredit) 
    {
        this.themeCredit = themeCredit;
    }

    public BigDecimal getThemeCredit() 
    {
        return themeCredit;
    }

    public void setCultureCredit(BigDecimal cultureCredit) 
    {
        this.cultureCredit = cultureCredit;
    }

    public BigDecimal getCultureCredit() 
    {
        return cultureCredit;
    }

    public void setInnovationCredit(BigDecimal innovationCredit) 
    {
        this.innovationCredit = innovationCredit;
    }

    public BigDecimal getInnovationCredit() 
    {
        return innovationCredit;
    }

    public void setPracticeCredit(BigDecimal practiceCredit) 
    {
        this.practiceCredit = practiceCredit;
    }

    public BigDecimal getPracticeCredit() 
    {
        return practiceCredit;
    }

    @Override
    public String toString() {
        return new ToStringBuilder(this,ToStringStyle.MULTI_LINE_STYLE)
            .append("creditId", getCreditId())
            .append("userId", getUserId())
            .append("reputationScore", getReputationScore())
            .append("totalCredit", getTotalCredit())
            .append("themeCredit", getThemeCredit())
            .append("cultureCredit", getCultureCredit())
            .append("innovationCredit", getInnovationCredit())
            .append("practiceCredit", getPracticeCredit())
            .append("updateTime", getUpdateTime())
            .toString();
    }
}
