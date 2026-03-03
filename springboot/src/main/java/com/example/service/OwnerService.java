package com.example.service;

import com.example.pojo.Account;
import com.example.pojo.Admin;
import com.example.pojo.LoginResponse;
import com.example.pojo.Owner;
import com.github.pagehelper.PageInfo;

import java.util.List;
import java.util.Map;

public interface OwnerService {
    /**
     * 查询所有用户
     * @return
     */
    List<Owner> selectAll(Owner owner);

    /**
     * 根据id查询用户
     * @param id
     * @return
     */
    Owner selectById(Integer id);

    /**
     * 分页查询
     * @param pageNum
     * @param pageSize
     * @return
     */
    PageInfo<Owner> selectPage(Owner owner, Integer pageNum, Integer pageSize);

    /**
     * 添加用户
     * @param owner
     */
    void add(Owner owner);

    /**
     * 修改用户
     * @param owner
     */
    void updateById(Owner owner);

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
    void register(Owner owner);

    /**
     * 修改密码
     * @param account
     */
    void updatePassword(Account account,String token);

    /**
     * 根据账号查询用户
     * @param username
     */
    Owner selectByUsername(String username);


    Map<String, Object> statistcs(Integer ownerId);
}
