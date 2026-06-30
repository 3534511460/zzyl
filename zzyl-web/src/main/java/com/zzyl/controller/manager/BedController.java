package com.zzyl.controller.manager;

import com.zzyl.base.ResponseResult;
import com.zzyl.dto.BedDto;
import com.zzyl.entity.Bed;
import com.zzyl.service.BedService;
import com.zzyl.vo.BedVo;
import io.swagger.annotations.Api;
import io.swagger.annotations.ApiOperation;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/bed")
@Api(tags = "床位管理")
@Slf4j
@RequiredArgsConstructor
public class BedController {

    private final BedService bedService;

    @GetMapping("/read/room/{id}")
    @ApiOperation("获取房间所有床位")
    public ResponseResult<List<Bed>> getBedsByRoomId(@PathVariable Long id) {
        return ResponseResult.success(bedService.getBedsByRoomId(id));
    }

    @GetMapping("/read/{id}")
    @ApiOperation("获取床位详情")
    public ResponseResult<BedVo> getBedById(@PathVariable Long id) {
        return ResponseResult.success(bedService.getBedById(id));
    }

    @PostMapping("/create")
    @ApiOperation("添加床位")
    public ResponseResult<Void> addBed(@RequestBody BedDto bedDto) {
        bedService.addBed(bedDto);
        return ResponseResult.success();
    }

    @PutMapping("/update")
    @ApiOperation("更新床位")
    public ResponseResult<Void> updateBed(@RequestBody BedDto bedDto) {
        bedService.updateBed(bedDto);
        return ResponseResult.success();
    }

    @DeleteMapping("/delete/{id}")
    @ApiOperation("删除床位")
    public ResponseResult<Void> deleteBed(@PathVariable Long id) {
        bedService.deleteBed(id);
        return ResponseResult.success();
    }
}
