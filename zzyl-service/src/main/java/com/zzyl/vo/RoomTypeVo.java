package com.zzyl.vo;

import lombok.Data;

import java.math.BigDecimal;
import java.time.LocalDateTime;

@Data
public class RoomTypeVo {

    private Long id; // 主键ID
    private String name; // 房型名称
    private Integer bedCount; // 床位数量
    private Integer roomCount; // 房间数量
    private BigDecimal price; // 床位费用
    private String introduction; // 介绍
    private String photo; // 照片
    private Integer status; // 状态，0：禁用，1：启用

    private LocalDateTime createTime; // 创建时间
    private LocalDateTime updateTime; // 修改时间
    private Long createBy; // 创建者
    private Long updateBy; // 更新者
    private String creator; // 创建人名称
    private String updater; // 更新人名称
    private String remark; // 备注
}
