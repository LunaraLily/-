package com.dayu.site.controller.admin;

import com.baomidou.mybatisplus.core.conditions.query.QueryWrapper;
import com.baomidou.mybatisplus.extension.service.IService;
import com.dayu.site.controller.BaseCrudController;
import com.dayu.site.entity.SiteConfig;
import com.dayu.site.service.SiteConfigService;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

/**
 * 后台 - 站点配置管理
 */
@RestController
@RequestMapping("/api/admin/configs")
public class AdminSiteConfigController extends BaseCrudController<SiteConfig> {

    private final SiteConfigService siteConfigService;

    public AdminSiteConfigController(SiteConfigService siteConfigService) {
        this.siteConfigService = siteConfigService;
    }

    @Override
    protected IService<SiteConfig> service() {
        return siteConfigService;
    }

    @Override
    protected String[] keywordColumns() {
        return new String[]{"config_key", "remark"};
    }

    @Override
    protected void applyOrder(QueryWrapper<SiteConfig> qw) {
        qw.orderByAsc("id");
    }
}
