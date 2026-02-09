package com.careplatform.platform.student.service;

import java.util.List;
import com.careplatform.platform.student.domain.SysStudentCredit;

/**
 * 学分汇总Service接口
 * 
 * @author torpedo
 * @date 2025-12-28
 */
public interface ISysStudentCreditService 
{
    /**
     * 查询学分汇总
     * 
     * @param creditId 学分汇总主键
     * @return 学分汇总
     */
    public SysStudentCredit selectSysStudentCreditByCreditId(Long creditId);

    /**
     * 查询学分汇总列表
     * 
     * @param sysStudentCredit 学分汇总
     * @return 学分汇总集合
     */
    public List<SysStudentCredit> selectSysStudentCreditList(SysStudentCredit sysStudentCredit);

    /**
     * 新增学分汇总
     * 
     * @param sysStudentCredit 学分汇总
     * @return 结果
     */
    public int insertSysStudentCredit(SysStudentCredit sysStudentCredit);

    /**
     * 修改学分汇总
     * 
     * @param sysStudentCredit 学分汇总
     * @return 结果
     */
    public int updateSysStudentCredit(SysStudentCredit sysStudentCredit);

    /**
     * 批量删除学分汇总
     * 
     * @param creditIds 需要删除的学分汇总主键集合
     * @return 结果
     */
    public int deleteSysStudentCreditByCreditIds(Long[] creditIds);

    /**
     * 删除学分汇总信息
     * 
     * @param creditId 学分汇总主键
     * @return 结果
     */
    public int deleteSysStudentCreditByCreditId(Long creditId);
}
