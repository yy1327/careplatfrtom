import request from '@/utils/request'

// 查询评论信息列表
export function listCommentinfo(query) {
  return request({
    url: '/activity/commentinfo/list',
    method: 'get',
    params: query
  })
}

// 查询评论信息详细
export function getCommentinfo(commentId) {
  return request({
    url: '/activity/commentinfo/' + commentId,
    method: 'get'
  })
}

// 新增评论信息
export function addCommentinfo(data) {
  return request({
    url: '/activity/commentinfo',
    method: 'post',
    data: data
  })
}

// 修改评论信息
export function updateCommentinfo(data) {
  return request({
    url: '/activity/commentinfo',
    method: 'put',
    data: data
  })
}

// 删除评论信息
export function delCommentinfo(commentId) {
  return request({
    url: '/activity/commentinfo/' + commentId,
    method: 'delete'
  })
}
