package com.careplatform.platform.activity.domain.vo;

public class SelectActivityEnrollStatusVO {
    private String nickName;
    private String studentNo;
    private Integer participationStatus;
    private Long enrollId;

    public Long getEnrollId() {
        return enrollId;
    }

    public void setEnrollId(Long enrollId) {
        this.enrollId = enrollId;
    }

    public String getNickName() {
        return nickName;
    }

    public void setNickName(String nickName) {
        this.nickName = nickName;
    }

    public String getStudentNo() {
        return studentNo;
    }

    public void setStudentNo(String studentId) {
        this.studentNo = studentId;
    }

    public Integer getParticipationStatus() {
        return participationStatus;
    }

    public void setParticipationStatus(Integer participationStatus) {
        this.participationStatus = participationStatus;
    }
}
