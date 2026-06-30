package com.zzyl.entity;

import com.baomidou.mybatisplus.annotation.TableName;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.io.Serializable;
import java.time.LocalDateTime;

/**
 * 健康评估实体类
 */
@Data
@Builder
@NoArgsConstructor
@AllArgsConstructor
@TableName("health_assessment")
public class HealthAssessment implements Serializable {

    private static final long serialVersionUID = 1L;

    /**
     * 主键
     */
    private Long id;

    /**
     * 老人姓名
     */
    private String elderName;

    /**
     * 身份证号
     */
    private String idCard;

    /**
     * 出生日期
     */
    private LocalDateTime birthDate;

    /**
     * 年龄
     */
    private Integer age;

    /**
     * 性别(0:男，1:女)
     */
    private Integer gender;

    /**
     * 健康评分
     */
    private String healthScore;

    /**
     * 危险等级(健康, 提示, 风险, 危险, 严重危险)
     */
    private String riskLevel;

    /**
     * 是否建议入住(0:不建议，1:建议)
     */
    private Integer suggestionForAdmission;

    /**
     * 推荐护理等级
     */
    private String nursingLevelName;

    /**
     * 入住情况(0:未入住，1:已入住)
     */
    private Integer admissionStatus;

    /**
     * 总检日期
     */
    private String totalCheckDate;

    /**
     * 体检机构
     */
    private String physicalExamInstitution;

    /**
     * 体检报告URL链接
     */
    private String physicalReportUrl;

    /**
     * 评估时间
     */
    private LocalDateTime assessmentTime;

    /**
     * 报告总结
     */
    private String reportSummary;

    /**
     * 疾病风险
     */
    private String diseaseRisk;

    /**
     * 异常分析
     */
    private String abnormalAnalysis;

    /**
     * 健康系统分值
     */
    private String systemScore;

    /**
     * 创建者
     */
    private String createBy;

    /**
     * 创建时间
     */
    private LocalDateTime createTime;

    /**
     * 更新者
     */
    private String updateBy;

    /**
     * 更新时间
     */
    private LocalDateTime updateTime;

    /**
     * 备注
     */
    private String remark;

}
