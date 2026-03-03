package com.example.pojo;

import lombok.Data;

import java.util.List;
@Data
public class Room {
    private Integer id;
    private String name;
    private String description;
    private String price;
    private Integer ownerId;
    private String status;
    private String area;
    private List<RoomImage> roomImages;
    private Owner owner;
    private String roomType;
    private Integer typeId;
    private Double size;
    private Integer commentCount;//房间评论数量
    private String phone;

}
