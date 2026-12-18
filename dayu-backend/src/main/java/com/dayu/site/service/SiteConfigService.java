package com.dayu.site.service;

import com.baomidou.mybatisplus.extension.service.impl.ServiceImpl;
import com.dayu.site.entity.SiteConfig;
import com.dayu.site.mapper.SiteConfigMapper;
import org.springframework.stereotype.Service;

/**
 * 站点配置 业务层
 */
@Service
public class SiteConfigService extends ServiceImpl<SiteConfigMapper, SiteConfig> {
}
