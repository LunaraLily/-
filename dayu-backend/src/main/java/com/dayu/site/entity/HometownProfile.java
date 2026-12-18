package com.dayu.site.entity;

import com.baomidou.mybatisplus.annotation.IdType;
import com.baomidou.mybatisplus.annotation.TableId;
import com.baomidou.mybatisplus.annotation.TableName;
import com.fasterxml.jackson.annotation.JsonFormat;
import lombok.Data;

import java.time.LocalDateTime;

/**
 * 家乡基本信息表
 */
@Data
@TableName("hometown_profile")
public class HometownProfile {

    @TableId(type = IdType.AUTO)
    private Long id;

    private String name;

    private String englishName;

    private String slogan;

    private String coverUrl;

    private String area;

    private String population;

    private String location;

    private String history;

    private String geography;

    private String economy;

    private String education;

    private String cultureIntro;

    private String honor;

    @JsonFormat(pattern = "yyyy-MM-dd HH:mm:ss")
    private LocalDateTime updatedAt;
}
