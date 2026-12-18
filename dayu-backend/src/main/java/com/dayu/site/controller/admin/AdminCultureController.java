package com.dayu.site.controller.admin;

import com.baomidou.mybatisplus.core.conditions.query.QueryWrapper;
import com.baomidou.mybatisplus.extension.service.IService;
import com.dayu.site.controller.BaseCrudController;
import com.dayu.site.entity.Culture;
import com.dayu.site.service.CultureService;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

/**
 * 后台 - 家乡人文管理
 */
@RestController
@RequestMapping("/api/admin/cultures")
public class AdminCultureController extends BaseCrudController<Culture> {

    private final CultureService cultureService;

    public AdminCultureController(CultureService cultureService) {
        this.cultureService = cultureService;
    }

    @Override
    protected IService<Culture> service() {
        return cultureService;
    }

    @Override
    protected String[] keywordColumns() {
        return new String[]{"name", "category"};
    }

    @Override
    protected void applyOrder(QueryWrapper<Culture> qw) {
        qw.orderByAsc("sort_order");
        qw.orderByDesc("id");
    }
}
