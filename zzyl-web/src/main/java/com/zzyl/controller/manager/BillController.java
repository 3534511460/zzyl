package com.zzyl.controller.manager;

import com.zzyl.base.PageBean;
import com.zzyl.base.ResponseResult;
import com.zzyl.dto.BillPageQueryDto;
import com.zzyl.dto.PrepaidRechargeRecordDto;
import com.zzyl.entity.Bill;
import com.zzyl.entity.Balance;
import com.zzyl.service.BalanceService;
import com.zzyl.service.BillService;
import com.zzyl.service.PrepaidRechargeRecordService;
import com.zzyl.vo.BillVo;
import com.zzyl.vo.PrepaidRechargeRecordVo;
import io.swagger.annotations.Api;
import io.swagger.annotations.ApiOperation;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

@Api(tags = "账单管理")
@RestController
@RequestMapping("/bill")
public class BillController {

    @Autowired
    private BillService billService;
    @Autowired
    private BalanceService balanceService;
    @Autowired
    private PrepaidRechargeRecordService prepaidRechargeRecordService;

    @ApiOperation("分页查询账单")
    @GetMapping("/page/")
    public ResponseResult<PageBean<BillVo>> pageBill(BillPageQueryDto dto) {
        PageBean<BillVo> arrears = billService.pageBillForAdmin(dto);
        return ResponseResult.success(arrears);
    }

    @ApiOperation("分页查询欠费账单")
    @GetMapping("/arrears/")
    public ResponseResult<PageBean<BillVo>> pageQueryArrearsBill(BillPageQueryDto dto) {
        PageBean<BillVo> arrears = billService.pageQueryArrearsBill(dto);
        return ResponseResult.success(arrears);
    }

    @GetMapping("/prepaidRechargeRecord/page")
    @ApiOperation("分页查询充值记录")
    public ResponseResult<PageBean<PrepaidRechargeRecordVo>> pagePrepaidRecharge(BillPageQueryDto dto) {
        return ResponseResult.success(prepaidRechargeRecordService.pageQuery(dto));
    }

    @GetMapping("/balance/")
    @ApiOperation("分页查询余额")
    public ResponseResult<PageBean<Balance>> pageBalance(BillPageQueryDto dto) {
        return ResponseResult.success(balanceService.pageQuery(dto));
    }

    @PostMapping("/payRecord")
    @ApiOperation("账单支付")
    public ResponseResult<Void> payRecord(@RequestBody BillVo billVo) {
        billService.payRecord(billVo);
        return ResponseResult.success();
    }

    @PostMapping
    @ApiOperation("创建账单")
    public ResponseResult<Void> createBill(@RequestBody Bill bill) {
        billService.save(bill);
        return ResponseResult.success();
    }

    @PutMapping("/cancel/{id}")
    @ApiOperation("取消账单")
    public ResponseResult<Void> cancelBill(@PathVariable Long id) {
        Bill bill = new Bill();
        bill.setId(id);
        bill.setTransactionStatus(2);
        billService.updateById(bill);
        return ResponseResult.success();
    }

    @GetMapping("/{id}")
    @ApiOperation("账单详情")
    public ResponseResult<BillVo> billDetail(@PathVariable Long id) {
        return ResponseResult.success(billService.getBillById(id));
    }

    @PostMapping("/prepaidRechargeRecord")
    @ApiOperation("创建充值记录")
    public ResponseResult<Void> createRecharge(@RequestBody PrepaidRechargeRecordDto dto) {
        prepaidRechargeRecordService.createRecharge(dto);
        return ResponseResult.success();
    }

    @GetMapping("/retreatSettlement")
    @ApiOperation("退住结算")
    public ResponseResult<String> retreatSettlement() {
        return ResponseResult.success();
    }
}
