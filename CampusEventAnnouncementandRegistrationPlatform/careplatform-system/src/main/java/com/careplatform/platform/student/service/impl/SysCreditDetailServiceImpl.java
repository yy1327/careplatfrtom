package com.careplatform.platform.student.service.impl;

import java.util.List;
import com.careplatform.common.utils.DateUtils;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import com.careplatform.platform.student.mapper.SysCreditDetailMapper;
import com.careplatform.platform.student.domain.SysCreditDetail;
import com.careplatform.platform.student.service.ISysCreditDetailService;

/**
 * 学分变化明细Service业务层处理
 * 
 * @author torpedo
 * @date 2025-12-27
 */
@Service
public class SysCreditDetailServiceImpl implements ISysCreditDetailService 
{
    @Autowired
    private SysCreditDetailMapper sysCreditDetailMapper;

    /**
     * 查询学分变化明细
     * 
     * @param detailId 学分变化明细主键
     * @return 学分变化明细
     */
    @Override
    public SysCreditDetail selectSysCreditDetailByDetailId(Long detailId)
    {
        return sysCreditDetailMapper.selectSysCreditDetailByDetailId(detailId);
    }

    /**
     * 查询学分变化明细列表
     * 
     * @param sysCreditDetail 学分变化明细
     * @return 学分变化明细
     */
    @Override
    public List<SysCreditDetail> selectSysCreditDetailList(SysCreditDetail sysCreditDetail)
    {
        return sysCreditDetailMapper.selectSysCreditDetailList(sysCreditDetail);
    }

    /**
     * 新增学分变化明细
     * 
     * @param sysCreditDetail 学分变化明细
     * @return 结果
     */
    @Override
    public int insertSysCreditDetail(SysCreditDetail sysCreditDetail)
    {
        sysCreditDetail.setCreateTime(DateUtils.getNowDate());
        return sysCreditDetailMapper.insertSysCreditDetail(sysCreditDetail);
    }

    /**
     * 修改学分变化明细
     * 
     * @param sysCreditDetail 学分变化明细
     * @return 结果
     */
    @Override
    public int updateSysCreditDetail(SysCreditDetail sysCreditDetail)
    {
        return sysCreditDetailMapper.updateSysCreditDetail(sysCreditDetail);
    }

    /**
     * 批量删除学分变化明细
     * 
     * @param detailIds 需要删除的学分变化明细主键
     * @return 结果
     */
    @Override
    public int deleteSysCreditDetailByDetailIds(Long[] detailIds)
    {
        return sysCreditDetailMapper.deleteSysCreditDetailByDetailIds(detailIds);
    }

    /**
     * 删除学分变化明细信息
     * 
     * @param detailId 学分变化明细主键
     * @return 结果
     */
    @Override
    public int deleteSysCreditDetailByDetailId(Long detailId)
    {
        return sysCreditDetailMapper.deleteSysCreditDetailByDetailId(detailId);
    }
}
