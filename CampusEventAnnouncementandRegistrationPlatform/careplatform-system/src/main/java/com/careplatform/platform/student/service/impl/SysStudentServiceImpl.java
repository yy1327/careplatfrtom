package com.careplatform.platform.student.service.impl;

import java.util.List;
import com.careplatform.common.utils.DateUtils;
import com.careplatform.platform.student.domain.SysStudentCredit;
import com.careplatform.platform.student.mapper.SysStudentCreditMapper;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import com.careplatform.platform.student.mapper.SysStudentMapper;
import com.careplatform.platform.student.domain.SysStudent;
import com.careplatform.platform.student.service.ISysStudentService;
import org.springframework.transaction.annotation.Transactional;

/**
 * 学生信息Service业务层处理
 * 
 * @author torpedo
 * @date 2025-12-27
 */
@Service
public class SysStudentServiceImpl implements ISysStudentService 
{
    @Autowired
    private SysStudentMapper sysStudentMapper;
    @Autowired
    private SysStudentCreditMapper sysStudentCreditMapper;

    /**
     * 查询学生信息
     * 
     * @param studentId 学生信息主键
     * @return 学生信息
     */
    @Override
    public SysStudent selectSysStudentByStudentId(Long studentId)
    {
        return sysStudentMapper.selectSysStudentByStudentId(studentId);
    }

    /**
     * 查询学生信息列表
     * 
     * @param sysStudent 学生信息
     * @return 学生信息
     */
    @Override
    public List<SysStudent> selectSysStudentList(SysStudent sysStudent)
    {
        return sysStudentMapper.selectSysStudentList(sysStudent);
    }

    /**
     * 新增学生信息
     * 
     * @param sysStudent 学生信息
     * @return 结果
     */
    @Override
    @Transactional
    public int insertSysStudent(SysStudent sysStudent)
    {
        sysStudent.setCreateTime(DateUtils.getNowDate());
        sysStudentMapper.insertSysStudent(sysStudent);

        SysStudentCredit sysStudentCredit = new SysStudentCredit();
        SysStudent sysStudent1 = sysStudentMapper.selectSysStudentByStudentNo(sysStudent.getStudentNo());

        sysStudentCredit.setUserId(sysStudent1.getUserId());

        return sysStudentCreditMapper.insertSysStudentCredit(sysStudentCredit);
    }

    /**
     * 修改学生信息
     * 
     * @param sysStudent 学生信息
     * @return 结果
     */
    @Override
    public int updateSysStudent(SysStudent sysStudent)
    {
        sysStudent.setUpdateTime(DateUtils.getNowDate());
        return sysStudentMapper.updateSysStudent(sysStudent);
    }

    /**
     * 批量删除学生信息
     * 
     * @param studentIds 需要删除的学生信息主键
     * @return 结果
     */
    @Override
    public int deleteSysStudentByStudentIds(Long[] studentIds)
    {
        return sysStudentMapper.deleteSysStudentByStudentIds(studentIds);
    }

    /**
     * 删除学生信息信息
     * 
     * @param studentId 学生信息主键
     * @return 结果
     */
    @Override
    public int deleteSysStudentByStudentId(Long studentId)
    {
        return sysStudentMapper.deleteSysStudentByStudentId(studentId);
    }
}
