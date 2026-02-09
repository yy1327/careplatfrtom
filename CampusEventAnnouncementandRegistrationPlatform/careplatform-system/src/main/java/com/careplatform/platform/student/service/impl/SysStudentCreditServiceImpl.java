package com.careplatform.platform.student.service.impl;

import java.util.List;
import com.careplatform.common.utils.DateUtils;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import com.careplatform.platform.student.mapper.SysStudentCreditMapper;
import com.careplatform.platform.student.domain.SysStudentCredit;
import com.careplatform.platform.student.service.ISysStudentCreditService;

/**
 * 学分汇总Service业务层处理
 * 
 * @author torpedo
 * @date 2025-12-28
 */
@Service
public class SysStudentCreditServiceImpl implements ISysStudentCreditService 
{
    @Autowired
    private SysStudentCreditMapper sysStudentCreditMapper;

    /**
     * 查询学分汇总
     * 
     * @param creditId 学分汇总主键
     * @return 学分汇总
     */
    @Override
    public SysStudentCredit selectSysStudentCreditByCreditId(Long creditId)
    {
        return sysStudentCreditMapper.selectSysStudentCreditByCreditId(creditId);
    }

    /**
     * 查询学分汇总列表
     * 
     * @param sysStudentCredit 学分汇总
     * @return 学分汇总
     */
    @Override
    public List<SysStudentCredit> selectSysStudentCreditList(SysStudentCredit sysStudentCredit)
    {
        return sysStudentCreditMapper.selectSysStudentCreditList(sysStudentCredit);
    }

    /**
     * 新增学分汇总
     * 
     * @param sysStudentCredit 学分汇总
     * @return 结果
     */
    @Override
    public int insertSysStudentCredit(SysStudentCredit sysStudentCredit)
    {
        return sysStudentCreditMapper.insertSysStudentCredit(sysStudentCredit);
    }

    /**
     * 修改学分汇总
     * 
     * @param sysStudentCredit 学分汇总
     * @return 结果
     */
    @Override
    public int updateSysStudentCredit(SysStudentCredit sysStudentCredit)
    {
        sysStudentCredit.setUpdateTime(DateUtils.getNowDate());
        return sysStudentCreditMapper.updateSysStudentCredit(sysStudentCredit);
    }

    /**
     * 批量删除学分汇总
     * 
     * @param creditIds 需要删除的学分汇总主键
     * @return 结果
     */
    @Override
    public int deleteSysStudentCreditByCreditIds(Long[] creditIds)
    {
        return sysStudentCreditMapper.deleteSysStudentCreditByCreditIds(creditIds);
    }

    /**
     * 删除学分汇总信息
     * 
     * @param creditId 学分汇总主键
     * @return 结果
     */
    @Override
    public int deleteSysStudentCreditByCreditId(Long creditId)
    {
        return sysStudentCreditMapper.deleteSysStudentCreditByCreditId(creditId);
    }
}
