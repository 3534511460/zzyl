package com.zzyl.controller.manager;

import com.zzyl.base.ResponseResult;
import com.zzyl.dto.FloorDto;
import com.zzyl.entity.Floor;
import com.zzyl.service.FloorService;
import com.zzyl.vo.FloorVo;
import io.swagger.annotations.Api;
import io.swagger.annotations.ApiOperation;
import lombok.extern.slf4j.Slf4j;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@Slf4j
@RestController
@RequestMapping("/floor")
@Api(tags = "楼层管理")
public class FloorController {

    @Autowired
    private FloorService floorService;

    @GetMapping("/getAll")
    @ApiOperation(value = "获取所有楼层")
    public ResponseResult<List<Floor>> getAllFloors() {
        List<Floor> allFloors = floorService.lambdaQuery().orderByAsc(Floor::getCode).list();
        return ResponseResult.success(allFloors);
    }

    @ApiOperation("查询所有楼层")
    @GetMapping("/getAllFloorsWithDevice")
    public ResponseResult<List<Floor>> getAllFloorsWithDevice() {
        List<Floor> allFloors = floorService.lambdaQuery().orderByAsc(Floor::getCode).list();
        return ResponseResult.success(allFloors);
    }

    @GetMapping("/getAllFloorsWithNur")
    @ApiOperation(value = "获取所有楼层-包含负责老人")
    public ResponseResult<List<FloorVo>> getAllFloorsWithNur() {
        List<FloorVo> list = floorService.getAllFloorsWithNur();
        return ResponseResult.success(list);
    }

    @GetMapping("/getAllWithRoomAndBed")
    @ApiOperation(value = "获取所有楼层-包含房间和床位")
    public ResponseResult<List<FloorVo>> getAllWithRoomAndBed() {
        List<FloorVo> list = floorService.getAllWithRoomAndBed();
        return ResponseResult.success(list);
    }

    @GetMapping("/get/{id}")
    @ApiOperation("获取楼层")
    public ResponseResult<Floor> getFloor(@PathVariable Long id) {
        return ResponseResult.success(floorService.getById(id));
    }

    @PostMapping("/add")
    @ApiOperation("添加楼层")
    public ResponseResult<Void> addFloor(@RequestBody FloorDto floorDto) {
        floorService.addFloor(floorDto);
        return ResponseResult.success();
    }

    @DeleteMapping("/delete/{id}")
    @ApiOperation("删除楼层")
    public ResponseResult<Void> deleteFloor(@PathVariable Long id) {
        floorService.deleteFloor(id);
        return ResponseResult.success();
    }

    @PutMapping("/update")
    @ApiOperation("更新楼层")
    public ResponseResult<Void> updateFloor(@RequestBody FloorDto floorDto) {
        floorService.updateFloor(floorDto);
        return ResponseResult.success();
    }


}
