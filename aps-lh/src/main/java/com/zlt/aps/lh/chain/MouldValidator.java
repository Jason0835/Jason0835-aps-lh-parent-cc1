package com.zlt.aps.lh.chain;

import com.zlt.aps.lh.api.dto.ScheduleContext;
import org.springframework.stereotype.Component;

/**
 * 模具校验器
 * S4.2 基础数据初始化 - 模具数据校验
 *
 * @author aps-lh
 * @date 2026-03-27
 */
@Component
public class MouldValidator extends AbstractDataValidator {

    @Override
    public String getName() {
        return "模具校验器";
    }

    @Override
    protected boolean doValidate(ScheduleContext context) {
        // TODO: 校验模具数据
        // 1. 检查SKU是否存在可用模具
        // 2. 检查模具状态是否正常
        // 3. 检查模具数量是否满足需求

        return true;
    }
}
