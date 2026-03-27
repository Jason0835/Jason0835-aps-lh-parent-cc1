package com.zlt.aps.lh.strategy.production;

import com.zlt.aps.lh.api.dto.ScheduleContext;
import com.zlt.aps.lh.api.enums.StepResultEnum;
import lombok.extern.slf4j.Slf4j;

/**
 * 排产策略抽象基类
 * 提供通用方法实现
 *
 * @author aps-lh
 * @date 2026-03-27
 */
@Slf4j
public abstract class AbstractScheduleStrategy implements IScheduleStrategy {

    @Override
    public boolean isApplicable(ScheduleContext context) {
        // 默认适用，子类可覆盖
        return true;
    }

    @Override
    public int getPriority() {
        // 默认优先级为100，子类可覆盖
        return 100;
    }

    /**
     * 记录排产日志
     *
     * @param context 排程上下文
     * @param message 日志消息
     */
    protected void logSchedule(ScheduleContext context, String message) {
        log.info("[排产策略-{}] 批次号:{}, {}", getStrategyName(), context.getBatchNo(), message);
    }

    /**
     * 记录排产警告
     *
     * @param context 排程上下文
     * @param message 警告消息
     */
    protected void warnSchedule(ScheduleContext context, String message) {
        log.warn("[排产策略-{}] 批次号:{}, {}", getStrategyName(), context.getBatchNo(), message);
        context.addWarning(message);
    }
}
