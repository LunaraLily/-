package com.dayu.site.service;

import com.baomidou.mybatisplus.extension.service.impl.ServiceImpl;
import com.dayu.site.entity.HometownProfile;
import com.dayu.site.mapper.HometownProfileMapper;
import org.springframework.stereotype.Service;

/**
 * 家乡基本信息 业务层
 */
@Service
public class HometownProfileService extends ServiceImpl<HometownProfileMapper, HometownProfile> {
}
