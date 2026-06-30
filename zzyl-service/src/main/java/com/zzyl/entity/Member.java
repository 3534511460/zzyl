package com.zzyl.entity;

import com.baomidou.mybatisplus.annotation.TableName;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.time.LocalDateTime;

/**
 * 实体类
 */
@Data
@Builder
@NoArgsConstructor
@AllArgsConstructor
@TableName("member")
public class Member {

    private Long id; // 主键
    private String phone; // 手机号
    private String name; // 名称
    private String avatar; // 头像
    private String openId; // OpenID
    private Integer gender; // 性别(0:男，1:女)

    private LocalDateTime createTime; // 创建时间
    private LocalDateTime updateTime; // 更新时间
    private Long createBy; // 创建人
    private Long updateBy; // 更新人
    private String remark; // 备注
}
