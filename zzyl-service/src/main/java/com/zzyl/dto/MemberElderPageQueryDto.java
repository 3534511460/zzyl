package com.zzyl.dto;

import io.swagger.annotations.ApiModel;
import lombok.Data;

@Data
@ApiModel("客户老人关联实体类")
public class MemberElderPageQueryDto {

    private Long memberId; // 客户id
    private Long elderId; // 老人id

    private Integer pageNum;
    private Integer pageSize;
}


