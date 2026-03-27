package com.zlt.aps.lh.chain;

import com.zlt.aps.lh.api.dto.ScheduleContext;
import org.springframework.stereotype.Component;

/**
 * 月生产计划校验器
 * S4.2 基础数据初始化 - 月计划数据校验
 *
 * @author aps-lh
 * @date 2026-03-27
 */
@Component
public class MonthPlanValidator extends AbstractDataValidator {

    @Override
    public String getName() {
        return "月生产计划校验器";
    }

    @Override
    protected boolean doValidate(ScheduleContext context) {
        // TODO: 校验月生产计划数据
        // 1. 检查月计划是否存在
        // 2. 检查计划量是否有效
        // 3. 检查SKU信息是否完整

        return true;
    }
}
