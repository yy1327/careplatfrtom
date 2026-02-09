package com.careplatform.platform.activity.controller;

import java.util.List;
import javax.servlet.http.HttpServletResponse;
import org.springframework.security.access.prepost.PreAuthorize;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;
import com.careplatform.common.annotation.Log;
import com.careplatform.common.core.controller.BaseController;
import com.careplatform.common.core.domain.AjaxResult;
import com.careplatform.common.core.domain.entity.SysUser;
import com.careplatform.common.core.page.TableDataInfo;
import com.careplatform.common.enums.BusinessType;
import com.careplatform.common.utils.poi.ExcelUtil;
import com.careplatform.platform.activity.domain.SysActivityComment;
import com.careplatform.platform.activity.domain.SysActivityEnroll;
import com.careplatform.platform.activity.service.ISysActivityCommentService;
import com.careplatform.platform.activity.service.ISysActivityEnrollService;
import com.careplatform.system.service.ISysUserService;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.security.access.prepost.PreAuthorize;
import org.springframework.web.bind.annotation.*;

import javax.servlet.http.HttpServletResponse;
import java.util.List;

/**
 * 评论信息Controller
 * 
 * @author torpedo
 * @date 2025-12-27
 */
@RestController
@RequestMapping("/activity/commentinfo")
public class SysActivityCommentController extends BaseController
{
    private static final Logger logger = LoggerFactory.getLogger(SysActivityCommentController.class);
    
    @Autowired
    private ISysActivityCommentService sysActivityCommentService;
    
    @Autowired
    private ISysActivityEnrollService sysActivityEnrollService;
    
    @Autowired
    private ISysUserService sysUserService;

    /**
     * 查询评论信息列表
     */
    @PreAuthorize("@ss.hasPermi('activity:commentinfo:list')")
    @GetMapping("/list")
    public TableDataInfo list(SysActivityComment sysActivityComment)
    {
        logger.debug("=== 查询评论列表开始 ===");
        logger.debug("查询条件: {}", sysActivityComment);
        
        startPage();
        List<SysActivityComment> list = sysActivityCommentService.selectSysActivityCommentList(sysActivityComment);
        
        logger.debug("从数据库获取的评论数量: {}", list.size());
        
        // 为每个评论设置真实用户名
        for (SysActivityComment comment : list) {
            logger.debug("原始评论信息: {}", comment);
            logger.debug("评论ID: {}, 用户ID: {}, 原始用户名: {}, 评论时间: {}", 
                        comment.getCommentId(), comment.getUserId(), comment.getUserName(), comment.getCommentTime());
            
            if (comment.getUserId() != null) {
                SysUser user = sysUserService.selectUserById(comment.getUserId());
                logger.debug("查询到的用户信息: {}", user);
                
                if (user != null) {
                    String nickName = user.getNickName();
                    String userName = user.getUserName();
                    logger.debug("用户昵称: {}, 用户名: {}", nickName, userName);
                    
                    String finalUserName = nickName != null && !nickName.isEmpty() ? nickName : userName;
                    comment.setUserName(finalUserName);
                    logger.debug("设置评论用户名为: {}", finalUserName);
                } else {
                    comment.setUserName("用户" + comment.getUserId());
                    logger.debug("用户不存在，使用默认用户名: 用户{}", comment.getUserId());
                }
            } else {
                comment.setUserName("匿名用户");
                logger.debug("用户ID为空，使用默认用户名: 匿名用户");
            }
            
            logger.debug("处理后的评论信息: {}", comment);
        }
        
        logger.debug("=== 查询评论列表结束 ===");
        return getDataTable(list);
    }

    /**
     * 导出评论信息列表
     */
    @PreAuthorize("@ss.hasPermi('activity:commentinfo:export')")
    @Log(title = "评论信息", businessType = BusinessType.EXPORT)
    @PostMapping("/export")
    public void export(HttpServletResponse response, SysActivityComment sysActivityComment)
    {
        List<SysActivityComment> list = sysActivityCommentService.selectSysActivityCommentList(sysActivityComment);
        ExcelUtil<SysActivityComment> util = new ExcelUtil<SysActivityComment>(SysActivityComment.class);
        util.exportExcel(response, list, "评论信息数据");
    }

    /**
     * 获取评论信息详细信息
     */
    @PreAuthorize("@ss.hasPermi('activity:commentinfo:query')")
    @GetMapping(value = "/{commentId}")
    public AjaxResult getInfo(@PathVariable("commentId") Long commentId)
    {
        return success(sysActivityCommentService.selectSysActivityCommentByCommentId(commentId));
    }

    /**
     * 新增评论信息
     */
    @PreAuthorize("@ss.hasPermi('activity:commentinfo:add')")
    @Log(title = "评论信息", businessType = BusinessType.INSERT)
    @PostMapping
    public AjaxResult add(@RequestBody SysActivityComment sysActivityComment)
    {
        logger.debug("开始添加评论，活动ID：{}", sysActivityComment.getActivityId());
        
        // 获取当前登录用户ID
        Long currentUserId = getUserId();
        logger.debug("当前登录用户ID：{}", currentUserId);
        
        // 验证当前用户是否已报名该活动
        SysActivityEnroll enroll = new SysActivityEnroll();
        enroll.setActivityId(sysActivityComment.getActivityId());
        enroll.setUserId(currentUserId);
        
        logger.debug("查询用户报名记录，活动ID：{}, 用户ID：{}", sysActivityComment.getActivityId(), currentUserId);
        List<SysActivityEnroll> enrollList = sysActivityEnrollService.selectSysActivityEnrollList(enroll);
        
        if (enrollList == null || enrollList.isEmpty()) {
            logger.debug("用户未报名该活动，无法评论，活动ID：{}, 用户ID：{}", sysActivityComment.getActivityId(), currentUserId);
            return AjaxResult.error("只有报名了活动的用户才能评论");
        }
        
        logger.debug("用户已报名该活动，可以评论，活动ID：{}, 用户ID：{}", sysActivityComment.getActivityId(), currentUserId);
        int result = sysActivityCommentService.insertSysActivityComment(sysActivityComment);
        logger.debug("评论添加成功，结果：{}, 活动ID：{}, 用户ID：{}", result, sysActivityComment.getActivityId(), currentUserId);
        
        return toAjax(result);
    }

    /**
     * 修改评论信息
     */
    @PreAuthorize("@ss.hasPermi('activity:commentinfo:edit')")
    @Log(title = "评论信息", businessType = BusinessType.UPDATE)
    @PutMapping
    public AjaxResult edit(@RequestBody SysActivityComment sysActivityComment)
    {
        return toAjax(sysActivityCommentService.updateSysActivityComment(sysActivityComment));
    }

    /**
     * 删除评论信息
     */
    @PreAuthorize("@ss.hasPermi('activity:commentinfo:remove')")
    @Log(title = "评论信息", businessType = BusinessType.DELETE)
	@DeleteMapping("/{commentIds}")
    public AjaxResult remove(@PathVariable Long[] commentIds)
    {
        logger.debug("开始删除评论，评论ID数量：{}", commentIds.length);
        
        // 验证每个评论是否属于当前用户
        for (Long commentId : commentIds) {
            SysActivityComment comment = sysActivityCommentService.selectSysActivityCommentByCommentId(commentId);
            if (comment == null) {
                logger.debug("评论不存在，评论ID：{}", commentId);
                return AjaxResult.error("评论不存在");
            }
        }
        
        logger.debug("权限验证通过，开始删除评论");
        return toAjax(sysActivityCommentService.deleteSysActivityCommentByCommentIds(commentIds));
    }
}
