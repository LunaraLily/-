package com.dayu.site.service;

import com.baomidou.mybatisplus.extension.service.impl.ServiceImpl;
import com.dayu.site.entity.Banner;
import com.dayu.site.mapper.BannerMapper;
import org.springframework.stereotype.Service;

/**
 * 首页轮播图 业务层
 */
@Service
public class BannerService extends ServiceImpl<BannerMapper, Banner> {
}
