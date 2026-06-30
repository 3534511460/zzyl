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
@TableName("visit")
public class Visit {

    private Long id; // 主键
    private String name; // 来访人
    private String mobile; // 来访人手机号
    private LocalDateTime time; // 来访时间
    private String visitor; // 探访人
    private Integer type; // 来访类型，0：参观来访，1：探访来访
    private Integer status; // 来访状态，0：待报道，1：已完成，2：取消，3：过期

    private LocalDateTime createTime; // 创建时间
    private LocalDateTime updateTime; // 更新时间
    private Long createBy; // 创建人
    private Long updateBy; // 更新人
    private String remark; // 备注
}
