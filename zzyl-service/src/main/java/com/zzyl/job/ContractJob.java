package com.zzyl.job;

import com.zzyl.service.ContractService;
import lombok.extern.slf4j.Slf4j;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Component;

/**
 * 合同状态更新任务
 */
@Slf4j
@Component
public class ContractJob {

    @Autowired
    private ContractService contractService;

    /**
     * 合同状态更新，每小时执行一次
     */
    //@Scheduled(cron = "0 0 0/1 * * ? ")
    public void contractJob() {

    }

}
