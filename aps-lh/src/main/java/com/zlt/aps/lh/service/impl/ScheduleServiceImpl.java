package com.zlt.aps.lh.service.impl;

import com.zlt.aps.lh.api.dto.ScheduleContext;
import com.zlt.aps.lh.api.enums.ScheduleStatusEnum;
import com.zlt.aps.lh.api.enums.StepResultEnum;
// import com.zlt.aps.lh.chain.DataValidationChainBuilder;
// import com.zlt.aps.lh.decorator.ScheduleLogDecorator;
// import com.zlt.aps.lh.decorator.ScheduleStepLogDecorator;
import com.zlt.aps.lh.engine.core.AbstractScheduleEngine;
import com.zlt.aps.lh.engine.core.VulcanizationScheduleEngine;
import com.zlt.aps.lh.observer.ScheduleEventPublisher;
import com.zlt.aps.lh.service.IScheduleService;
import lombok.extern.slf4j.Slf4j;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.Date;

/**
 * 硫化排程服务实现类
 *
 * @author aps-lh
 * @date 2026-03-27
 */
@Slf4j
@Service
public class ScheduleServiceImpl implements IScheduleService {

    @Autowired
    private VulcanizationScheduleEngine vulcanizationScheduleEngine;

    // @Autowired
    // private DataValidationChainBuilder validationChainBuilder;

    @Autowired
    private ScheduleEventPublisher eventPublisher;

    @Override
    public ScheduleContext executeSchedule(String factoryCode, Date scheduleDate) {
        // 创建排程上下文
        ScheduleContext context = new ScheduleContext();
        context.setFactoryCode(factoryCode);
        context.setScheduleDate(scheduleDate != null ? scheduleDate : getDefaultScheduleDate());
        context.setBatchNo(generateBatchNo());

        // 初始化校验链（注入排程引擎）
        // TODO: 待实现 DataValidationChainBuilder
        // validationChainBuilder.setScheduleEngine(vulcanizationScheduleEngine);

        // 执行排程
        executeSchedule(context);

        return context;
    }

    @Override
    public StepResultEnum executeSchedule(ScheduleContext context) {
        // 暂时移除装饰器，直接使用基础引擎
        // TODO: 修复装饰器类的访问权限问题后恢复
        AbstractScheduleEngine engine = vulcanizationScheduleEngine;

        // 发布排程开始事件
        eventPublisher.publishScheduleStart(context.getBatchNo(), "开始执行硫化排程");

        // 执行排程
        StepResultEnum result = engine.execute(context);

        // 发布排程完成/失败事件
        if (result == StepResultEnum.SUCCESS) {
            eventPublisher.publishScheduleComplete(context.getBatchNo(), "硫化排程执行成功");
        } else {
            eventPublisher.publishScheduleFailed(context.getBatchNo(), "硫化排程执行失败");
        }

        return result;
    }

    @Override
    public ScheduleContext getScheduleResult(String batchNo) {
        // TODO: 从数据库查询排程结果
        ScheduleContext context = new ScheduleContext();
        context.setBatchNo(batchNo);
        context.setScheduleStatus(ScheduleStatusEnum.SCHEDULED);
        return context;
    }

    @Override
    public boolean releaseSchedule(String batchNo) {
        // TODO: 发布排程结果到MES
        log.info("发布排程结果到MES, 批次号: {}", batchNo);
        return true;
    }

    @Override
    public StepResultEnum adjustSchedule(String batchNo, ScheduleContext context) {
        // TODO: 实现排程调整逻辑
        log.info("调整排程, 批次号: {}", batchNo);
        return StepResultEnum.SUCCESS;
    }

    /**
     * 获取默认排程日期（T+2日）
     */
    private Date getDefaultScheduleDate() {
        java.util.Calendar cal = java.util.Calendar.getInstance();
        cal.add(java.util.Calendar.DAY_OF_MONTH, 2);
        return cal.getTime();
    }

    /**
     * 生成批次号
     * 规则：LHPC+年月日+3位流水号
     */
    private String generateBatchNo() {
        java.text.SimpleDateFormat sdf = new java.text.SimpleDateFormat("yyyyMMdd");
        String dateStr = sdf.format(new Date());
        int seq = (int) (Math.random() * 900) + 100;
        return "LHPC" + dateStr + seq;
    }
}
