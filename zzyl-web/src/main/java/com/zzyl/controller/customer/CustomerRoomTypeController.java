package com.zzyl.controller.customer;

import com.zzyl.base.ResponseResult;
import com.zzyl.entity.RoomType;
import com.zzyl.service.RoomTypeService;
import io.swagger.annotations.Api;
import io.swagger.annotations.ApiOperation;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import java.util.List;

@RestController
@RequestMapping("/customer/roomTypes")
@Api(tags = "客户房型管理")
public class CustomerRoomTypeController {

    @Autowired
    private RoomTypeService roomTypeService;

    @GetMapping
    @ApiOperation("根据状态查询房型")
    public ResponseResult<List<RoomType>> findRoomTypeListByStatus(Integer status) {
        List<RoomType> roomTypeList = roomTypeService.lambdaQuery().eq(RoomType::getStatus, status).list();
        return ResponseResult.success(roomTypeList);
    }
}
