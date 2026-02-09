import request from "@/utils/request";

// 查询活动信息列表
export function listActivityinfo(query) {
  return request({
    url: "/activity/activityinfo/list",
    method: "get",
    params: query,
  });
}

// 查询活动信息详细
export function getActivityinfo(activityId) {
  return request({
    url: "/activity/activityinfo/" + activityId,
    method: "get",
  });
}

// 新增活动信息
export function addActivityinfo(data) {
  return request({
    url: "/activity/activityinfo",
    method: "post",
    data: data,
  });
}

// 修改活动信息
export function updateActivityinfo(data) {
  return request({
    url: "/activity/activityinfo",
    method: "put",
    data: data,
  });
}

// 删除活动信息
export function delActivityinfo(activityId) {
  return request({
    url: "/activity/activityinfo/" + activityId,
    method: "delete",
  });
}
