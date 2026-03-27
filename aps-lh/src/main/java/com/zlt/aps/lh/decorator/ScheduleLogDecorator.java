package com.zlt.aps.lh.decorator;

import com.zlt.aps.lh.api.dto.ScheduleContext;
import com.zlt.aps.lh.api.enums.StepResultEnum;
import com.zlt.aps.lh.engine.core.AbstractScheduleEngine;
import lombok.extern.slf4j.Slf4j;

/**
 * 排程日志装饰器
 * 装饰器模式 - 为排程引擎添加日志增强功能
 *
 * @author aps-lh
 * @date 2026-03-27
 */
@Slf4j
public class ScheduleLogDecorator extends AbstractScheduleEngine {

    private final AbstractScheduleEngine decoratedEngine;

    public ScheduleLogDecorator(AbstractScheduleEngine engine) {
        this.decoratedEngine = engine;
    }

    /**
     * 执行排程（包装日志记录）
     */
    public StepResultEnum executeWithLogging(ScheduleContext context) {
        long startTime = System.currentTimeMillis();
        String batchNo = context.getBatchNo();

        log.info("==================== 排程开始 ====================");
        log.info("批次号: {}", batchNo);
        log.info("排程日期: {}", context.getScheduleDate());
        log.info("开始时间: {}", new java.util.Date());

        try {
            StepResultEnum result = decoratedEngine.execute(context);

            long endTime = System.currentTimeMillis();
            long duration = endTime - startTime;

            log.info("==================== 排程结束 ====================");
            log.info("批次号: {}", batchNo);
            log.info("执行结果: {}", result.getDesc());
            log.info("执行耗时: {} ms ({} 秒)", duration, duration / 1000);
            log.info("错误数量: {}", context.getErrorMessages().size());
            log.info("警告数量: {}", context.getWarningMessages().size());

            // 打印错误信息
            if (context.hasError()) {
                log.error("======= 错误信息 =======");
                for (String error : context.getErrorMessages()) {
                    log.error(error);
                }
            }

            // 打印警告信息
            if (!context.getWarningMessages().isEmpty()) {
                log.warn("======= 警告信息 =======");
                for (String warning : context.getWarningMessages()) {
                    log.warn(warning);
                }
            }

            return result;

        } catch (Exception e) {
            long endTime = System.currentTimeMillis();
            long duration = endTime - startTime;

            log.error("==================== 排程异常 ====================");
            log.error("批次号: {}", batchNo);
            log.error("异常信息: {}", e.getMessage());
            log.error("执行耗时: {} ms", duration);

            throw e;
        }
    }

    @Override
    public StepResultEnum step41_PreValidation(ScheduleContext context) {
        return decoratedEngine.step41_PreValidation(context);
    }

    @Override
    public StepResultEnum step42_DataInitialization(ScheduleContext context) {
        return decoratedEngine.step42_DataInitialization(context);
    }

    @Override
    public StepResultEnum step43_SkuCollection(ScheduleContext context) {
        return decoratedEngine.step43_SkuCollection(context);
    }

    @Override
    public StepResultEnum step44_ContinuousSchedule(ScheduleContext context) {
        return decoratedEngine.step44_ContinuousSchedule(context);
    }

    @Override
    public StepResultEnum step45_NewSchedule(ScheduleContext context) {
        return decoratedEngine.step45_NewSchedule(context);
    }

    @Override
    public StepResultEnum step46_ResultValidationAndSave(ScheduleContext context) {
        return decoratedEngine.step46_ResultValidationAndSave(context);
    }
}
