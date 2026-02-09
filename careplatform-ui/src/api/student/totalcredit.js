import request from '@/utils/request'

// 查询学分汇总列表
export function listTotalcredit(query) {
  return request({
    url: '/student/totalcredit/list',
    method: 'get',
    params: query
  })
}

// 查询学分汇总详细
export function getTotalcredit(creditId) {
  return request({
    url: '/student/totalcredit/' + creditId,
    method: 'get'
  })
}

// 新增学分汇总
export function addTotalcredit(data) {
  return request({
    url: '/student/totalcredit',
    method: 'post',
    data: data
  })
}

// 修改学分汇总
export function updateTotalcredit(data) {
  return request({
    url: '/student/totalcredit',
    method: 'put',
    data: data
  })
}

// 删除学分汇总
export function delTotalcredit(creditId) {
  return request({
    url: '/student/totalcredit/' + creditId,
    method: 'delete'
  })
}
