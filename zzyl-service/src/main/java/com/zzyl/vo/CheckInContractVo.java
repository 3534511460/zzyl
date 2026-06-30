package com.zzyl.vo;

import io.swagger.annotations.ApiModel;
import lombok.Data;

import java.time.LocalDateTime;

@Data
@ApiModel(description = "合同信息")
public class CheckInContractVo {

    private Long id; // 报警数据id
    private String name; // 合同名称
    private LocalDateTime signDate; // 签约时间
    private String memberName; // 丙方名称
    private String memberPhone; // 丙方手机号
    private String pdfUrl; // 合同pdf文件地址

    private LocalDateTime createTime; // 创建时间
    private LocalDateTime updateTime; // 修改时间
    private Long createBy; // 创建者
    private Long updateBy; // 更新者
    private String creator; // 创建人名称
    private String updater; // 更新人名称
    private String remark; // 备注
}


