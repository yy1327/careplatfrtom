package com.careplatform.framework.web.service;

import com.careplatform.platform.student.domain.SysStudent;
import com.careplatform.platform.student.service.ISysStudentService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Component;
import com.careplatform.common.constant.CacheConstants;
import com.careplatform.common.constant.Constants;
import com.careplatform.common.constant.UserConstants;
import com.careplatform.common.core.domain.entity.SysUser;
import com.careplatform.common.core.domain.model.RegisterBody;
import com.careplatform.common.core.redis.RedisCache;
import com.careplatform.common.exception.user.CaptchaException;
import com.careplatform.common.exception.user.CaptchaExpireException;
import com.careplatform.common.utils.DateUtils;
import com.careplatform.common.utils.MessageUtils;
import com.careplatform.common.utils.SecurityUtils;
import com.careplatform.common.utils.StringUtils;
import com.careplatform.framework.manager.AsyncManager;
import com.careplatform.framework.manager.factory.AsyncFactory;
import com.careplatform.system.service.ISysConfigService;
import com.careplatform.system.service.ISysUserService;
import org.springframework.transaction.annotation.Transactional;

/**
 * 注册校验方法
 * 
 * @author ruoyi
 */
@Component
public class SysRegisterService
{
    @Autowired
    private ISysUserService userService;

    @Autowired
    private ISysConfigService configService;

    @Autowired
    private RedisCache redisCache;
    @Autowired
    private ISysStudentService sysStudentService;

    /**
     * 注册
     */
    @Transactional
    public String register(RegisterBody registerBody)
    {
        String msg = "", username = registerBody.getUsername(), password = registerBody.getPassword();
        SysUser sysUser = new SysUser();
        sysUser.setUserName(username);

        // 验证码开关
        boolean captchaEnabled = configService.selectCaptchaEnabled();
        if (captchaEnabled)
        {
            validateCaptcha(username, registerBody.getCode(), registerBody.getUuid());
        }

        if (StringUtils.isEmpty(username))
        {
            msg = "用户名不能为空";
        }
        else if (StringUtils.isEmpty(password))
        {
            msg = "用户密码不能为空";
        }
        else if (username.length() < UserConstants.USERNAME_MIN_LENGTH
                || username.length() > UserConstants.USERNAME_MAX_LENGTH)
        {
            msg = "账户长度必须在2到20个字符之间";
        }
        else if (password.length() < UserConstants.PASSWORD_MIN_LENGTH
                || password.length() > UserConstants.PASSWORD_MAX_LENGTH)
        {
            msg = "密码长度必须在5到20个字符之间";
        }
        else if (!userService.checkUserNameUnique(sysUser))
        {
            msg = "保存用户'" + username + "'失败，注册账号已存在";
        }
        else
        {
            sysUser.setNickName(username);
            sysUser.setPwdUpdateDate(DateUtils.getNowDate());
            sysUser.setPassword(SecurityUtils.encryptPassword(password));
            boolean regFlag = userService.registerUser(sysUser);
            SysUser sysUser1 = userService.selectUserByUserName(sysUser.getUserName());
            Long userId = sysUser1.getUserId();
            SysStudent sysStudent = new SysStudent();
            sysStudent.setUserId(userId);
            sysStudent.setStudentNo(registerBody.getStudentNo());
            sysStudent.setCollege(registerBody.getCollege());
            sysStudent.setMajor(registerBody.getMajor());
            sysStudent.setGrade(registerBody.getGrade());
            sysStudent.setClassName(registerBody.getClassName());
            sysStudentService.insertSysStudent(sysStudent);
            if (!regFlag)
            {
                msg = "注册失败,请联系系统管理人员";
            }
            else
            {
                AsyncManager.me().execute(AsyncFactory.recordLogininfor(username, Constants.REGISTER, MessageUtils.message("user.register.success")));
            }
        }
        return msg;
    }

    /**
     * 校验验证码
     * 
     * @param username 用户名
     * @param code 验证码
     * @param uuid 唯一标识
     * @return 结果
     */
    public void validateCaptcha(String username, String code, String uuid)
    {
        String verifyKey = CacheConstants.CAPTCHA_CODE_KEY + StringUtils.nvl(uuid, "");
        String captcha = redisCache.getCacheObject(verifyKey);
        redisCache.deleteObject(verifyKey);
        if (captcha == null)
        {
            throw new CaptchaExpireException();
        }
        if (!code.equalsIgnoreCase(captcha))
        {
            throw new CaptchaException();
        }
    }
}
