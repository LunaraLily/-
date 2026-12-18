package com.dayu.site.service;

import com.baomidou.mybatisplus.extension.service.impl.ServiceImpl;
import com.dayu.site.entity.University;
import com.dayu.site.mapper.UniversityMapper;
import org.springframework.stereotype.Service;

/**
 * 母校信息 业务层
 */
@Service
public class UniversityService extends ServiceImpl<UniversityMapper, University> {
}
