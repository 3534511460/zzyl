package com.zzyl.entity;

import com.baomidou.mybatisplus.annotation.TableName;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.time.LocalDateTime;

/**
 * 合同实体类
 */
@Data
@Builder
@NoArgsConstructor
@AllArgsConstructor
@TableName("contract")
public class Contract {

    private Long id; // 主键
    private String name; // 合同名称
    private String memberPhone; // 丙方手机号
    private String memberName; // 丙方名称
    private String elderName; // 老人名称
    private String contractNo; // 合同编号
    private String pdfUrl; // 合同pdf文件地址
    //private Long memberId; // 会员id
    private Long elderId; // 老人id
    private LocalDateTime startTime; // 合同开始时间
    private LocalDateTime endTime; // 合同结束时间
    private Integer status; // 合同状态
    private Integer sort; // 排序
    private String levelDesc; // 级别描述
    private String checkInNo; // 入住编号
    private LocalDateTime signDate; // 签约时间
    private String releaseSubmitter; // 解除提交人
    private LocalDateTime releaseDate; // 解除时间
    private String releasePdfUrl; // 解除pdf文件地址

    private LocalDateTime createTime; // 创建时间
    private LocalDateTime updateTime; // 更新时间
    private Long createBy; // 创建人
    private Long updateBy; // 更新人
    private String remark; // 备注
}

