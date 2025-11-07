package com.contact.entity;

import com.baomidou.mybatisplus.annotation.IdType;
import com.baomidou.mybatisplus.annotation.TableId;
import com.baomidou.mybatisplus.annotation.TableName;
import lombok.Data;
import java.time.LocalDateTime;

@Data // Lombok自动生成getter/setter/toString
@TableName("contacts") // 对应数据库表名
public class Contacts {
    @TableId(type = IdType.AUTO) // 主键自增
    private Integer id; // 联系人ID

    private String name; // 姓名（必填）

    private String phone; // 手机号（必填，唯一）

    private String email; // 邮箱（可选）

    private LocalDateTime createTime; // 创建时间（自动填充）

    private LocalDateTime updateTime; // 更新时间（自动填充）
}