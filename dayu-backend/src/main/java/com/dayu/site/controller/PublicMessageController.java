package com.dayu.site.controller;

import com.baomidou.mybatisplus.core.conditions.query.LambdaQueryWrapper;
import com.baomidou.mybatisplus.extension.plugins.pagination.Page;
import com.dayu.site.common.BusinessException;
import com.dayu.site.common.Result;
import com.dayu.site.entity.Message;
import com.dayu.site.service.MessageService;
import jakarta.servlet.http.HttpServletRequest;
import org.springframework.util.StringUtils;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;

import java.time.LocalDateTime;

/**
 * 前台留言板接口
 */
@RestController
@RequestMapping("/api/public/messages")
public class PublicMessageController {

    private final MessageService messageService;

    public PublicMessageController(MessageService messageService) {
        this.messageService = messageService;
    }

    /** 留言分页列表（只展示已通过的留言，隐藏邮箱和 IP） */
    @GetMapping
    public Result<Page<Message>> page(@RequestParam(defaultValue = "1") long page,
                                      @RequestParam(defaultValue = "8") long size) {
        Page<Message> pageParam = new Page<>(Math.max(page, 1), Math.min(Math.max(size, 1), 50));
        LambdaQueryWrapper<Message> wrapper = new LambdaQueryWrapper<Message>()
                .select(Message::getId, Message::getNickname, Message::getContent,
                        Message::getReply, Message::getReplyTime, Message::getCreatedAt)
                .eq(Message::getStatus, 1)
                .orderByDesc(Message::getCreatedAt);
        return Result.success(messageService.page(pageParam, wrapper));
    }

    /** 提交留言 */
    @PostMapping
    public Result<Message> create(@RequestBody Message message, HttpServletRequest request) {
        if (!StringUtils.hasText(message.getNickname())) {
            throw new BusinessException("请填写昵称");
        }
        if (!StringUtils.hasText(message.getContent())) {
            throw new BusinessException("请填写留言内容");
        }
        if (message.getContent().length() > 1000) {
            throw new BusinessException("留言内容不能超过 1000 字");
        }
        Message entity = new Message();
        entity.setNickname(message.getNickname().trim());
        entity.setEmail(message.getEmail());
        entity.setContent(message.getContent().trim());
        entity.setStatus(1);
        entity.setIp(request.getRemoteAddr());
        entity.setCreatedAt(LocalDateTime.now());
        messageService.save(entity);
        return Result.success("留言成功，感谢你的到访！", entity);
    }
}
