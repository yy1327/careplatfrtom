package com.careplatform.platform.activity.mapper;

import java.util.List;
import com.careplatform.platform.activity.domain.SysActivityComment;

/**
 * 评论信息Mapper接口
 * 
 * @author torpedo
 * @date 2025-12-27
 */
public interface SysActivityCommentMapper 
{
    /**
     * 查询评论信息
     * 
     * @param commentId 评论信息主键
     * @return 评论信息
     */
    public SysActivityComment selectSysActivityCommentByCommentId(Long commentId);

    /**
     * 查询评论信息列表
     * 
     * @param sysActivityComment 评论信息
     * @return 评论信息集合
     */
    public List<SysActivityComment> selectSysActivityCommentList(SysActivityComment sysActivityComment);

    /**
     * 新增评论信息
     * 
     * @param sysActivityComment 评论信息
     * @return 结果
     */
    public int insertSysActivityComment(SysActivityComment sysActivityComment);

    /**
     * 修改评论信息
     * 
     * @param sysActivityComment 评论信息
     * @return 结果
     */
    public int updateSysActivityComment(SysActivityComment sysActivityComment);

    /**
     * 删除评论信息
     * 
     * @param commentId 评论信息主键
     * @return 结果
     */
    public int deleteSysActivityCommentByCommentId(Long commentId);

    /**
     * 批量删除评论信息
     * 
     * @param commentIds 需要删除的数据主键集合
     * @return 结果
     */
    public int deleteSysActivityCommentByCommentIds(Long[] commentIds);
}
