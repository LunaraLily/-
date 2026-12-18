package com.dayu.site.service;

import com.baomidou.mybatisplus.extension.service.impl.ServiceImpl;
import com.dayu.site.entity.Celebrity;
import com.dayu.site.mapper.CelebrityMapper;
import org.springframework.stereotype.Service;

/**
 * 家乡名人 业务层
 */
@Service
public class CelebrityService extends ServiceImpl<CelebrityMapper, Celebrity> {
}
