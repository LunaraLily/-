package com.dayu.site.controller.admin;

import com.baomidou.mybatisplus.core.conditions.query.QueryWrapper;
import com.baomidou.mybatisplus.extension.service.IService;
import com.dayu.site.controller.BaseCrudController;
import com.dayu.site.entity.Celebrity;
import com.dayu.site.service.CelebrityService;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

/**
 * 后台 - 家乡名人管理
 */
@RestController
@RequestMapping("/api/admin/celebrities")
public class AdminCelebrityController extends BaseCrudController<Celebrity> {

    private final CelebrityService celebrityService;

    public AdminCelebrityController(CelebrityService celebrityService) {
        this.celebrityService = celebrityService;
    }

    @Override
    protected IService<Celebrity> service() {
        return celebrityService;
    }

    @Override
    protected String[] keywordColumns() {
        return new String[]{"name", "era", "title"};
    }

    @Override
    protected void applyOrder(QueryWrapper<Celebrity> qw) {
        qw.orderByAsc("sort_order");
        qw.orderByDesc("id");
    }
}
