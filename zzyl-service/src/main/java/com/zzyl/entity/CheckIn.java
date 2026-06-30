package com.zzyl.entity;

import com.baomidou.mybatisplus.annotation.TableField;
import com.baomidou.mybatisplus.annotation.TableName;
import com.zzyl.dto.ElderDto;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.time.LocalDateTime;

@Data
@Builder
@NoArgsConstructor
@AllArgsConstructor
@TableName("check_in")
public class CheckIn {

    private Long id; // 主键
    private String checkInCode; // 入住单号
    private String title; // 入住标题
    @TableField(exist = false)
    private ElderDto elderDto; // 老人
    private String otherApplyInfo; // 其他申请信息
    private Long elderId; // 老人id
    private LocalDateTime checkInTime; // 入住时间
    private String applicat; // 申请人
    private String deptNo; // 申请人部门编号
    private Long applicatId; // 申请人id
    private Integer status; // 状态

    private LocalDateTime createTime; // 创建时间
    private LocalDateTime updateTime; // 更新时间
    private Long createBy; // 创建人
    private Long updateBy; // 更新人
    private String remark; // 备注
}
