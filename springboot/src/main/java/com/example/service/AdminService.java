package com.example.service;

import com.example.pojo.Account;
import com.example.pojo.Admin;
import com.example.pojo.LoginResponse;
import com.github.pagehelper.PageInfo;

import java.util.List;

public interface AdminService {
    /**
     * 查询所有用户
     * @return
     */
    List<Admin> selectAll(Admin admin);

    /**
     * 根据id查询用户
     * @param id
     * @return
     */
    Admin selectById(Integer id);

    /**
     * 分页查询
     * @param pageNum
     * @param pageSize
     * @return
     */
    PageInfo<Admin> selectPage(Admin admin,Integer pageNum, Integer pageSize);

    /**
     * 添加用户
     * @param admin
     */
    void add(Admin admin);

    /**
     * 修改用户
     * @param admin
     */
    void updateById(Admin admin);

    /**
     * 删除
     * @param id
     */
    void deleteById(Integer id);

    /**
     * 批量删除数据
     * @param ids
     */
    void deleteBatch(List<Integer> ids);

    /**
     * 登录
     * @param account
     */
    LoginResponse login(Account account);

    /**
    * 注册
     */
    void register(Admin admin);

    /**
   Postman中测试 修改密码
     */
    void updatePassword(Account account,String token);


    /**
     * 根据账号查询用户
     * @param username
     */
    Admin selectByUsername(String username);
}
