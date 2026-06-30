package com.zzyl.vo;

import lombok.Data;

import java.time.LocalDateTime;
import java.util.List;

@Data
public class FloorVo {

    private Long id;
    private String name; // 楼层名称
    private Integer code; // 楼层编号
    private List<RoomVo> roomVoList; // 房间列表

    private LocalDateTime createTime; // 创建时间
    private LocalDateTime updateTime; // 修改时间
    private Long createBy; // 创建者
    private Long updateBy; // 更新者
    private String creator; // 创建人名称
    private String updater; // 更新人名称
    private String remark; // 备注
}
