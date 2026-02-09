import request from "@/utils/request";

// 查询活动列表
export function listActivitylist(query) {
  return request({
    url: "/activitycenter/activitylist/list",
    method: "get",
    params: query,
  });
}

// 查询活动信息详细
export function getActivityDetailInfo(activityId) {
  return request({
    url: "/activitycenter/activitylist/" + activityId,
    method: "get",
  });
}

// 查询某用户的活动列表
export function listUserActivities(query) {
  return request({
    url: "/activitycenter/myenroll/list/",
    method: "get",
    params: query,
  });
}

// 发布活动
export function publishActivity(data) {
  return request({
    url: "/activitycenter/activitylist/publish",
    method: "post",
    data: data,
  });
}
