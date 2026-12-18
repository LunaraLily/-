package com.dayu.site.service;

import com.baomidou.mybatisplus.extension.service.impl.ServiceImpl;
import com.dayu.site.entity.User;
import com.dayu.site.mapper.UserMapper;
import org.springframework.stereotype.Service;

/**
 * 前台用户 业务层
 */
@Service
public class UserService extends ServiceImpl<UserMapper, User> {
}
