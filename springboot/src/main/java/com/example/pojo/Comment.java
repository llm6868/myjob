package com.example.pojo;

import lombok.Data;

import java.util.Date;
@Data
public class Comment {
    private Integer id;
    private Integer userId;
    private Integer roomId;
    private String content;
    private Date createTime;
    private String name;//用户名称
    private String roomName;//房间名称
}
