package com.dayu.site.controller.admin;

import com.baomidou.mybatisplus.core.conditions.query.QueryWrapper;
import com.baomidou.mybatisplus.extension.service.IService;
import com.dayu.site.controller.BaseCrudController;
import com.dayu.site.entity.FriendLink;
import com.dayu.site.service.FriendLinkService;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

/**
 * 后台 - 友情链接管理
 */
@RestController
@RequestMapping("/api/admin/links")
public class AdminFriendLinkController extends BaseCrudController<FriendLink> {

    private final FriendLinkService friendLinkService;

    public AdminFriendLinkController(FriendLinkService friendLinkService) {
        this.friendLinkService = friendLinkService;
    }

    @Override
    protected IService<FriendLink> service() {
        return friendLinkService;
    }

    @Override
    protected String[] keywordColumns() {
        return new String[]{"name", "url"};
    }

    @Override
    protected void applyOrder(QueryWrapper<FriendLink> qw) {
        qw.orderByAsc("sort_order");
        qw.orderByDesc("id");
    }
}
