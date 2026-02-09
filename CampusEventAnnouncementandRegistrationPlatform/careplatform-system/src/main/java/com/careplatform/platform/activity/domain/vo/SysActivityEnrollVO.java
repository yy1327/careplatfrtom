package com.careplatform.platform.activity.domain.vo;

import com.careplatform.platform.activity.domain.SysActivity;

public class SysActivityEnrollVO extends SysActivity {
    private Long userId;
    private String nickName;
    private Long enrollId;
    private Long participationStatus;

    public Long getUserId() {
        return userId;
    }

    public void setUserId(Long userId) {
        this.userId = userId;
    }

    public String getNickName() {
        return nickName;
    }

    public void setNickName(String nickName) {
        this.nickName = nickName;
    }

    public Long getEnrollId() {
        return enrollId;
    }

    public void setEnrollId(Long enrollId) {
        this.enrollId = enrollId;
    }

    public Long getParticipationStatus() {
        return participationStatus;
    }

    public void setParticipationStatus(Long participationStatus) {
        this.participationStatus = participationStatus;
    }
}
