package com.dayu.site.controller.admin;

import com.baomidou.mybatisplus.core.conditions.query.QueryWrapper;
import com.baomidou.mybatisplus.extension.service.IService;
import com.dayu.site.controller.BaseCrudController;
import com.dayu.site.entity.ScenicSpot;
import com.dayu.site.service.ScenicSpotService;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

/**
 * 后台 - 旅游景点管理
 */
@RestController
@RequestMapping("/api/admin/scenics")
public class AdminScenicSpotController extends BaseCrudController<ScenicSpot> {

    private final ScenicSpotService scenicSpotService;

    public AdminScenicSpotController(ScenicSpotService scenicSpotService) {
        this.scenicSpotService = scenicSpotService;
    }

    @Override
    protected IService<ScenicSpot> service() {
        return scenicSpotService;
    }

    @Override
    protected String[] keywordColumns() {
        return new String[]{"name", "level", "address"};
    }

    @Override
    protected void applyOrder(QueryWrapper<ScenicSpot> qw) {
        qw.orderByAsc("sort_order");
        qw.orderByDesc("id");
    }
}
