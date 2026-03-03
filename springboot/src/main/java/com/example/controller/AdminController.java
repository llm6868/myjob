package com.example.controller;

import com.example.common.Result;
import com.example.pojo.Account;
import com.example.pojo.Admin;
import com.example.pojo.LoginResponse;
import com.example.service.AdminService;
import com.example.util.ThreadLocalUtil;
import com.github.pagehelper.PageInfo;
import jakarta.annotation.Resource;
import org.springframework.web.bind.annotation.*;

import java.util.List;
import java.util.Map;

@RestController
@RequestMapping("/admin")
public class AdminController {
    @Resource
    private AdminService adminService;

    /**
     * 登录
     * @param admin
     * @return
     */
    @PostMapping("/login")
    public Result login(@RequestBody Admin admin) {
        LoginResponse loginResponse = adminService.login(admin);
        return Result.success(loginResponse);
    }

    @PostMapping("/register")
    public Result register(@RequestBody Admin admin) {
        adminService.register(admin);
        return Result.success();
    }

    /**
     * 登录测试，打印当前登录用户
     */
    @GetMapping("/userInfo")
    public Result userInfo() {
        Map<String,Object> map = ThreadLocalUtil.get();
        String username = (String) map.get("username");
        Admin admin = adminService.selectByUsername(username);
        return Result.success(admin);
    }

    /**
     * 修改密码
     * @param account
     * @param token
     * @return
     */
    @PutMapping("/updatePassword")
    public Result updatePassword(@RequestBody Account account, @RequestHeader("Authorization") String token) {
        adminService.updatePassword(account,token);
        return Result.success(account);
    }

    /**
     * 添加用户
     * @param admin
     * @return
     */
    @PostMapping("/add")
    public Result add(@RequestBody Admin admin) {
            adminService.add(admin);
            return Result.success();
    }

    /**
     * 修改用户
     * @param admin
     * @return
     */
    @PutMapping("/update")
    public Result updateById(@RequestBody Admin admin) {
        adminService.updateById(admin);
        return Result.success();
    }

    /**
     * 删除用户
     * @return
     */
    @DeleteMapping("/delete")
    public Result deleteById(@RequestParam Integer id) {
        adminService.deleteById(id);
        return Result.success();
    }

    /**
     * 批量删除用户
     * @return
     */
    @DeleteMapping("/deleteBatch")
    public Result deleteBatch(@RequestBody List<Integer> ids) {
        adminService.deleteBatch(ids);
        return Result.success();
    }



    /**@PathVariable的查询方式/selectById/1(/..)
     * 根据id查询用户
     * @return
     */
    @GetMapping("/selectById/{id}")
    public Result selectById(@PathVariable Integer id) {
        Admin admin = adminService.selectById(id);
        return Result.success(admin);
    }

    /**
     * 查询所有用户
     *
     * @return
     */
    @GetMapping("/selectAll")
    public Result selectAll(Admin admin) {
        List<Admin> list = adminService.selectAll(admin);
        return Result.success(list);
    }

    /**@RequestParam的查询方式/selectPage?pageNum=1(&...=...)
     * @RequestParam(defaultValue = "1")默认值为1
     *@RequestParam(required = false)不是必须要传参
     * 分页查询
     */
    @GetMapping("/SelectPage")
    public Result selectPage(Admin admin,@RequestParam(defaultValue = "1") Integer pageNum,
                             @RequestParam(defaultValue = "5") Integer pageSize) {
        PageInfo<Admin> pageInfo= adminService.selectPage(admin,pageNum,pageSize);
        return Result.success(pageInfo);
    }

}
