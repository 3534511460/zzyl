package com.zzyl.entity;

import com.baomidou.mybatisplus.annotation.TableName;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.time.LocalDateTime;

/**
 * 老人实体类
 */
@Data
@Builder
@NoArgsConstructor
@AllArgsConstructor
@TableName("elder")
public class Elder {

    private Long id; // 主键
    private String name; // 姓名
    private String image; // 头像
    private String idCardNo; // 身份证号
    private Long bedId; // 床位ID
    private String bedNumber; // 床位编号
    private String sex; // 性别，0：男，1：女，2：未知
    private Integer status; // 状态 ElderStatusEnum
    private String phone; // 手机号
    private String birthday; // 出生日期，格式：yyyy-MM-dd
    private String address; // 家庭住址
    private String idCardNationalEmblemImg; // 身份证国徽面
    private String idCardPortraitImg; // 身份证人像面

    private LocalDateTime createTime; // 创建时间
    private LocalDateTime updateTime; // 更新时间
    private Long createBy; // 创建人
    private Long updateBy; // 更新人
    private String remark; // 备注
}

