import request from "@/utils/request";
export function auditActivity(data) {
  return request({
    url: "/activity/activityinfo/audit",
    method: "post",
    data,
  });
}
