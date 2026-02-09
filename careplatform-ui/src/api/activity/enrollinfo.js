import request from "@/utils/request";

// 查询报名信息列表
export function listEnrollinfo(query) {
  return request({
    url: "/activity/enrollinfo/list",
    method: "get",
    params: query,
  });
}

// 查询报名信息详细
export function getEnrollinfo(enrollId) {
  return request({
    url: "/activity/enrollinfo/" + enrollId,
    method: "get",
  });
}

// 新增报名信息
export function addEnrollinfo(data) {
  return request({
    url: "/activity/enrollinfo",
    method: "post",
    data: data,
  });
}

// 修改报名信息
export function updateEnrollinfo(data) {
  return request({
    url: "/activity/enrollinfo",
    method: "put",
    data: data,
  });
}

// 删除报名信息
export function delEnrollinfo(enrollId) {
  return request({
    url: "/activity/enrollinfo/" + enrollId,
    method: "delete",
  });
}

// 查询某活动的报名及签到状态列表
export function selectActivityEnrollStatus(query) {
  return request({
    url: "/activity/enrollinfo/selectActivityEnrollStatus",
    method: "get",
    params: query,
  });
}
