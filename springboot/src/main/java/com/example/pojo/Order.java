package com.example.pojo;

import com.baomidou.mybatisplus.annotation.IdType;
import com.baomidou.mybatisplus.annotation.TableField;
import com.baomidou.mybatisplus.annotation.TableId;
import com.baomidou.mybatisplus.annotation.TableName;
import lombok.Data;

import java.util.Date;

@Data
@TableName("orders")
public class Order {
    @TableId(type = IdType.AUTO) // 主键策略
    private Integer id;
    private Integer userId;
    private Integer ownerId;
    private Integer roomId;
    private Double payNum;
    private Date createTime;
    private Date inTime;
    private Date outTime;
    private String status; //订单状态（0：待支付，1：已支付，2：已确认，3：已入住，4：已取消）

    //联表查询字段（非数据库表字段）
    @TableField(exist = false)
    private String roomImageUrl;
    @TableField(exist = false)
    private String roomName;    // 房间名称
    @TableField(exist = false)
    private String userName;   // 入住人姓名
    @TableField(exist = false)
    private String userPhone;   // 联系电话
    @TableField(exist = false)
    private String ownerPhone;   // 房东联系电话
}
