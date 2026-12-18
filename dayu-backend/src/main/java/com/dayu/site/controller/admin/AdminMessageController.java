package com.dayu.site.controller.admin;

import com.baomidou.mybatisplus.core.conditions.query.QueryWrapper;
import com.baomidou.mybatisplus.extension.service.IService;
import com.dayu.site.controller.BaseCrudController;
import com.dayu.site.entity.Message;
import com.dayu.site.service.MessageService;
import org.springframework.util.StringUtils;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import java.time.LocalDateTime;

/**
 * 后台 - 访客留言管理
 */
@RestController
@RequestMapping("/api/admin/messages")
public class AdminMessageController extends BaseCrudController<Message> {

    private final MessageService messageService;

    public AdminMessageController(MessageService messageService) {
        this.messageService = messageService;
    }

    @Override
    protected IService<Message> service() {
        return messageService;
    }

    @Override
    protected String[] keywordColumns() {
        return new String[]{"nickname", "content"};
    }

    @Override
    protected void applyOrder(QueryWrapper<Message> queryWrapper) {
        queryWrapper.orderByDesc("created_at").orderByDesc("id");
    }

    @Override
    protected void beforeSave(Message entity, boolean isUpdate) {
        // 站长填写回复时，自动记录回复时间
        if (isUpdate && StringUtils.hasText(entity.getReply())) {
            entity.setReplyTime(LocalDateTime.now());
        }
    }
}
