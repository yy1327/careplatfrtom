import request from '@/utils/request'

// 查询学生信息列表
export function listStudentinfo(query) {
  return request({
    url: '/student/studentinfo/list',
    method: 'get',
    params: query
  })
}

// 查询学生信息详细
export function getStudentinfo(studentId) {
  return request({
    url: '/student/studentinfo/' + studentId,
    method: 'get'
  })
}

// 新增学生信息
export function addStudentinfo(data) {
  return request({
    url: '/student/studentinfo',
    method: 'post',
    data: data
  })
}

// 修改学生信息
export function updateStudentinfo(data) {
  return request({
    url: '/student/studentinfo',
    method: 'put',
    data: data
  })
}

// 删除学生信息
export function delStudentinfo(studentId) {
  return request({
    url: '/student/studentinfo/' + studentId,
    method: 'delete'
  })
}
