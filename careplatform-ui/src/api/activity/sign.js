import request from "@/utils/request";

// 签到
export function signEnroll(enrollId) {
  return request({
    url: "/activity/enrollinfo/sign/" + enrollId,
    method: "post",
  });
}

export function unSignEnroll(enrollId) {
  return request({
    url: "/activity/enrollinfo/unsign/" + enrollId,
    method: "post",
  });
}

// 二维码签到
export function scansignEnroll(enrollId) {
  return request({
    url: "/activity/enrollinfo/scansign/" + enrollId,
    method: "post",
  });
}