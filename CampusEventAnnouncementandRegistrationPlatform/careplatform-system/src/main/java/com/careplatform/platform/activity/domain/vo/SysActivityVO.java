package com.careplatform.platform.activity.domain.vo;

import com.careplatform.platform.activity.domain.SysActivity;

public class SysActivityVO extends SysActivity {
    private String nickName;

     public String getNickName() {
          return nickName;
     }

      public void setNickName(String nickName) {
          this.nickName = nickName;
     }
}
