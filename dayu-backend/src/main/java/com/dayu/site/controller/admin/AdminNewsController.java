package com.dayu.site.controller.admin;

import com.baomidou.mybatisplus.core.conditions.query.QueryWrapper;
import com.baomidou.mybatisplus.extension.service.IService;
import com.dayu.site.controller.BaseCrudController;
import com.dayu.site.entity.News;
import com.dayu.site.service.NewsService;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

/**
 * 后台 - 家乡新闻管理
 */
@RestController
@RequestMapping("/api/admin/news")
public class AdminNewsController extends BaseCrudController<News> {

    private final NewsService newsService;

    public AdminNewsController(NewsService newsService) {
        this.newsService = newsService;
    }

    @Override
    protected IService<News> service() {
        return newsService;
    }

    @Override
    protected String[] keywordColumns() {
        return new String[]{"title", "summary", "category"};
    }

    @Override
    protected void applyOrder(QueryWrapper<News> qw) {
        qw.orderByDesc("is_top");
        qw.orderByDesc("publish_time");
        qw.orderByDesc("id");
    }
}
