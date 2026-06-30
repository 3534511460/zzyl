package com.zzyl.dto;

import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.io.Serializable;

/**
 * 健康评估实体类
 */
@Data
@NoArgsConstructor
@AllArgsConstructor
public class HealthAssessmentDto implements Serializable {

    private Integer pageNum;
    private Integer pageSize;

    private String elderName; //老人姓名
    private String idCard; //身份证
    private String institution; //体检机构

    private String pdfStr; //pdf文件内容
}
