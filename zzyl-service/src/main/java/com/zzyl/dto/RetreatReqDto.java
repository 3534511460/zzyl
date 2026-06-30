package com.zzyl.dto;

import lombok.Data;

import java.time.LocalDateTime;

@Data
public class RetreatReqDto {

    private Long id;//主键
    private String retreatCode; // 退住编码
    private String name; // 老人姓名
    private String idCardNo; // 身份证号
    private LocalDateTime startTime; // 开始时间
    private LocalDateTime endTime; // 结束时间
    private Integer pageNum; // 当前页
    private Integer pageSize; // 每页条数
    private String remark;//备注
}
