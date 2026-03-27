package com.zlt.aps.lh.chain;

import com.zlt.aps.lh.api.dto.ScheduleContext;
import org.springframework.stereotype.Component;

/**
 * 硫化机台校验器
 * S4.2 基础数据初始化 - 机台数据校验
 *
 * @author aps-lh
 * @date 2026-03-27
 */
@Component
public class MachineValidator extends AbstractDataValidator {

    @Override
    public String getName() {
        return "硫化机台校验器";
    }

    @Override
    protected boolean doValidate(ScheduleContext context) {
        // TODO: 校验硫化机台数据
        // 1. 检查机台是否在启用列表中
        // 2. 检查机台状态是否可排产
        // 3. 检查机台数量是否满足生产需求

        return true;
    }
}
