package com.careplatform.platform.activity.service.impl;

import java.util.List;
import java.util.Map;
import java.util.stream.Collectors;

import com.careplatform.common.exception.ServiceException;
import com.careplatform.platform.activity.domain.SysActivity;
import com.careplatform.platform.activity.domain.SysActivityEnroll;
import com.careplatform.platform.activity.domain.vo.SelectActivityEnrollStatusVO;
import com.careplatform.platform.activity.domain.vo.SysCancelEnroll;
import com.careplatform.platform.activity.mapper.SysActivityEnrollMapper;
import com.careplatform.platform.activity.mapper.SysActivityMapper;
import com.careplatform.platform.encode.QRCodeTest;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.stereotype.Service;
import com.careplatform.platform.activity.service.ISysActivityEnrollService;
import org.springframework.transaction.annotation.Transactional;


/**
 * 报名信息Service业务层处理
 * 
 * @author torpedo
 * @date 2025-12-28
 */
@Service
public class SysActivityEnrollServiceImpl implements ISysActivityEnrollService 
{
    @Autowired
    private SysActivityEnrollMapper sysActivityEnrollMapper;
    @Autowired
    private SysActivityMapper sysActivityMapper;

    // 从配置文件读取RuoYi的上传根路径（D:/ruoyi/uploadPath）
    @Value("${ruoyi.profile}")
    private String uploadRootPath;

    /**
     * 查询报名信息
     * 
     * @param enrollId 报名信息主键
     * @return 报名信息
     */
    @Override
    public SysActivityEnroll selectSysActivityEnrollByEnrollId(Long enrollId)
    {
        return sysActivityEnrollMapper.selectSysActivityEnrollByEnrollId(enrollId);
    }

    /**
     * 查询报名信息列表
     * 
     * @param sysActivityEnroll 报名信息
     * @return 报名信息
     */
    @Override
    public List<SysActivityEnroll> selectSysActivityEnrollList(SysActivityEnroll sysActivityEnroll)
    {
        return sysActivityEnrollMapper.selectSysActivityEnrollList(sysActivityEnroll);
    }

    /**
     * 新增报名信息
     * 
     * @param sysActivityEnroll 报名信息
     * @return 结果
     */
    @Override
    @Transactional(rollbackFor = Exception.class)
    public int insertSysActivityEnroll(SysActivityEnroll sysActivityEnroll)
    {
        Long activityId = sysActivityEnroll.getActivityId();
        Long userId = sysActivityEnroll.getUserId();

        // 校验活动是否存在
        SysActivity sysActivity = sysActivityMapper.selectSysActivityByActivityId(activityId);
        if (sysActivity == null) {
            throw new ServiceException("活动不存在或已被删除", 500);
        }

        // 校验活动状态 0未开始 1报名中 2进行中 3已结束 4已取消 5未审核 6审核未通过
        if (!sysActivity.getStatus().equals("1")) {
            throw new ServiceException("当前不在报名阶段，无法报名", 500);
        }

        // 校验是否已经报名
        int count = sysActivityEnrollMapper.selectEnrollCount(activityId, userId);
        if (count > 0) {
            throw new ServiceException("您已报名该活动，请勿重复报名", 500);
        }

        // 校验活动是否已满
        if (sysActivity.getEnrolledCount() >= sysActivity.getMaxPeople()) {
            throw new ServiceException("活动已满，无法报名", 500);
        }

        // 插入报名信息
        int rows = sysActivityEnrollMapper.insertSysActivityEnroll(sysActivityEnroll);

        // 更新报名人数
        int result = sysActivityMapper.increaseEnrolledCount(activityId);
        // return sysActivityEnrollMapper.insertSysActivityEnroll(sysActivityEnroll);
        return rows;
    }

    /**
     * 修改报名信息
     * 
     * @param sysActivityEnroll 报名信息
     * @return 结果
     */
    @Override
    public int updateSysActivityEnroll(SysActivityEnroll sysActivityEnroll)
    {
        return sysActivityEnrollMapper.updateSysActivityEnroll(sysActivityEnroll);
    }

