package com.dayu.site.controller.admin;

import com.baomidou.mybatisplus.core.conditions.query.QueryWrapper;
import com.baomidou.mybatisplus.extension.service.IService;
import com.dayu.site.controller.BaseCrudController;
import com.dayu.site.entity.Banner;
import com.dayu.site.service.BannerService;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

/**
 * 后台 - 首页轮播图管理
 */
@RestController
@RequestMapping("/api/admin/banners")
public class AdminBannerController extends BaseCrudController<Banner> {

    private final BannerService bannerService;

    public AdminBannerController(BannerService bannerService) {
        this.bannerService = bannerService;
    }

    @Override
    protected IService<Banner> service() {
        return bannerService;
    }

    @Override
    protected String[] keywordColumns() {
        return new String[]{"title", "subtitle"};
    }

    @Override
    protected void applyOrder(QueryWrapper<Banner> qw) {
        qw.orderByAsc("sort_order");
        qw.orderByDesc("id");
    }
}
