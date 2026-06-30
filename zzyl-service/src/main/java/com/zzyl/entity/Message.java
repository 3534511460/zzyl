package com.zzyl.entity;

import com.baomidou.mybatisplus.annotation.TableName;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.time.LocalDateTime;

@Data
@Builder
@NoArgsConstructor
@AllArgsConstructor
@TableName("message")
public class Message {

    private Long id;
    private String title;
    private String content;
    private Integer type; // 消息类型，0：报警通知
    private Long userId; // 消息接收人id
    private Integer isRead; // 是否已读，0：未读，1：已读
    private LocalDateTime readTime; // 已读时间
    private Long relevantId; // 关联id

    private LocalDateTime createTime;
    private LocalDateTime updateTime;
    private Long createBy;
    private Long updateBy;
    private String remark;
}
