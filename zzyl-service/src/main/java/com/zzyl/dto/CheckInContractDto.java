package com.zzyl.dto;

import com.fasterxml.jackson.annotation.JsonFormat;
import io.swagger.annotations.ApiModel;
import lombok.Data;

import java.time.LocalDateTime;

@Data
@ApiModel(description = "合同信息")
public class CheckInContractDto {

    private Long id;//主键
    private String name; // 合同名称
    @JsonFormat(pattern = "yyyy-MM-dd HH:mm:ss")
    private LocalDateTime signDate; // 签约时间
    private String memberName; // 丙方名称
    private String memberPhone; // 丙方手机号
    private String pdfUrl; // 合同pdf文件地址
    private String remark;//备注
}


