package com.zzyl.controller.manager;

import com.zzyl.base.ResponseResult;
import com.zzyl.dto.RefundVoucherDto;
import com.zzyl.entity.RetreatBill;
import com.zzyl.service.RetreatBillService;
import io.swagger.annotations.Api;
import io.swagger.annotations.ApiOperation;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/retreat_bills")
@Api(tags = "退住账单管理")
public class RetreatBillController {

    @Autowired
    private RetreatBillService retreatBillService;

    @PutMapping("/uploadRefundVoucher")
    @ApiOperation("上传退款凭证")
    public ResponseResult<Void> uploadRefundVoucher(@RequestBody RefundVoucherDto dto) {
        RetreatBill bill = retreatBillService.lambdaQuery()
                .eq(RetreatBill::getElderId, dto.getElderId())
                .one();
        if (bill != null) {
            bill.setRefundVoucherUrl(dto.getRefundVoucherUrl());
            bill.setTradingChannel(dto.getTradingChannel());
            retreatBillService.updateById(bill);
        }
        return ResponseResult.success();
    }

    @GetMapping
    @ApiOperation("查询退住账单")
    public ResponseResult<RetreatBill> getByRetreatId(Long retreatId) {
        return ResponseResult.success(retreatBillService.lambdaQuery()
                .eq(RetreatBill::getRetreatId, retreatId).one());
    }
}
