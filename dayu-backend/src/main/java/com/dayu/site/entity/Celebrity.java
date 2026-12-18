package com.dayu.site.entity;

import com.baomidou.mybatisplus.annotation.IdType;
import com.baomidou.mybatisplus.annotation.TableId;
import com.baomidou.mybatisplus.annotation.TableName;
import com.fasterxml.jackson.annotation.JsonFormat;
import lombok.Data;

import java.time.LocalDateTime;

/**
 * 家乡名人信息表
 */
@Data
@TableName("celebrity")
public class Celebrity {

    @TableId(type = IdType.AUTO)
    private Long id;

    private String name;

    private String avatarUrl;

    private String era;

    private String title;

    private String intro;

    private String deeds;

    private Integer sortOrder;

    private Integer status;

    @JsonFormat(pattern = "yyyy-MM-dd HH:mm:ss")
    private LocalDateTime createdAt;
}
