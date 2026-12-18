package com.dayu.site.service;

import com.baomidou.mybatisplus.extension.service.impl.ServiceImpl;
import com.dayu.site.entity.Hobby;
import com.dayu.site.mapper.HobbyMapper;
import org.springframework.stereotype.Service;

/**
 * 兴趣爱好 业务层
 */
@Service
public class HobbyService extends ServiceImpl<HobbyMapper, Hobby> {
}
