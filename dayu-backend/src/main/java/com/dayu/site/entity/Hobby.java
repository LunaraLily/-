package com.dayu.site.entity;

import com.baomidou.mybatisplus.annotation.IdType;
import com.baomidou.mybatisplus.annotation.TableId;
import com.baomidou.mybatisplus.annotation.TableName;
import com.fasterxml.jackson.annotation.JsonFormat;
import lombok.Data;

import java.time.LocalDateTime;

/**
 * 个人兴趣爱好信息表
 */
@Data
@TableName("hobby")
public class Hobby {

    @TableId(type = IdType.AUTO)
    private Long id;

    private String name;

    private String category;

    private String icon;

    private String coverUrl;

    private String description;

    private Integer sortOrder;

    private Integer status;

    @JsonFormat(pattern = "yyyy-MM-dd HH:mm:ss")
    private LocalDateTime createdAt;
}
