//导入request.js请求工具
import request from "../utils/request.js"

 export const userRegisterService = (RegisterData) => {

   return  request.post("/user/register",RegisterData);

}
