package com.dayu.site.controller.admin;

import com.baomidou.mybatisplus.core.conditions.query.QueryWrapper;
import com.baomidou.mybatisplus.extension.service.IService;
import com.dayu.site.controller.BaseCrudController;
import com.dayu.site.entity.User;
import com.dayu.site.service.UserService;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.util.StringUtils;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

/**
 * 后台 - 前台用户管理
 */
@RestController
@RequestMapping("/api/admin/users")
public class AdminUserController extends BaseCrudController<User> {

    private final UserService userService;
    private final PasswordEncoder passwordEncoder;

    public AdminUserController(UserService userService, PasswordEncoder passwordEncoder) {
        this.userService = userService;
        this.passwordEncoder = passwordEncoder;
    }

    @Override
    protected IService<User> service() {
        return userService;
    }

    @Override
    protected String[] keywordColumns() {
        return new String[]{"username", "nickname", "email"};
    }

    @Override
    protected void applyOrder(QueryWrapper<User> queryWrapper) {
        queryWrapper.orderByDesc("id");
    }

    @Override
    protected void beforeSave(User entity, boolean isUpdate) {
        if (StringUtils.hasText(entity.getPassword())) {
            entity.setPassword(passwordEncoder.encode(entity.getPassword()));
        } else if (isUpdate) {
            entity.setPassword(null);
        }
    }
}
