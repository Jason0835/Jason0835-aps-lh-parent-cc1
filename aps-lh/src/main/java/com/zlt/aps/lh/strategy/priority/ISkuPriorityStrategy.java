package com.zlt.aps.lh.strategy.priority;

import com.zlt.aps.lh.api.dto.ScheduleContext;

import java.util.List;

/**
 * SKU排产优先级策略接口
 * 用于确定各SKU在排程顺序上的优先程度
 *
 * 排序规则：
 * 1. 有发货要求的优先（周程滚动调整有锁定上机日期）
 * 2. 延误上机的优先（延误越久越优先上机）
 * 3. 未来5天（可配置）结构要收尾的，该结构下的SKU收尾日越晚的优先上机
 * 4. 供应链优先级（高优先级->周期排产->中优先级->搭配排产）
 *
 * @author aps-lh
 * @date 2026-03-27
 */
public interface ISkuPriorityStrategy {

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
     * 对SKU列表进行优先级排序
     *
     * @param skuCodes SKU编码列表
     * @param context  排程上下文
     * @return 排序后的SKU编码列表（优先级高的在前）
     */
    List<String> sortByPriority(List<String> skuCodes, ScheduleContext context);

    /**
     * 计算SKU优先级分数
     *
     * @param skuCode SKU编码
     * @param context 排程上下文
     * @return 优先级分数（越大优先级越高）
     */
    int calculatePriorityScore(String skuCode, ScheduleContext context);
}
