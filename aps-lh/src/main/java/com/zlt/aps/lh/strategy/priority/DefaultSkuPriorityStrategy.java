package com.zlt.aps.lh.strategy.priority;

import com.zlt.aps.lh.api.dto.ScheduleContext;
import lombok.extern.slf4j.Slf4j;
import org.springframework.stereotype.Component;

import java.util.ArrayList;
import java.util.Comparator;
import java.util.List;
import java.util.stream.Collectors;

/**
 * 默认SKU排产优先级策略实现
 *
 * @author aps-lh
 * @date 2026-03-27
 */
@Slf4j
@Component
public class DefaultSkuPriorityStrategy implements ISkuPriorityStrategy {

    @Override
    public String getStrategyCode() {
        return "DEFAULT_SKU_PRIORITY";
    }

    @Override
    public String getStrategyName() {
        return "默认SKU排产优先级策略";
    }

    @Override
    public List<String> sortByPriority(List<String> skuCodes, ScheduleContext context) {
        if (skuCodes == null || skuCodes.isEmpty()) {
            return new ArrayList<>();
        }

        return skuCodes.stream()
                .sorted(Comparator.comparingInt(sku -> -calculatePriorityScore(sku, context)))
                .collect(Collectors.toList());
    }

    @Override
    public int calculatePriorityScore(String skuCode, ScheduleContext context) {
        int score = 0;

        // TODO: 计算优先级分数
        // 1. 有发货要求：+1000分
        // 2. 延误上机：+延误天数*100分
        // 3. 结构收尾：+(5-收尾剩余天数)*50分
        // 4. 供应链优先级：
        //    - 高优先级：+400分
        //    - 周期排产：+300分
        //    - 中优先级：+200分
        //    - 搭配排产：+100分

        return score;
    }
}
