package com.zlt.aps.lh.strategy.capacity;

import com.zlt.aps.lh.api.dto.ScheduleContext;

import java.util.Date;

/**
 * 产能计算策略接口
 * 用于计算SKU的班产量、日产量等
 *
 * 计算公式：
 * - 日单模产能 = 24小时/硫化时间
 * - 日硫化量 = 日单模产能*2（双模）
 * - 硫化班产 = (班次时间-非生产作业时间)/硫化时间 向下取整 * 模数
 *
 * @author aps-lh
 * @date 2026-03-27
 */
public interface ICapacityCalcStrategy {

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
     * 计算SKU班产量
     *
     * @param skuCode  SKU编码
     * @param shiftCode 班次代码
     * @param context  排程上下文
     * @return 班产量
     */
    int calculateShiftCapacity(String skuCode, String shiftCode, ScheduleContext context);

    /**
     * 计算SKU日产量
     *
     * @param skuCode SKU编码
     * @param context 排程上下文
     * @return 日产量
     */
    int calculateDayCapacity(String skuCode, ScheduleContext context);

    /**
     * 计算首班计划量
     * 新SKU首班的计划量 = 【(首班次结束时间 - 首班次上机时间)/硫化时间】向下取整 * 模数
     *
     * @param skuCode       SKU编码
     * @param startTime     上机时间
     * @param shiftEndTime  班次结束时间
     * @param context       排程上下文
     * @return 首班计划量
     */
    int calculateFirstShiftPlanQty(String skuCode, Date startTime, Date shiftEndTime, ScheduleContext context);

    /**
     * 计算硫化余量
     * 硫化余量 = 月度计划量 - 硫化已完成合格量
     *
     * @param skuCode SKU编码
     * @param context 排程上下文
     * @return 硫化余量
     */
    int calculateRemainingQty(String skuCode, ScheduleContext context);

    /**
     * 计算胎胚可供硫化时长
     * 胎胚库存可供硫化时长 = 胎胚实时库存/硫化机数/单台模数/硫化时间
     *
     * @param skuCode SKU编码
     * @param context 排程上下文
     * @return 可供硫化时长（小时）
     */
    double calculateEmbryoAvailableHours(String skuCode, ScheduleContext context);
}
