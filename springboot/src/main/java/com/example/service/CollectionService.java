package com.example.service;

import com.example.pojo.Collection;
import com.github.pagehelper.PageInfo;

import java.util.List;

public interface CollectionService {
    /**
     * 查询所有收藏
     * @return
     */
    List<Collection> selectAll(Collection collection);

    /**
     * 根据id查询收藏
     * @param id
     * @return
     */
    Collection selectById(Integer id);

    /**
     * 分页查询
     * @param pageNum
     * @param pageSize
     * @return
     */
    PageInfo<Collection> selectPage(Collection collection,Integer pageNum, Integer pageSize);

    /**
     * 添加收藏
     * @param collection
     */
    void add(Collection collection);

    /**
     * 删除
     * @param
     */
    void deleteById(Integer userId, Integer roomId);


    Boolean isCollection(Integer userId, Integer roomId);
}
