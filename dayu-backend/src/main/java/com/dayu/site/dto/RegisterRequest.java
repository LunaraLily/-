package com.dayu.site.dto;

import jakarta.validation.constraints.Email;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.Size;
import lombok.Data;

/**
 * 前台用户注册参数
 */
@Data
public class RegisterRequest {

    @NotBlank(message = "请输入账号")
    @Size(min = 3, max = 20, message = "账号长度需在 3-20 个字符之间")
    private String username;

    @NotBlank(message = "请输入密码")
    @Size(min = 6, max = 30, message = "密码长度需在 6-30 个字符之间")
    private String password;

    private String nickname;

    @Email(message = "邮箱格式不正确")
    private String email;
}
