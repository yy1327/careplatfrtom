package com.careplatform.platform.task;

import com.careplatform.platform.activity.domain.SysActivity;
import com.careplatform.platform.activity.domain.vo.SysActivityVO;
import com.careplatform.platform.activity.mapper.SysActivityMapper;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Component;
import org.springframework.transaction.annotation.Transactional;

import java.time.LocalDateTime;
import java.time.ZoneId;
import java.util.List;

@Component("activityStatusTask")
public class ActivityStatusTask {

    @Autowired
    private SysActivityMapper activityMapper;

    /**
     * 定时扫描所有活动，根据报名时间和活动时间更新状态
     * 推荐每分钟执行一次
     */
    @Transactional
    public void updateActivityStatuses() {
        LocalDateTime now = LocalDateTime.now();

        List<SysActivityVO> activities = activityMapper.selectSysActivityList(null);

        for (SysActivityVO activity : activities) {
            String oldStatus = activity.getStatus();
            String newStatus = determineStatus(activity, now);

            if (!oldStatus.equals(newStatus)) {
                activity.setStatus(newStatus);
                activityMapper.updateSysActivity(activity);
                System.out.println("活动 " + activity.getActivityName() + " 状态从 " + oldStatus + " 更新为 " + newStatus);
            }
        }
    }

    /**
     * 根据活动属性和当前时间计算新的状态
     */
    private String determineStatus(SysActivity activity, LocalDateTime now) {
        // 如果未审核或审核未通过，不动
        if ("5".equals(activity.getStatus()) || "6".equals(activity.getStatus())) {
            return activity.getStatus();
        }

        // 转换 java.util.Date -> LocalDateTime
        LocalDateTime enrollStart = LocalDateTime.ofInstant(activity.getEnrollStart().toInstant(), ZoneId.systemDefault());
        LocalDateTime enrollEnd = LocalDateTime.ofInstant(activity.getEnrollEnd().toInstant(), ZoneId.systemDefault());
        LocalDateTime activityTime = LocalDateTime.ofInstant(activity.getActivityTime().toInstant(), ZoneId.systemDefault());

        switch (activity.getStatus()) {
            case "0": // 未开始
                if (now.isAfter(enrollStart) && now.isBefore(enrollEnd)) {
                    return "1"; // 报名中
                }
                if (now.isAfter(activityTime)) {
                    return "3"; // 已结束
                }
                break;
            case "1": // 报名中
                if (now.isAfter(enrollEnd) && now.isBefore(activityTime)) {
                    return "0"; // 回到未开始
                }
                if (now.isAfter(activityTime) || now.isEqual(activityTime)) {
                    return "2"; // 进行中
                }
                break;
            case "2": // 进行中
//                if (now.isAfter(activityTime)) {
//                    return "3"; // 已结束
//                }
                break;
            case "3": // 已结束
            case "4": // 已取消
            default:
                return activity.getStatus();
        }
        return activity.getStatus();
    }


    /**
     * 扫描即将结束报名的活动，发提醒（可选）
     */
//    public void notifyEnrollEndingSoon() {
//        LocalDateTime now = LocalDateTime.now();
//        LocalDateTime inOneHour = now.plusHours(1);
//
//        List<SysActivity> activities = activityMapper.selectByEnrollEndBetween(now, inOneHour);
//
//        for (SysActivity activity : activities) {
//            System.out.println("提醒：活动 " + activity.getActivityName() + " 报名即将结束");
//            // 这里可以加发邮件/消息逻辑
//        }
//    }

    /**
     * 扫描即将开始的活动，发提醒（可选）
     */
//    public void notifyActivityStartingSoon() {
//        LocalDateTime now = LocalDateTime.now();
//        LocalDateTime inOneHour = now.plusHours(1);
//
//        List<SysActivity> activities = activityMapper.selectByActivityTimeBetween(now, inOneHour);
//
//        for (SysActivity activity : activities) {
//            System.out.println("提醒：活动 " + activity.getActivityName() + " 即将开始");
//            // 这里可以加发邮件/消息逻辑
//        }
//    }
}