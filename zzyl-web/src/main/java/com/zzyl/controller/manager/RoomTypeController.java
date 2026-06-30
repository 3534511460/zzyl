package com.zzyl.controller.manager;

import com.zzyl.base.ResponseResult;
import com.zzyl.dto.RoomTypeDto;
import com.zzyl.entity.RoomType;
import com.zzyl.service.RoomTypeService;
import com.zzyl.vo.RoomTypeVo;
import io.swagger.annotations.Api;
import io.swagger.annotations.ApiOperation;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/roomTypes")
@Api(tags = "房型管理")
public class RoomTypeController {

    @Autowired
    private RoomTypeService roomTypeService;

    @GetMapping
    @ApiOperation("获取所有房型")
    public ResponseResult<List<RoomTypeVo>> getAll() {
        return ResponseResult.success(roomTypeService.getAllRoomTypes());
    }

    @GetMapping("/status")
    @ApiOperation("根据状态获取房型")
    public ResponseResult<List<RoomType>> getByStatus(Integer status) {
        return ResponseResult.success(roomTypeService.getByStatus(status));
    }

    @GetMapping("/typeName")
    @ApiOperation("根据名称获取房型")
    public ResponseResult<List<RoomType>> getByTypeName(String typeName) {
        return ResponseResult.success(roomTypeService.getByTypeName(typeName));
    }

    @GetMapping("/{id}")
    @ApiOperation("获取房型详情")
    public ResponseResult<RoomTypeVo> getById(@PathVariable Long id) {
        return ResponseResult.success(roomTypeService.getRoomTypeById(id));
    }

    @PutMapping("/{id}/status/{status}")
    @ApiOperation("修改房型状态")
    public ResponseResult<Void> updateStatus(@PathVariable Long id, @PathVariable Integer status) {
        roomTypeService.updateStatus(id, status);
        return ResponseResult.success();
    }

    @PostMapping
    @ApiOperation("添加房型")
    public ResponseResult<Void> add(@RequestBody RoomTypeDto dto) {
        roomTypeService.addRoomType(dto);
        return ResponseResult.success();
    }

    @PutMapping("/{id}")
    @ApiOperation("修改房型")
    public ResponseResult<Void> update(@PathVariable Long id, @RequestBody RoomTypeDto dto) {
        roomTypeService.updateRoomType(id, dto);
        return ResponseResult.success();
    }

    @DeleteMapping("/{id}")
    @ApiOperation("删除房型")
    public ResponseResult<Void> delete(@PathVariable Long id) {
        roomTypeService.deleteRoomType(id);
        return ResponseResult.success();
    }
}
