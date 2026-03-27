package com.zlt.aps.lh.strategy.balance;

import com.zlt.aps.lh.api.dto.ScheduleContext;
import com.zlt.aps.lh.api.enums.ShiftEnum;

/**
 * 换模均衡策略接口
 * 用于控制早/中班换模次数，均衡分配换模负载
 *
 * 约束条件：
 * 1. 每日换模最多15台（不含干冰清洗）
 * 2. 早班最多8台
 * 3. 中班最多7台
 * 4. 换模集中在早班和中班，不能出现在夜班
 * 5. 收尾时间在20:00到次日6:00不换模
 * 6. 早班/中班换模次数要均衡
 *
 * @author aps-lh
 * @date 2026-03-27
 */
public interface IMoldChangeBalanceStrategy {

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
     * 分配换模班次
     *
     * @param machineCode 机台编号
     * @param context     排程上下文
     * @return 分配的班次（null表示无法分配）
     */
    ShiftEnum assignMoldChangeShift(String machineCode, ScheduleContext context);

    /**
     * 检查是否可以安排换模
     *
     * @param shift   班次
     * @param context 排程上下文
     * @return true-可以安排
     */
    boolean canAssignMoldChange(ShiftEnum shift, ScheduleContext context);

    /**
     * 检查总换模次数是否超限
     *
     * @param context 排程上下文
     * @return true-超限
     */
    boolean isTotalMoldChangeExceeded(ScheduleContext context);

    /**
     * 获取当前班次换模次数
     *
     * @param shift   班次
     * @param context 排程上下文
     * @return 换模次数
     */
    int getMoldChangeCount(ShiftEnum shift, ScheduleContext context);
}
