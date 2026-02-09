import request from "@/utils/request";

// 活动学分结算
export function awardActivityCredit(activityId) {
  return request({
    url: `/activity/credit/award/${activityId}`,
    method: "post",
  });
}
