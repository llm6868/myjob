import request from '@/utils/request'

// 用户登录
export function userLoginService(data) {
  return request.post('/user/login', data)
}

// 用户注册
export function userRegisterService(data) {
  return request.post('/user/register', data)
}

// 获取用户信息
export function userInfoService() {
  return request.get('/user/userInfo')
}

// 修改密码
export function updatePasswordService(data, token) {
  return request.put('/user/updatePassword', data, {
    headers: {
      'Authorization': token
    }
  })
}
