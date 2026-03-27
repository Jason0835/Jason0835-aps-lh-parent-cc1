package com.zlt.aps.lh.strategy.matching;

import com.zlt.aps.lh.api.dto.ScheduleContext;

import java.util.List;

/**
 * 机台匹配策略接口
 * 用于为新SKU匹配最优的可用机台
 *
 * 匹配规则：
 * 1. 模具与机台兼容性：模具直径、模具数量
 * 2. 资源占用：检查模具是否被其他计划占用（共用模）
 * 3. 状态约束：机台与模具必须处于"可用"状态
 * 4. 优化目标：减少换模次数
 *
 * @author aps-lh
 * @date 2026-03-27
 */
public interface IMachineMatchStrategy {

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
     * 匹配可用机台
     *
     * @param skuCode  SKU编码
     * @param context  排程上下文
     * @return 候选机台列表（按优先级排序）
     */
    List<String> matchAvailableMachines(String skuCode, ScheduleContext context);

    /**
     * 选择最优机台
     * 从候选机台中选择最优的一个
     *
     * @param candidateMachines 候选机台列表
     * @param context           排程上下文
     * @return 最优机台编号
     */
    String selectBestMachine(List<String> candidateMachines, ScheduleContext context);

    /**
     * 检查机台是否可用
     *
     * @param machineCode 机台编号
     * @param context     排程上下文
     * @return true-可用
     */
    boolean isMachineAvailable(String machineCode, ScheduleContext context);
}
