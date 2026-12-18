package com.dayu.site.controller.admin;

import com.baomidou.mybatisplus.core.conditions.query.QueryWrapper;
import com.baomidou.mybatisplus.extension.service.IService;
import com.dayu.site.controller.BaseCrudController;
import com.dayu.site.entity.HometownProfile;
import com.dayu.site.service.HometownProfileService;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

/**
 * 后台 - 家乡基本信息管理
 */
@RestController
@RequestMapping("/api/admin/profile")
public class AdminHometownProfileController extends BaseCrudController<HometownProfile> {

    private final HometownProfileService hometownProfileService;

    public AdminHometownProfileController(HometownProfileService hometownProfileService) {
        this.hometownProfileService = hometownProfileService;
    }

    @Override
    protected IService<HometownProfile> service() {
        return hometownProfileService;
    }

    @Override
    protected String[] keywordColumns() {
        return new String[]{"name", "slogan"};
    }

    @Override
    protected void applyOrder(QueryWrapper<HometownProfile> qw) {
        qw.orderByAsc("id");
    }
}
