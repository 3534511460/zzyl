package com.zzyl.service;

import com.baomidou.mybatisplus.extension.plugins.pagination.Page;
import com.baomidou.mybatisplus.extension.service.impl.ServiceImpl;
import com.zzyl.base.PageBean;
import com.zzyl.entity.Message;
import com.zzyl.mapper.MessageMapper;
import com.zzyl.vo.MessageVo;
import org.springframework.stereotype.Service;

import java.time.LocalDateTime;
import java.util.List;

@Service
public class MessageService extends ServiceImpl<MessageMapper, Message> {

    public PageBean<MessageVo> pageQuery(Integer pageNum, Integer pageSize) {
        Page<Message> pager = new Page<>(pageNum, pageSize);
        lambdaQuery().orderByDesc(Message::getCreateTime).page(pager);
        return PageBean.of(pager, MessageVo.class);
    }

    public void batchDelete(List<Long> ids) {
        this.removeByIds(ids);
    }

    public void allDeleteByReadStatus(Integer status) {
        lambdaUpdate().eq(Message::getIsRead, status).remove();
    }

    public void allMarkRead() {
        lambdaUpdate().set(Message::getIsRead, 1).set(Message::getReadTime, LocalDateTime.now()).update();
    }

    public void batchMarkRead(List<Long> ids) {
        lambdaUpdate().in(Message::getId, ids).set(Message::getIsRead, 1).set(Message::getReadTime, LocalDateTime.now()).update();
    }

    public Long countByReadStatus(Integer status) {
        return lambdaQuery().eq(Message::getIsRead, status).count();
    }

    public Integer queryVoiceNotifyStatus() {
        return 0;
    }

    public void updateVoiceNotifyStatus(Integer status) {
        // Voice notify placeholder
    }
}
