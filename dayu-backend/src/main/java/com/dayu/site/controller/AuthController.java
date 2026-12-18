package com.dayu.site.controller;

import com.baomidou.mybatisplus.core.conditions.query.LambdaQueryWrapper;
import com.dayu.site.common.BusinessException;
import com.dayu.site.common.Result;
import com.dayu.site.dto.LoginRequest;
import com.dayu.site.dto.LoginResponse;
import com.dayu.site.dto.RegisterRequest;
import com.dayu.site.entity.Admin;
import com.dayu.site.entity.User;
import com.dayu.site.security.JwtUtil;
import com.dayu.site.service.AdminService;
import com.dayu.site.service.UserService;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.validation.Valid;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.util.StringUtils;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import java.time.LocalDateTime;

/**
 * 登录注册接口：后台管理员登录 + 前台用户登录/注册
 */
@RestController
@RequestMapping("/api")
public class AuthController {

    private final AdminService adminService;
    private final UserService userService;
    private final PasswordEncoder passwordEncoder;
    private final JwtUtil jwtUtil;

    public AuthController(AdminService adminService, UserService userService,
                          PasswordEncoder passwordEncoder, JwtUtil jwtUtil) {
        this.adminService = adminService;
        this.userService = userService;
        this.passwordEncoder = passwordEncoder;
        this.jwtUtil = jwtUtil;
    }

    /**
     * 后台管理员登录
     */
    @PostMapping("/admin/login")
    public Result<LoginResponse> adminLogin(@Valid @RequestBody LoginRequest request) {
        Admin admin = adminService.getOne(new LambdaQueryWrapper<Admin>()
                .eq(Admin::getUsername, request.getUsername()));
        if (admin == null || !passwordEncoder.matches(request.getPassword(), admin.getPassword())) {
            throw new BusinessException(400, "账号或密码错误");
        }
        if (admin.getStatus() == null || admin.getStatus() != 1) {
            throw new BusinessException(403, "该管理员账号已被禁用");
        }
        admin.setLastLoginTime(LocalDateTime.now());
        adminService.updateById(admin);

        String token = jwtUtil.generateToken(admin.getId(), admin.getUsername(), "ADMIN");
        return Result.success("登录成功", new LoginResponse(token, admin, jwtUtil.getExpireHours()));
    }

    /**
     * 获取当前登录的管理员信息
     */
    @GetMapping("/admin/info")
    public Result<Admin> adminInfo(HttpServletRequest request) {
        Long adminId = (Long) request.getAttribute("adminId");
        Admin admin = adminService.getById(adminId);
        return Result.success(admin);
    }

    /**
     * 退出登录（JWT 无状态，前端清除 Token 即可）
     */
    @PostMapping("/admin/logout")
    public Result<Void> adminLogout() {
        return Result.success("已退出登录", null);
    }

    /**
     * 前台用户登录
     */
    @PostMapping("/auth/login")
    public Result<LoginResponse> userLogin(@Valid @RequestBody LoginRequest request) {
        User user = userService.getOne(new LambdaQueryWrapper<User>()
                .eq(User::getUsername, request.getUsername()));
        if (user == null || !passwordEncoder.matches(request.getPassword(), user.getPassword())) {
            throw new BusinessException(400, "账号或密码错误");
        }
        if (user.getStatus() == null || user.getStatus() != 1) {
            throw new BusinessException(403, "该账号已被禁用");
        }
        String token = jwtUtil.generateToken(user.getId(), user.getUsername(), "USER");
        return Result.success("登录成功", new LoginResponse(token, user, jwtUtil.getExpireHours()));
    }

    /**
     * 前台用户注册
     */
    @PostMapping("/auth/register")
    public Result<User> userRegister(@Valid @RequestBody RegisterRequest request) {
        long count = userService.count(new LambdaQueryWrapper<User>()
                .eq(User::getUsername, request.getUsername()));
        if (count > 0) {
            throw new BusinessException(400, "该账号已被注册");
        }
        User user = new User();
        user.setUsername(request.getUsername());
        user.setPassword(passwordEncoder.encode(request.getPassword()));
        user.setNickname(StringUtils.hasText(request.getNickname())
                ? request.getNickname() : request.getUsername());
        user.setEmail(request.getEmail());
        user.setAvatar("/images/avatar-owner.svg");
        user.setStatus(1);
        userService.save(user);
        return Result.success("注册成功，请登录", user);
    }
}
