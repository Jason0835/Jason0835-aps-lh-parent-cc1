package com.zlt.aps.lh.strategy.balance;

import com.zlt.aps.lh.api.dto.ScheduleContext;
import com.zlt.aps.lh.api.enums.ShiftEnum;
import lombok.extern.slf4j.Slf4j;
import org.springframework.stereotype.Component;

import java.util.HashMap;
import java.util.List;
import java.util.Map;

/**
 * 默认首检均衡策略实现
 *
 * @author aps-lh
 * @date 2026-03-27
 */
@Slf4j
@Component
public class DefaultFirstInspectionBalanceStrategy implements IFirstInspectionBalanceStrategy {

    private static final int MAX_FIRST_INSPECTION_PER_SHIFT = 5;

    @Override
    public String getStrategyCode() {
        return "DEFAULT_FIRST_INSPECTION_BALANCE";
    }

    @Override
    public String getStrategyName() {
        return "默认首检均衡策略";
    }

    @Override
    public Map<String, ShiftEnum> assignFirstInspectionShift(List<String> taskIds, ScheduleContext context) {
        Map<String, ShiftEnum> result = new HashMap<>();

        if (taskIds == null || taskIds.isEmpty()) {
            return result;
        }

        for (String taskId : taskIds) {
            ShiftEnum assignedShift = assignSingleTask(context);
            if (assignedShift != null) {
                result.put(taskId, assignedShift);
                incrementFirstInspectionCount(assignedShift, context);
            }
        }

        return result;
    }

    /**
     * 为单个任务分配班次
     * 优先分配到操作数更少的班次
     */
    private ShiftEnum assignSingleTask(ScheduleContext context) {
        // 优先检查中班是否可以安排
        if (canAssignFirstInspection(ShiftEnum.AFTERNOON, context)) {
            int morningCount = getFirstInspectionCount(ShiftEnum.MORNING, context);
            int afternoonCount = getFirstInspectionCount(ShiftEnum.AFTERNOON, context);
            // 如果中班首检次数更少，分配到中班
            if (afternoonCount <= morningCount) {
                return ShiftEnum.AFTERNOON;
            }
        }

        // 否则检查早班
        if (canAssignFirstInspection(ShiftEnum.MORNING, context)) {
            return ShiftEnum.MORNING;
        }

        // 则延到次日早班
        log.warn("首检任务无法安排，将延到次日早班");
        return null;
    }

    @Override
    public boolean canAssignFirstInspection(ShiftEnum shift, ScheduleContext context) {
        if (!shift.canChangeMold()) {
            return false;
        }

        int count = getFirstInspectionCount(shift, context);
        int limit = context.getIntParam("FIRST_INSPECTION_LIMIT", MAX_FIRST_INSPECTION_PER_SHIFT);

        return count < limit;
    }

    @Override
    public int getFirstInspectionCount(ShiftEnum shift, ScheduleContext context) {
        if (shift == ShiftEnum.MORNING) {
            return context.getMorningFirstInspectionCount();
        } else if (shift == ShiftEnum.AFTERNOON) {
            return context.getAfternoonFirstInspectionCount();
        }
        return 0;
    }

    /**
     * 增加首检计数
     */
    private void incrementFirstInspectionCount(ShiftEnum shift, ScheduleContext context) {
        if (shift == ShiftEnum.MORNING) {
            context.incrementMorningFirstInspection();
        } else if (shift == ShiftEnum.AFTERNOON) {
            context.incrementAfternoonFirstInspection();
        }
    }
}
