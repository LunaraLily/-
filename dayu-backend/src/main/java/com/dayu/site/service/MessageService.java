package com.dayu.site.service;

import com.baomidou.mybatisplus.extension.service.impl.ServiceImpl;
import com.dayu.site.entity.Message;
import com.dayu.site.mapper.MessageMapper;
import org.springframework.stereotype.Service;

/**
 * 访客留言 业务层
 */
@Service
public class MessageService extends ServiceImpl<MessageMapper, Message> {
}
