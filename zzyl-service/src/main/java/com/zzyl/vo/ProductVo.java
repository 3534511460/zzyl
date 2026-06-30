package com.zzyl.vo;

import cn.hutool.core.annotation.Alias;
import io.swagger.annotations.ApiModel;
import lombok.Data;

@Data
@ApiModel("产品信息响应模型")
public class ProductVo {

    @Alias("productId")
    private String productKey; // 产品的ProductKey,物联网平台产品唯一标识
    @Alias("name")
    private String productName; // 产品名称
}
