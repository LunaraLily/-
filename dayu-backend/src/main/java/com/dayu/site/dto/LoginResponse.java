package com.dayu.site.dto;

import lombok.AllArgsConstructor;
import lombok.Data;

/**
 * 登录成功返回结果
 */
@Data
@AllArgsConstructor
public class LoginResponse {

    private String token;

    private Object userInfo;

    private long expireHours;
}
