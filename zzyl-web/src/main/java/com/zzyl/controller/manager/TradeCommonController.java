package com.zzyl.controller.manager;

import cn.hutool.core.bean.BeanUtil;
import com.zzyl.base.ResponseResult;
import com.zzyl.service.RefundRecordService;
import com.zzyl.service.TradingService;
import com.zzyl.vo.RefundRecordVo;
import io.swagger.annotations.Api;
import io.swagger.annotations.ApiOperation;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/trade-common-feign")
@Api(tags = "交易退款管理")
public class TradeCommonController {

    @Autowired
    private RefundRecordService refundRecordService;
    @Autowired
    private TradingService tradingService;

    @PostMapping("/query-refund-record")
    @ApiOperation("查询退款记录")
    public ResponseResult<?> queryRefundRecord() {
        return ResponseResult.success(refundRecordService.list());
    }

    @GetMapping("/query-refund")
    @ApiOperation("查询退款详情")
    public ResponseResult<RefundRecordVo> queryRefund(Long id) {
        return ResponseResult.success(BeanUtil.toBean(refundRecordService.getById(id), RefundRecordVo.class));
    }

    @PostMapping("/refund")
    @ApiOperation("申请退款")
    public ResponseResult<Void> refund(@RequestBody Object params) {
        return ResponseResult.success();
    }
}
