package com.zzyl.dto;

import io.swagger.annotations.ApiModel;
import lombok.Data;
import org.springframework.format.annotation.DateTimeFormat;

import java.time.LocalDateTime;

@Data
@ApiModel("退租查询请求参数")
public class RetreatPageQueryDto {
    private String elderName;
    private String elderIdCardNo;
    @DateTimeFormat(pattern = "yyyy-MM-dd HH:mm:ss")
    private LocalDateTime retreatStartTime;
    @DateTimeFormat(pattern = "yyyy-MM-dd HH:mm:ss")
    private LocalDateTime retreatEndTime;
    private Integer pageNum;
    private Integer pageSize;
}