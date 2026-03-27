package com.zlt.aps.lh.strategy.production;

import com.zlt.aps.lh.api.dto.ScheduleContext;
import com.zlt.aps.lh.api.enums.StepResultEnum;
import lombok.extern.slf4j.Slf4j;
import org.springframework.stereotype.Component;

/**
 * 新增规格排产策略
 * 对新SKU进行优先级排序、机台匹配、换模均衡、首检均衡与开产时间计算
 *
 * @author aps-lh
 * @date 2026-03-27
 */
@Slf4j
@Component
public class NewScheduleStrategy extends AbstractScheduleStrategy {

    @Override
    public String getStrategyCode() {
        return "NEW_SCHEDULE";
    }

    @Override
    public String getStrategyName() {
        return "新增规格排产策略";
    }

    @Override
    public int getPriority() {
        return 20;
    }

    @Override
    public boolean isApplicable(ScheduleContext context) {
        // 有新增SKU时适用
        return context.getNewSkus() != null && !context.getNewSkus().isEmpty();
    }

    @Override
    public StepResultEnum execute(ScheduleContext context) {
        logSchedule(context, "开始执行新增规格排产");

        try {
            // TODO: 实现新增规格排产逻辑
            // 1. 按发货锁定/生产延误等优先级排序新增SKU
            // 2. 筛选可用机台，匹配模具/胶囊，生成候选机台列表
            // 3. 优先匹配试制/小批量SKU到指定机台
            // 4. 换模次数均衡校验 → 超限则排产失败
            // 5. 首检均衡分配：将需首检任务均衡分配到早/中班
            // 6. 计算开产时间，分配计划量，扣减停机/清洗产能
            // 7. 标记未排产SKU的原因（无模具/换模超限/无机台）

            logSchedule(context, "新增规格排产执行完成");
            return StepResultEnum.SUCCESS;

        } catch (Exception e) {
            log.error("[新增规格排产策略] 执行异常", e);
            context.addError("新增规格排产执行失败: " + e.getMessage());
            return StepResultEnum.FAILED;
        }
    }
}
