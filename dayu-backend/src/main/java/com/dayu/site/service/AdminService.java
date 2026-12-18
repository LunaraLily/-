package com.dayu.site.service;

import com.baomidou.mybatisplus.extension.service.impl.ServiceImpl;
import com.dayu.site.entity.Admin;
import com.dayu.site.mapper.AdminMapper;
import org.springframework.stereotype.Service;

/**
 * 管理员 业务层
 */
@Service
public class AdminService extends ServiceImpl<AdminMapper, Admin> {
}
