package com.careplatform.platform.student.service;

import java.util.List;
import com.careplatform.platform.student.domain.SysCreditDetail;

/**
 * 学分变化明细Service接口
 * 
 * @author torpedo
 * @date 2025-12-27
 */
public interface ISysCreditDetailService 
{
    /**
     * 查询学分变化明细
     * 
     * @param detailId 学分变化明细主键
     * @return 学分变化明细
     */
    public SysCreditDetail selectSysCreditDetailByDetailId(Long detailId);

    /**
     * 查询学分变化明细列表
     * 
     * @param sysCreditDetail 学分变化明细
     * @return 学分变化明细集合
     */
    public List<SysCreditDetail> selectSysCreditDetailList(SysCreditDetail sysCreditDetail);

    /**
     * 新增学分变化明细
     * 
     * @param sysCreditDetail 学分变化明细
     * @return 结果
     */
    public int insertSysCreditDetail(SysCreditDetail sysCreditDetail);

    /**
     * 修改学分变化明细
     * 
     * @param sysCreditDetail 学分变化明细
     * @return 结果
     */
    public int updateSysCreditDetail(SysCreditDetail sysCreditDetail);

    /**
     * 批量删除学分变化明细
     * 
     * @param detailIds 需要删除的学分变化明细主键集合
     * @return 结果
     */
    public int deleteSysCreditDetailByDetailIds(Long[] detailIds);

    /**
     * 删除学分变化明细信息
     * 
     * @param detailId 学分变化明细主键
     * @return 结果
     */
    public int deleteSysCreditDetailByDetailId(Long detailId);
}
