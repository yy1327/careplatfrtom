import request from '@/utils/request'

// 查询学分变化明细列表
export function listCreditdetail(query) {
  return request({
    url: '/student/creditdetail/list',
    method: 'get',
    params: query
  })
}

// 查询学分变化明细详细
export function getCreditdetail(detailId) {
  return request({
    url: '/student/creditdetail/' + detailId,
    method: 'get'
  })
}

// 新增学分变化明细
export function addCreditdetail(data) {
  return request({
    url: '/student/creditdetail',
    method: 'post',
    data: data
  })
}

// 修改学分变化明细
export function updateCreditdetail(data) {
  return request({
    url: '/student/creditdetail',
    method: 'put',
    data: data
  })
}

// 删除学分变化明细
export function delCreditdetail(detailId) {
  return request({
    url: '/student/creditdetail/' + detailId,
    method: 'delete'
  })
}
