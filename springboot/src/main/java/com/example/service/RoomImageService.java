package com.example.service;

import com.example.pojo.Room;
import com.example.pojo.RoomImage;
import com.github.pagehelper.PageInfo;

import java.util.List;

public interface RoomImageService {
    /**
     * 查询所有图片
     * @return
     */
    List<RoomImage> selectAll(RoomImage roomImg);

    /**
     * 根据id查询用户
     * @param id
     * @return
     */
    List<RoomImage>  selectById(Integer id);

    /**
     * 分页查询
     * @param pageNum
     * @param pageSize
     * @return
     */
    PageInfo<RoomImage> selectPage(RoomImage roomImage, Integer pageNum, Integer pageSize);

    /**
     * 添加用户
     * @param roomImage
     */
    void add(RoomImage roomImage);

    /**
     * 修改用户
     * @param roomImg
     */
    void updateById(RoomImage roomImg);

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
