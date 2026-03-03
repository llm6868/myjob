import request from '@/utils/request'

// 房东登录
export function ownerLoginService(data) {
  return request.post('/owner/login', data)
}

// 房东注册
export function ownerRegisterService(data) {
  return request.post('/owner/register', data)
}

// 获取房东信息
export function ownerInfoService() {
  return request.get('/owner/userInfo')
}

// 修改密码
export function ownerUpdatePasswordService(data, token) {
  return request.put('/owner/updatePassword', data, {
    headers: {
      'Authorization': token
    }
  })
}
