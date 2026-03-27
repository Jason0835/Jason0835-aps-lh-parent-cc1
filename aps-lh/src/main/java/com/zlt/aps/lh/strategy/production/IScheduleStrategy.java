package com.zlt.aps.lh.strategy.production;

import com.zlt.aps.lh.api.dto.ScheduleContext;
import com.zlt.aps.lh.api.enums.StepResultEnum;

/**
 * 排产策略接口
 * 用于处理续作规格排产和新增规格排产的不同策略
 *
 * @author aps-lh
 * @date 2026-03-27
 */
public interface IScheduleStrategy {

    /**
     * 获取策略标识
     *
     * @return 策略标识
     */
    String getStrategyCode();

    /**
     * 获取策略名称
     *
     * @return 策略名称
     */
    String getStrategyName();

    /**
     * 执行排产策略
     *
     * @param context 排程上下文
     * @return 执行结果
     */
    StepResultEnum execute(ScheduleContext context);

    /**
     * 策略是否适用于当前上下文
     *
     * @param context 排程上下文
     * @return true-适用
     */
    boolean isApplicable(ScheduleContext context);

    /**
     * 获取策略优先级（数字越小优先级越高）
     *
     * @return 优先级
     */
    int getPriority();
}
