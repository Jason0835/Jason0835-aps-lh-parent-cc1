package com.zlt.aps.lh.strategy.balance;

import com.zlt.aps.lh.api.dto.ScheduleContext;
import com.zlt.aps.lh.api.enums.ShiftEnum;

import java.util.List;

/**
 * 首检均衡策略接口
 * 用于平衡早/中班首检操作负载
 *
 * 约束条件：
 * 1. 首检任务来源：换模、喷砂清洗、机台保养、机台维修（不含干冰清洗）
 * 2. 中班时间窗口：14:00-20:00（需容纳换模+首检）
 * 3. 每个班首检次数限制：每班不超过5台
 *
 * @author aps-lh
 * @date 2026-03-27
 */
public interface IFirstInspectionBalanceStrategy {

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
     * 分配首检任务到班次
     *
     * @param taskIds  需首检的任务ID列表
     * @param context  排程上下文
     * @return 分配结果 Map<tdoo机器tdooID, 班次>
     */
    java.util.Map<String, ShiftEnum> assignFirstInspectionShift(List<String> taskIds, ScheduleContext context);

    /**
     * 检查班次是否可以安排首检
     *
     * @param shift   班次
     * @param context 排程上下文
     * @return true-可以安排
     */
    boolean canAssignFirstInspection(ShiftEnum shift, ScheduleContext context);

    /**
     * 获取当前班次首检次数
     *
     * @param shift   班次
     * @param context 排程上下文
     * @return 首检次数
     */
    int getFirstInspectionCount(ShiftEnum shift, ScheduleContext context);
}
