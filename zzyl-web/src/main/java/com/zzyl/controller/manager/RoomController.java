package com.zzyl.controller.manager;

import cn.hutool.core.bean.BeanUtil;
import com.zzyl.base.ResponseResult;
import com.zzyl.dto.RoomDto;
import com.zzyl.service.RoomService;
import com.zzyl.vo.RoomVo;
import io.swagger.annotations.Api;
import io.swagger.annotations.ApiOperation;
import lombok.extern.slf4j.Slf4j;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@Slf4j
@RestController
@RequestMapping("/room")
@Api(tags = "房间管理")
public class RoomController {

    @Autowired
    private RoomService roomService;

    @GetMapping("/getRoomsByFloorId/{floorId}")
    @ApiOperation("获取楼层所有房间（床位信息）")
    public ResponseResult<List<RoomVo>> getRoomVosByFloorId(@PathVariable Long floorId) {
        List<RoomVo> roomVos = roomService.getRoomVosByFloorId(floorId);
        return ResponseResult.success(roomVos);
    }

    @ApiOperation("获取所有房间（智能床位）")
    @GetMapping("/getRoomsWithDeviceByFloorId/{floorId}")
    public ResponseResult<List<RoomVo>> getRoomsWithDeviceByFloorId(@PathVariable Long floorId) {
        List<RoomVo> roomVos = roomService.getRoomVosWithDeviceByFloorId(floorId);
        return ResponseResult.success(roomVos);
    }

    @GetMapping("/getRoomsWithNurByFloorId/{floorId}")
    @ApiOperation("获取所有房间（负责老人）")
    public ResponseResult<List<RoomVo>> getRoomsWithNurByFloorId(@PathVariable Long floorId) {
        List<RoomVo> roomVos = roomService.getRoomsWithNurByFloorId(floorId);
        return ResponseResult.success(roomVos);
    }

    @PostMapping("/add")
    @ApiOperation("添加房间")
    public ResponseResult<Void> addRoom(@RequestBody RoomDto roomDto) {
        roomService.addRoom(roomDto);
        return ResponseResult.success();
    }

    @DeleteMapping("/delete/{id}")
    @ApiOperation("删除房间")
    public ResponseResult<Void> deleteRoom(@PathVariable Long id) {
        roomService.deleteRoom(id);
        return ResponseResult.success();
    }

    @GetMapping("/get/{id}")
    @ApiOperation("获取房间")
    public ResponseResult<RoomVo> getRoom(@PathVariable Long id) {
        RoomVo roomVo = roomService.getRoom(id);
        return ResponseResult.success(roomVo);
    }

    @PutMapping("/update")
    @ApiOperation("更新房间")
    public ResponseResult<Void> updateRoom(@RequestBody RoomDto roomDto) {
        roomService.updateRoom(roomDto);
        return ResponseResult.success();
    }

    @GetMapping("/getAll")
    @ApiOperation("获取所有房间")
    public ResponseResult<List<RoomVo>> getAll() {
        List<RoomVo> list = BeanUtil.copyToList(roomService.list(), RoomVo.class);
        return ResponseResult.success(list);
    }
}
