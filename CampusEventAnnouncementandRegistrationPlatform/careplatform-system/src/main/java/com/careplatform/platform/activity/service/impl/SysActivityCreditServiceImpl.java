package com.careplatform.platform.activity.service.impl;

import com.careplatform.platform.activity.domain.SysActivity;
import com.careplatform.platform.activity.domain.SysActivityEnroll;
import com.careplatform.platform.activity.mapper.SysActivityEnrollMapper;
import com.careplatform.platform.activity.mapper.SysActivityMapper;
import com.careplatform.platform.activity.service.ISysActivityCreditService;
import com.careplatform.platform.student.domain.SysCreditDetail;
import com.careplatform.platform.student.mapper.SysCreditDetailMapper;
import com.careplatform.platform.student.mapper.SysStudentCreditMapper;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.Date;
import java.util.List;

@Service
public class SysActivityCreditServiceImpl implements ISysActivityCreditService {

    @Autowired
    private SysActivityMapper activityMapper;

    @Autowired
    private SysActivityEnrollMapper enrollMapper;

    @Autowired
    private SysStudentCreditMapper creditMapper;

    @Autowired
    private SysCreditDetailMapper detailMapper;

    @Transactional
    public void awardCredit(Long activityId) {

        // 1. 查询活动
        SysActivity activity = activityMapper.selectSysActivityByActivityId(activityId);
        if (activity == null || !"3".equals(activity.getStatus())) {
            throw new RuntimeException("活动未结束，不能加分");
        }

        // 2. 查询未加分的报名记录
        List<SysActivityEnroll> enrollList =
                enrollMapper.selectUnAwardedEnrollByActivity(activityId);

        for (SysActivityEnroll enroll : enrollList) {

            Long userId = enroll.getUserId();
            Long status = enroll.getParticipationStatus();

            // 已参与 → 加学分
            if (status == 1) {

                // 2.1 更新学分汇总
                creditMapper.addCredit(
                        userId,
                        activity.getActivityType(),
                        activity.getCreditValue()
                );

                // 2.2 插入学分明细
                SysCreditDetail detail = new SysCreditDetail();
                detail.setUserId(userId);
                detail.setActivityId(activityId);
                detail.setActivityType(activity.getActivityType());
                detail.setCreditValue(activity.getCreditValue());
                detail.setCreateTime(new Date());
                detailMapper.insertSysCreditDetail(detail);
            }

            // 缺席 → 扣信誉积分
            if (status == 2) {
                creditMapper.deductReputation(userId, 2);
            }

            // 3. 标记已加分（无论哪种情况）
            enrollMapper.markEnrollCreditAwarded(enroll.getEnrollId());
        }
        // 4. 活动标记已结算
        activityMapper.setActivityCreditSettled(activityId);
    }
}
