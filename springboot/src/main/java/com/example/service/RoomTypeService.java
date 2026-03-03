package com.example.service;

import com.example.pojo.Room;
import com.example.pojo.RoomType;
import com.github.pagehelper.PageInfo;

import java.util.List;

public interface RoomTypeService {
    /**
     * 查询所有房间分类
     * @return
     */
    List<RoomType> selectAll(RoomType roomType);

    /**
     * 根据id查询
     * @param id
     * @return
     */
    RoomType selectById(Integer id);

    /**
     * 分页查询
     * @param pageNum
     * @param pageSize
     * @return
     */
    PageInfo<RoomType> selectPage(RoomType roomType, Integer pageNum, Integer pageSize);

    /**
     * 添加用户
     * @param roomType
     */
    void add(RoomType roomType);

    /**
     * 修改用户
     * @param roomType
     */
    void updateById(RoomType roomType);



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
