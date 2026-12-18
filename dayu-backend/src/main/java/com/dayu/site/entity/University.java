package com.dayu.site.entity;

import com.baomidou.mybatisplus.annotation.IdType;
import com.baomidou.mybatisplus.annotation.TableId;
import com.baomidou.mybatisplus.annotation.TableName;
import com.fasterxml.jackson.annotation.JsonFormat;
import lombok.Data;

import java.time.LocalDateTime;

/**
 * 母校信息表
 */
@Data
@TableName("university")
public class University {

    @TableId(type = IdType.AUTO)
    private Long id;

    private String name;

    private String logoUrl;

    private String foundedYear;

    private String type;

    private String address;

    private String website;

    private String motto;

    private String intro;

    private String description;

    private Integer status;

    @JsonFormat(pattern = "yyyy-MM-dd HH:mm:ss")
    private LocalDateTime createdAt;
}
