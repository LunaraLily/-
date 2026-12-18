package com.dayu.site.controller.admin;

import com.baomidou.mybatisplus.core.conditions.query.QueryWrapper;
import com.baomidou.mybatisplus.extension.service.IService;
import com.dayu.site.controller.BaseCrudController;
import com.dayu.site.entity.Hobby;
import com.dayu.site.service.HobbyService;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

/**
 * 后台 - 兴趣爱好管理
 */
@RestController
@RequestMapping("/api/admin/hobbies")
public class AdminHobbyController extends BaseCrudController<Hobby> {

    private final HobbyService hobbyService;

    public AdminHobbyController(HobbyService hobbyService) {
        this.hobbyService = hobbyService;
    }

    @Override
    protected IService<Hobby> service() {
        return hobbyService;
    }

    @Override
    protected String[] keywordColumns() {
        return new String[]{"name", "category"};
    }

    @Override
    protected void applyOrder(QueryWrapper<Hobby> qw) {
        qw.orderByAsc("sort_order");
        qw.orderByDesc("id");
    }
}
