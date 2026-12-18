package com.dayu.site.controller.admin;

import com.baomidou.mybatisplus.core.conditions.query.QueryWrapper;
import com.baomidou.mybatisplus.extension.service.IService;
import com.dayu.site.controller.BaseCrudController;
import com.dayu.site.entity.University;
import com.dayu.site.service.UniversityService;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

/**
 * 后台 - 母校信息管理
 */
@RestController
@RequestMapping("/api/admin/universities")
public class AdminUniversityController extends BaseCrudController<University> {

    private final UniversityService universityService;

    public AdminUniversityController(UniversityService universityService) {
        this.universityService = universityService;
    }

    @Override
    protected IService<University> service() {
        return universityService;
    }

    @Override
    protected String[] keywordColumns() {
        return new String[]{"name", "type", "address"};
    }

    @Override
    protected void applyOrder(QueryWrapper<University> qw) {
        qw.orderByAsc("id");
    }
}
