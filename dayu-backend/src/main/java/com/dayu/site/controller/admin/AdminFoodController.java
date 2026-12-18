package com.dayu.site.controller.admin;

import com.baomidou.mybatisplus.core.conditions.query.QueryWrapper;
import com.baomidou.mybatisplus.extension.service.IService;
import com.dayu.site.controller.BaseCrudController;
import com.dayu.site.entity.Food;
import com.dayu.site.service.FoodService;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

/**
 * 后台 - 家乡美食管理
 */
@RestController
@RequestMapping("/api/admin/foods")
public class AdminFoodController extends BaseCrudController<Food> {

    private final FoodService foodService;

    public AdminFoodController(FoodService foodService) {
        this.foodService = foodService;
    }

    @Override
    protected IService<Food> service() {
        return foodService;
    }

    @Override
    protected String[] keywordColumns() {
        return new String[]{"name", "category", "intro"};
    }

    @Override
    protected void applyOrder(QueryWrapper<Food> qw) {
        qw.orderByAsc("sort_order");
        qw.orderByDesc("id");
    }
}
