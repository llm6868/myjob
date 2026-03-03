package com.example.service;

import com.example.pojo.Account;
import com.example.pojo.Admin;
import com.example.pojo.Comment;
import com.example.pojo.LoginResponse;
import com.github.pagehelper.PageInfo;

import java.util.List;

public interface CommentService {
    /**
     * 查询房间所有评论
     * @return
     */
    List<Comment> selectAll(String token,String roomName,Integer roomId);

    /**
     * 根据id查询评论
     * @param id
     * @return
     */
    Comment selectById(Integer id);

    /**
     * 分页查询
     * @param pageNum
     * @param pageSize
     * @return
     */
    PageInfo<Comment> selectPage(String token,Integer pageNum, Integer pageSize, String keyword,Integer roomId);

    /**
     * 添加评论
     * @param comment
     */
    void add(Comment comment);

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


    int countByRoomId(Integer roomId);
}