    /**
     * 批量删除报名信息
     * 
     * @param enrollIds 需要删除的报名信息主键
     * @return 结果
     */
    @Override
    @Transactional
    public int deleteSysActivityEnrollByEnrollIds(Long[] enrollIds) {

        if (enrollIds == null || enrollIds.length == 0) {
            throw new ServiceException("参数错误", 500);
        }

        // 查询报名记录 + 活动状态
        List<SysCancelEnroll> enrollList =
                sysActivityEnrollMapper.selectEnrollWithActivityByIds(enrollIds);

        if (enrollList.isEmpty()) {
            throw new ServiceException("未报名无需取消", 500);
        }

        // 过滤：只允许“报名中”的活动
        List<SysCancelEnroll> canDeleteList = enrollList.stream()
                .filter(e -> {
                    // 示例：status = 1 表示报名中
                    return "1".equals(e.getStatus());
                })
                .collect(Collectors.toList());

        if (canDeleteList.isEmpty()) {
            throw new ServiceException("当前阶段无法取消报名", 500);
        }

        // 提取可删除的 enrollId
        List<Long> canDeleteEnrollIds = canDeleteList.stream()
                .map(SysCancelEnroll::getEnrollId)
                .collect(Collectors.toList());

        // 按 activityId 分组，统计每个活动删除了多少人
        Map<Long, Long> activityCountMap = canDeleteList.stream()
                .collect(Collectors.groupingBy(
                        SysCancelEnroll::getActivityId,
                        Collectors.counting()
                ));

        // 删除报名记录
        int deleteCount = sysActivityEnrollMapper.deleteSysActivityEnrollByEnrollIds(
                canDeleteEnrollIds.toArray(new Long[0])
        );

        // 更新活动报名人数
        activityCountMap.forEach((activityId, count) -> {
            sysActivityEnrollMapper.decreaseEnrolledCount(activityId, count.intValue());
        });

        return deleteCount;
    }


    /**
     * 删除报名信息信息
     * 
     * @param enrollId 报名信息主键
     * @return 结果
     */
    @Override
    @Transactional(rollbackFor = Exception.class)
    public int deleteSysActivityEnrollByEnrollId(Long enrollId)
    {
        int result = sysActivityMapper.decreaseEnrolledCount(enrollId);

        int rows;
        rows = sysActivityEnrollMapper.deleteSysActivityEnrollByEnrollId(enrollId);
        // return sysActivityEnrollMapper.deleteSysActivityEnrollByEnrollId(enrollId);
        return rows;
    }

    /**
     * 签到
     *
     * @param enrollId 报名记录ID
     * @return 签到结果
     */
    @Override
    public int signEnroll(Long enrollId)
    {
        // 查询报名记录
        SysActivityEnroll enroll = sysActivityEnrollMapper
                .selectSysActivityEnrollByEnrollId(enrollId);

        if (enroll == null)
        {
            throw new ServiceException("报名记录不存在");
        }

        // 查询活动
        SysActivity activity = sysActivityMapper
                .selectSysActivityByActivityId(enroll.getActivityId());

        if (activity == null)
        {
            throw new ServiceException("活动不存在");
        }

        // 校验活动状态（必须进行中）
        if (!"2".equals(activity.getStatus()))
        {
            throw new ServiceException("当前活动不在进行中，无法签到");
        }

        // 执行签到
        int rows = sysActivityEnrollMapper.signEnroll(enrollId);
        if (rows == 0)
        {
            throw new ServiceException("签到失败，请勿重复操作");
        }

        return rows;
    }

    /**
     * 取消签到
     *
     * @param enrollId 报名记录ID
     * @return 取消签到结果
     */
    @Override
    public int unsignEnroll(Long enrollId)
    {
        // 查询报名记录
        SysActivityEnroll enroll = sysActivityEnrollMapper
                .selectSysActivityEnrollByEnrollId(enrollId);

        if (enroll == null)
        {
            throw new ServiceException("报名记录不存在");
        }

        // 查询活动
        SysActivity activity = sysActivityMapper
                .selectSysActivityByActivityId(enroll.getActivityId());

        if (activity == null)
        {
            throw new ServiceException("活动不存在");
        }

        // 校验活动状态（必须进行中）
        if (!"2".equals(activity.getStatus()))
        {
            throw new ServiceException("当前活动不在进行中，无法签到");
        }

        //  执行签到
        int rows = sysActivityEnrollMapper.unSignEnroll(enrollId);
        if (rows == 0)
        {
            throw new ServiceException("签到失败，请勿重复操作");
        }

        return rows;
    }

