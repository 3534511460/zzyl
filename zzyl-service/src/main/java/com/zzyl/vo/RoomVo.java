package com.zzyl.vo;

import io.swagger.annotations.ApiModel;
import lombok.Data;

import java.math.BigDecimal;
import java.time.LocalDateTime;
import java.util.List;

@Data
@ApiModel(description = "房间信息")
public class RoomVo {

    private Long id; // 房间id
    private String code; // 房间编号
    private Integer sort; // 排序
    private String typeName; // 房间类型名称
    private Long floorId; // 楼层id
    private String floorName; // 楼层名称
    private Double occupancyRate; // 入住率
    private Integer totalBeds; // 总床位数
    private Integer occupiedBeds; // 入住床位数
    private Integer status = 0;
    private BigDecimal price; // 床位费用

    private List<BedVo> bedVoList; // 床位列表
    private List<DeviceVo> deviceVos; // 设备列表

    private LocalDateTime createTime; // 创建时间
    private LocalDateTime updateTime; // 修改时间
    private Long createBy; // 创建者
    private Long updateBy; // 更新者
    private String creator; // 创建人名称
    private String updater; // 更新人名称
    private String remark; // 备注
}
