package com.example.service;

import com.example.pojo.Account;
import com.example.pojo.Room;
import com.github.pagehelper.PageInfo;

import java.util.List;

public interface RoomService {
    /**
     * 查询所有房间
     * @return
     */
    List<Room> selectAll(String token,String keyword,String status,Integer typeId,Integer roomId);

    /**
     * 根据id查询用户
     * @param id
     * @return
     */
    Room selectById(Integer id);

    /**
     * 分页查询
     * @param pageNum
     * @param pageSize
     * @return
     */
    PageInfo<Room> selectPage(Room room, Integer pageNum, Integer pageSize,String token,String keyword,String status,Integer typeId);

    /**
     * 添加用户
     * @param room
     */
    void add(Room room);

    /**
     * 修改用户
     * @param room
     */
    void updateById(Room room);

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

}
