package com.zlt.aps.lh.strategy.balance;

import com.zlt.aps.lh.api.dto.ScheduleContext;
import com.zlt.aps.lh.api.enums.ShiftEnum;
import lombok.extern.slf4j.Slf4j;
import org.springframework.stereotype.Component;

/**
 * 默认换模均衡策略实现
 *
 * @author aps-lh
 * @date 2026-03-27
 */
@Slf4j
@Component
public class DefaultMoldChangeBalanceStrategy implements IMoldChangeBalanceStrategy {

    @Override
    public String getStrategyCode() {
        return "DEFAULT_MOLD_CHANGE_BALANCE";
    }

    @Override
    public String getStrategyName() {
        return "默认换模均衡策略";
    }

    @Override
    public ShiftEnum assignMoldChangeShift(String machineCode, ScheduleContext context) {
        // 先检查总换模次数是否超限
        if (isTotalMoldChangeExceeded(context)) {
            log.warn("总换模次数已达上限，无法分配新的换模任务");
            return null;
        }

        // 获取当前换模次数
        int morningCount = getMoldChangeCount(ShiftEnum.MORNING, context);
        int afternoonCount = getMoldChangeCount(ShiftEnum.AFTERNOON, context);

        // 优先分配到换模次数更少的班次，实现均衡
        ShiftEnum preferredShift = morningCount <= afternoonCount ? ShiftEnum.MORNING : ShiftEnum.AFTERNOON;

        // 检查是否可以分配
        if (canAssignMoldChange(preferredShift, context)) {
            incrementMoldChangeCount(preferredShift, context);
            return preferredShift;
        }

        // 尝试另一个班次
        ShiftEnum alternativeShift = preferredShift == ShiftEnum.MORNING ? ShiftEnum.AFTERNOON : ShiftEnum.MORNING;
        if (canAssignMoldChange(alternativeShift, context)) {
            incrementMoldChangeCount(alternativeShift, context);
            return alternativeShift;
        }

        log.warn("无法为机台 {} 分配换模班次，两班均已满", machineCode);
        return null;
    }

    @Override
    public boolean canAssignMoldChange(ShiftEnum shift, ScheduleContext context) {
        // 夜班不能换模
        if (!shift.canChangeMold()) {
            return false;
        }

        int count = getMoldChangeCount(shift, context);
        int limit = getShiftLimit(shift, context);

        return count < limit;
    }

    @Override
    public boolean isTotalMoldChangeExceeded(ScheduleContext context) {
        return context.isTotalMoldChangeExceeded();
    }

    @Override
    public int getMoldChangeCount(ShiftEnum shift, ScheduleContext context) {
        if (shift == ShiftEnum.MORNING) {
            return context.getMorningMoldChangeCount();
        } else if (shift == ShiftEnum.AFTERNOON) {
            return context.getAfternoonMoldChangeCount();
        }
        return 0;
    }

    /**
     * 获取班次换模上限
     */
    private int getShiftLimit(ShiftEnum shift, ScheduleContext context) {
        if (shift == ShiftEnum.MORNING) {
            return context.getIntParam("MORNING_MOLD_CHANGE_LIMIT", 8);
        } else if (shift == ShiftEnum.AFTERNOON) {
            return context.getIntParam("AFTERNOON_MOLD_CHANGE_LIMIT", 7);
        }
        return 0;
    }

    /**
     * 增加换模计数
     */
    private void incrementMoldChangeCount(ShiftEnum shift, ScheduleContext context) {
        if (shift == ShiftEnum.MORNING) {
            context.incrementMorningMoldChange();
        } else if (shift == ShiftEnum.AFTERNOON) {
            context.incrementAfternoonMoldChange();
        }
    }
}
