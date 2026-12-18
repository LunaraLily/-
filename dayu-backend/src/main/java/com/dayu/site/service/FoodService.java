package com.dayu.site.service;

import com.baomidou.mybatisplus.extension.service.impl.ServiceImpl;
import com.dayu.site.entity.Food;
import com.dayu.site.mapper.FoodMapper;
import org.springframework.stereotype.Service;

/**
 * 家乡美食 业务层
 */
@Service
public class FoodService extends ServiceImpl<FoodMapper, Food> {
}
