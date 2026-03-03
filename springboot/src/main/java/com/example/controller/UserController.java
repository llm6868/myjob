package com.example.controller;

import com.example.common.Result;
import com.example.pojo.Account;
import com.example.pojo.LoginResponse;
import com.example.pojo.User;
import com.example.service.UserService;
import com.example.util.ThreadLocalUtil;
import com.github.pagehelper.PageInfo;
import jakarta.annotation.Resource;
import org.springframework.web.bind.annotation.*;

import java.util.List;
import java.util.Map;

@RestController
@RequestMapping("/user")
public class UserController {
    @Resource
    private UserService userService;

    /**
     * 修改密码
     * @param account
     * @param token
     * @return
     */
    @PutMapping("/updatePassword")
    public Result updatePassword(@RequestBody Account account, @RequestHeader("Authorization") String token) {
        userService.updatePassword(account,token);
        return Result.success(account);
    }

    /**
     * 登录测试，打印当前登录用户
     */
    @GetMapping("/userInfo")
    public Result userInfo() {
        Map<String,Object> map = ThreadLocalUtil.get();
        String username = (String) map.get("username");
        User user = userService.selectByUsername(username);
        return Result.success(user);
    }

    /**
     * 登录
     * @param user
     * @return
     */
    @PostMapping("/login")
    public Result login(@RequestBody User user) {
       LoginResponse loginResponse = userService.login(user);
        return Result.success(loginResponse);
    }

    @PostMapping("/register")
    public Result register(@RequestBody User user) {
        userService.register(user);
        return Result.success();
    }

    /**
     * 添加用户
     * @param user
     * @return
     */
    @PostMapping("/add")
    public Result add(@RequestBody User user) {
        userService.add(user);
        return Result.success();
    }

    /**
     * 修改用户
     * @param user
     * @return
     */
    @PutMapping("/update")
    public Result updateById(@RequestBody User user) {
        userService.updateById(user);
        return Result.success();
    }

    /**
     * 删除用户
     * @return
     */
    @DeleteMapping("/delete")
    public Result deleteById(@RequestParam Integer id) {
        userService.deleteById(id);
        return Result.success();
    }

    /**
     * 批量删除用户
     * @return
     */
    @DeleteMapping("/deleteBatch")
    public Result deleteBatch(@RequestBody List<Integer> ids) {
        userService.deleteBatch(ids);
        return Result.success();
    }

    /**
     * 查询所有用户
     *
     * @return
     */
    @GetMapping("/selectAll")
    public Result selectAll(User user) {
        List<User> list = userService.selectAll(user);
        return Result.success(list);
    }

    /**@PathVariable的查询方式/selectById/1(/..)
     * 根据id查询用户
     * @return
     */
    @GetMapping("/selectById/{id}")
    public Result selectById(@PathVariable Integer id) {
        User User = userService.selectById(id);
        return Result.success(User);
    }

    /**@RequestParam的查询方式/selectPage?pageNum=1(&...=...)
     * @RequestParam(defaultValue = "1")默认值为1
     *@RequestParam(required = false)不是必须要传参
     * 分页查询
     */
    @GetMapping("/SelectPage")
    public Result selectPage(User User,@RequestParam(defaultValue = "1") Integer pageNum,
                             @RequestParam(defaultValue = "5") Integer pageSize) {
        PageInfo<User> pageInfo= userService.selectPage(User,pageNum,pageSize);
        return Result.success(pageInfo);
    }
}
