package com.dayu.site.service;

import com.baomidou.mybatisplus.extension.service.impl.ServiceImpl;
import com.dayu.site.entity.News;
import com.dayu.site.mapper.NewsMapper;
import org.springframework.stereotype.Service;

/**
 * 家乡新闻 业务层
 */
@Service
public class NewsService extends ServiceImpl<NewsMapper, News> {
}
