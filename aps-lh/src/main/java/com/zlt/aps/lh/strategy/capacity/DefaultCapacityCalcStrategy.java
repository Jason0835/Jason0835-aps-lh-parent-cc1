package com.zlt.aps.lh.strategy.capacity;

import com.zlt.aps.lh.api.dto.ScheduleContext;
import lombok.extern.slf4j.Slf4j;
import org.springframework.stereotype.Component;

import java.util.Date;

/**
 * 默认产能计算策略实现
 *
 * @author aps-lh
 * @date 2026-03-27
 */
@Slf4j
@Component
public class DefaultCapacityCalcStrategy implements ICapacityCalcStrategy {

    private static final int SHIFT_HOURS = 8;
    private static final int SECONDS_PER_HOUR = 3600;

    @Override
    public String getStrategyCode() {
        return "DEFAULT_CAPACITY_CALC";
    }

    @Override
    public String getStrategyName() {
        return "默认产能计算策略";
    }

    @Override
    public int calculateShiftCapacity(String skuCode, String shiftCode, ScheduleContext context) {
        // 获取硫化时间（秒）
        int vulcanizationTime = getSkuVulcanizationTime(skuCode, context);
        if (vulcanizationTime <= 0) {
            log.warn("SKU {} 硫化时间无效: {}", skuCode, vulcanizationTime);
            return 0;
        }

        // 获取非生产作业时间（秒）
        int nonProductiveTime = getNonProductiveTime(shiftCode, context);

        // 计算班产 = (班次时间-非生产作业时间)/硫化时间 向下取整 * 模数
        // 默认双模
        int moldCount = 2;
        int shiftSeconds = SHIFT_HOURS * SECONDS_PER_HOUR;
        int availableSeconds = shiftSeconds - nonProductiveTime;

        int shiftCapacity = (availableSeconds / vulcanizationTime) * moldCount;

        return Math.max(0, shiftCapacity);
    }

    @Override
    public int calculateDayCapacity(String skuCode, ScheduleContext context) {
        int vulcanizationTime = getSkuVulcanizationTime(skuCode, context);
        if (vulcanizationTime <= 0) {
            return 0;
        }

        // 日单模产能 = 24小时/硫化时间
        int daySeconds = 24 * SECONDS_PER_HOUR;
        int singleMoldCapacity = daySeconds / vulcanizationTime;

        // 日硫化量 = 日单模产能*2（双模）
        return singleMoldCapacity * 2;
    }

    @Override
    public int calculateFirstShiftPlanQty(String skuCode, Date startTime, Date shiftEndTime, ScheduleContext context) {
        if (startTime == null || shiftEndTime == null) {
            return 4; // 默认首班4条
        }

        int vulcanizationTime = getSkuVulcanizationTime(skuCode, context);
        if (vulcanizationTime <= 0) {
            return 4;
        }

        // 计算可用时间（毫秒 → 秒）
        long availableMs = shiftEndTime.getTime() - startTime.getTime();
        int availableSeconds = (int) (availableMs / 1000);

        if (availableSeconds <= 0) {
            return 0;
        }

        // 首班计划量 = 可用时间/硫化时间 向下取整 * 模数
        int moldCount = 2;
        int planQty = (availableSeconds / vulcanizationTime) * moldCount;

        return Math.max(0, planQty);
    }

    @Override
    public int calculateRemainingQty(String skuCode, ScheduleContext context) {
        // TODO: 从月生产计划和完成量计算硫化余量
        // 硫化余量 = 月度计划量 - 硫化已完成合格量
        return 0;
    }

    @Override
    public double calculateEmbryoAvailableHours(String skuCode, ScheduleContext context) {
        // TODO: 计算胎胚可供硫化时长
        // 胎胚库存可供硫化时长 = 胎胚实时库存/硫化机数/单台模数/硫化时间
        return 0;
    }

    /**
     * 获取SKU硫化时间（秒）
     */
    private int getSkuVulcanizationTime(String skuCode, ScheduleContext context) {
        // TODO: 从SKU日硫化产能数据获取
        // 临时返回默认值1小时
        return 3600;
    }

    /**
     * 获取非生产作业时间（秒）
     */
    private int getNonProductiveTime(String shiftCode, ScheduleContext context) {
        // TODO: 从配置获取非生产作业时间
        // 包括：就餐时间、点检时间等
        return 0;
    }
}