    @Override
    public List<SelectActivityEnrollStatusVO> selectActivityEnrollStatus(Integer activityId) {
        return sysActivityEnrollMapper.selectActivityEnrollStatus(activityId);
    }

    @Override
    public void scansignEnroll(Long enrollId){
        System.out.println("scansignEnroll: Step 1 - Received enrollId: " + enrollId);

        // 1. 查询报名记录
        System.out.println("scansignEnroll: Step 2 - Querying enroll record...");
        SysActivityEnroll enroll = sysActivityEnrollMapper.selectSysActivityEnrollByEnrollId(enrollId);
        System.out.println("scansignEnroll: Step 3 - Enroll record: " + enroll);
        if (enroll == null) {
            System.out.println("scansignEnroll: ERROR - Enroll record not found for enrollId: " + enrollId);
            throw new ServiceException("报名记录不存在");
        }

        // 2. 校验是否已签到
        System.out.println("scansignEnroll: Step 4 - Checking if already signed...");
        if (enroll.getParticipationStatus() != null && enroll.getParticipationStatus() == 1) {
            System.out.println("scansignEnroll: ERROR - Already signed for enrollId: " + enrollId);
            throw new ServiceException("该用户已签到");
        }

        // 3. 查询活动
        System.out.println("scansignEnroll: Step 5 - Querying activity...");
        SysActivity activity = sysActivityMapper.selectSysActivityByActivityId(enroll.getActivityId());
        System.out.println("scansignEnroll: Step 6 - Activity: " + activity);
        if (activity == null) {
            System.out.println("scansignEnroll: ERROR - Activity not found for activityId: " + enroll.getActivityId());
            throw new ServiceException("活动不存在");
        }

        // 4. 校验活动状态（必须进行中）
        System.out.println("scansignEnroll: Step 7 - Checking activity status...");
        if (!"2".equals(activity.getStatus())) {
            System.out.println("scansignEnroll: ERROR - Activity not in progress for activityId: " + enroll.getActivityId() + ", status: " + activity.getStatus());
            throw new ServiceException("当前活动不在进行中，无法签到");
        }

        // 5. 执行签到
        System.out.println("scansignEnroll: Step 8 - Executing sign...");
        int rows = sysActivityEnrollMapper.signEnroll(enrollId);
        System.out.println("scansignEnroll: Step 9 - Sign result: " + rows);
        if (rows == 0) {
            System.out.println("scansignEnroll: ERROR - Sign failed for enrollId: " + enrollId);
            throw new ServiceException("签到失败，请勿重复操作");
        }

        // 6. 生成二维码
        System.out.println("scansignEnroll: Step 10 - Generating QR code...");
        System.out.println("scansignEnroll: Step 10.1 - uploadRootPath: " + uploadRootPath);
        try {
            System.out.println("scansignEnroll: Step 11 - Calling QRCodeTest.testWebsiteQRCode()...");
            QRCodeTest.testWebsiteQRCode(uploadRootPath);
            System.out.println("scansignEnroll: Step 12 - QR code generated successfully!");
        } catch (Exception e) {
            // 打印详细的异常信息到日志
            System.err.println("二维码生成异常详情：");
            e.printStackTrace();
            // 构建更有用的错误信息
            String errorMsg = "二维码生成失败：";
            if (e.getMessage() != null) {
                errorMsg += e.getMessage();
            } else if (e.getCause() != null && e.getCause().getMessage() != null) {
                errorMsg += e.getCause().getMessage();
            } else {
                errorMsg += e.getClass().getName();
            }
            System.out.println("scansignEnroll: ERROR - " + errorMsg);
            throw new RuntimeException(errorMsg);
        }
        System.out.println("scansignEnroll: Step 13 - Method completed successfully!");
    }
}
