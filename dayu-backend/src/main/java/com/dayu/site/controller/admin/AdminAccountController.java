package com.dayu.site.controller.admin;

import com.baomidou.mybatisplus.core.conditions.query.QueryWrapper;
import com.baomidou.mybatisplus.extension.service.IService;
import com.dayu.site.controller.BaseCrudController;
import com.dayu.site.entity.Admin;
import com.dayu.site.service.AdminService;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.util.StringUtils;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

/**
 * 后台 - 管理员账号管理
 */
@RestController
@RequestMapping("/api/admin/admins")
public class AdminAccountController extends BaseCrudController<Admin> {

    private final AdminService adminService;
    private final PasswordEncoder passwordEncoder;

    public AdminAccountController(AdminService adminService, PasswordEncoder passwordEncoder) {
        this.adminService = adminService;
        this.passwordEncoder = passwordEncoder;
    }

    @Override
    protected IService<Admin> service() {
        return adminService;
    }

    @Override
    protected String[] keywordColumns() {
        return new String[]{"username", "nickname"};
    }

    @Override
    protected void applyOrder(QueryWrapper<Admin> queryWrapper) {
        queryWrapper.orderByAsc("id");
    }

    @Override
    protected void beforeSave(Admin entity, boolean isUpdate) {
        // 新增或修改时如果填写了密码，则加密存储；未填写则在修改时保持原密码
        if (StringUtils.hasText(entity.getPassword())) {
            entity.setPassword(passwordEncoder.encode(entity.getPassword()));
        } else if (isUpdate) {
            entity.setPassword(null);
        }
    }
}
