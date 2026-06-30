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
@TableName("nursing_task")
public class NursingTask {

    private Long id; // 主键
    private Long nursingId; // 护理员ID
    private Long projectId; // 项目id
    private Long elderId; // 老人ID
    private String bedNumber; // 床位编号
    private Byte taskType; // 任务类型(2:月度任务  1:订单任务)
    private LocalDateTime estimatedServerTime; // 预计服务时间
    private LocalDateTime realServerTime; // 实际服务时间
    private String mark; // 执行记录
    private String cancelReason; // 取消原因
    private Integer status; // 状态  1待执行 2已执行 3已关闭
    private String relNo; // 关联单据编号
    private String taskImage; // 执行图片

    private LocalDateTime createTime; // 创建时间
    private LocalDateTime updateTime; // 更新时间
    private Long createBy; // 创建人
    private Long updateBy; // 更新人
    private String remark; // 备注
}