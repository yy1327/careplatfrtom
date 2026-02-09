package com.careplatform.platform.activity.service.impl;

import java.util.List;
import java.util.Date;

import com.careplatform.common.core.domain.entity.SysUser;
import com.careplatform.common.utils.SecurityUtils;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import com.careplatform.platform.activity.mapper.SysActivityCommentMapper;
import com.careplatform.platform.activity.domain.SysActivityComment;
import com.careplatform.platform.activity.service.ISysActivityCommentService;
import com.careplatform.system.service.ISysUserService;

/**
 * 评论信息Service业务层处理
 * 
 * @author torpedo
 * @date 2025-12-27
 */
@Service
public class SysActivityCommentServiceImpl implements ISysActivityCommentService 
{
    @Autowired
    private SysActivityCommentMapper sysActivityCommentMapper;
    
    @Autowired
    private ISysUserService sysUserService;

    /**
     * 查询评论信息
     * 
     * @param commentId 评论信息主键
     * @return 评论信息
     */
    @Override
    public SysActivityComment selectSysActivityCommentByCommentId(Long commentId)
    {
        return sysActivityCommentMapper.selectSysActivityCommentByCommentId(commentId);
    }

    /**
     * 查询评论信息列表
     * 
     * @param sysActivityComment 评论信息
     * @return 评论信息
     */
    @Override
    public List<SysActivityComment> selectSysActivityCommentList(SysActivityComment sysActivityComment)
    {
        System.out.println("=== 查询评论列表开始 ===");
        System.out.println("查询条件: " + sysActivityComment);
        
        List<SysActivityComment> commentList = sysActivityCommentMapper.selectSysActivityCommentList(sysActivityComment);
        System.out.println("查询到的评论数量: " + commentList.size());
        
        // 为每个评论设置真实用户名
        for (SysActivityComment comment : commentList) {
            System.out.println("原始评论信息: " + comment);
            System.out.println("评论ID: " + comment.getCommentId() + ", 用户ID: " + comment.getUserId() + ", 原始用户名: " + comment.getUserName());
            
            if (comment.getUserId() != null) {
                SysUser user = sysUserService.selectUserById(comment.getUserId());
                System.out.println("查询到的用户信息: " + user);
                
                if (user != null) {
                    // 优先使用昵称，否则使用用户名
                    String nickName = user.getNickName();
                    String userName = user.getUserName();
                    System.out.println("用户昵称: " + nickName + ", 用户名: " + userName);
                    
                    if (nickName != null && !nickName.isEmpty()) {
                        comment.setUserName(nickName);
                        System.out.println("使用昵称作为评论用户名: " + nickName);
                    } else {
                        comment.setUserName(userName);
                        System.out.println("使用用户名作为评论用户名: " + userName);
                    }
                } else {
                    comment.setUserName("用户" + comment.getUserId());
                    System.out.println("用户不存在，使用默认用户名: 用户" + comment.getUserId());
                }
            } else {
                comment.setUserName("匿名用户");
                System.out.println("用户ID为空，使用默认用户名: 匿名用户");
            }
            
            System.out.println("处理后的评论信息: " + comment);
        }
        
        System.out.println("=== 查询评论列表结束 ===");
        return commentList;
    }

    /**
     * 新增评论信息
     * 
     * @param sysActivityComment 评论信息
     * @return 结果
     */
    @Override
    public int insertSysActivityComment(SysActivityComment sysActivityComment)
    {
        // 设置评论时间和评论用户ID
        sysActivityComment.setCommentTime(new Date()); // 使用完整的日期时间
        sysActivityComment.setUserId(SecurityUtils.getUserId());
        // 设置默认状态为有效
        if (sysActivityComment.getStatus() == null || sysActivityComment.getStatus().trim().isEmpty()) {
            sysActivityComment.setStatus("1");
        }
        return sysActivityCommentMapper.insertSysActivityComment(sysActivityComment);
    }

    /**
     * 修改评论信息
     * 
     * @param sysActivityComment 评论信息
     * @return 结果
     */
    @Override
    public int updateSysActivityComment(SysActivityComment sysActivityComment)
    {
        return sysActivityCommentMapper.updateSysActivityComment(sysActivityComment);
    }

    /**
     * 批量删除评论信息
     * 
     * @param commentIds 需要删除的评论信息主键
     * @return 结果
     */
    @Override
    public int deleteSysActivityCommentByCommentIds(Long[] commentIds)
    {
        return sysActivityCommentMapper.deleteSysActivityCommentByCommentIds(commentIds);
    }

    /**
     * 删除评论信息信息
     * 
     * @param commentId 评论信息主键
     * @return 结果
     */
    @Override
    public int deleteSysActivityCommentByCommentId(Long commentId)
    {
        return sysActivityCommentMapper.deleteSysActivityCommentByCommentId(commentId);
    }
}
