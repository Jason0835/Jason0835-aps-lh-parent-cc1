package com.zlt.aps.lh.strategy.production;

import com.zlt.aps.lh.api.dto.ScheduleContext;
import com.zlt.aps.lh.api.enums.StepResultEnum;
import lombok.extern.slf4j.Slf4j;
import org.springframework.stereotype.Component;

/**
 * 续作规格排产策略
 * 处理前日延续生产的SKU，进行产能分配、胎胚库存匹配与降模处理
 *
 * 场景：机台K1101，SKU1标准日产48条，T日需求量48条，可满产，则SKU1延续生产
 *
 * @author aps-lh
 * @date 2026-03-27
 */
@Slf4j
@Component
public class ContinuousScheduleStrategy extends AbstractScheduleStrategy {

    @Override
    public String getStrategyCode() {
        return "CONTINUOUS_SCHEDULE";
    }

    @Override
    public String getStrategyName() {
        return "续作规格排产策略";
    }

    @Override
    public int getPriority() {
        return 10;
    }

    @Override
    public boolean isApplicable(ScheduleContext context) {
        // 有续作SKU时适用
        return context.getContinuousSkus() != null && !context.getContinuousSkus().isEmpty();
    }

    @Override
    public StepResultEnum execute(ScheduleContext context) {
        logSchedule(context, "开始执行续作规格排产");

        try {
            // TODO: 实现续作规格排产逻辑
            // 1. 换活字块排产：匹配同胎胚/模具SKU，计算开产时间（避开清洗计划）
            // 2. 续作收尾判定：再次确认SKU是否为收尾状态，分配待排产量
            // 3. 班次计量分配：按「夜班→早班→中班」顺序分配产能
            // 4. 胎胚库存调整：根据库存上限调整计划量（收尾SKU优先匹配库存）
            // 5. 降模排产：若产能不足，优先让胶囊使用次数少的机台下机

            logSchedule(context, "续作规格排产执行完成");
            return StepResultEnum.SUCCESS;

        } catch (Exception e) {
            log.error("[续作规格排产策略] 执行异常", e);
            context.addError("续作规格排产执行失败: " + e.getMessage());
            return StepResultEnum.FAILED;
        }
    }
}
