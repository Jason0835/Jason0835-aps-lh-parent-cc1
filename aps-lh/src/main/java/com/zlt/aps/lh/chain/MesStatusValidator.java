package com.zlt.aps.lh.chain;

import com.zlt.aps.lh.api.dto.ScheduleContext;
import org.springframework.stereotype.Component;

/**
 * MES下发状态校验器
 * S4.1 前置校验 - 校验MES下发状态
 *
 * 校验规则：
 * - 已下发 → 禁止排程
 * - 未下发 → 再校验是否正在排程
 *   - 正在排程 → 禁止重复排程
 *   - 未排程 → 可以执行
 *
 * @author aps-lh
 * @date 2026-03-27
 */
@Component
public class MesStatusValidator extends AbstractDataValidator {

    @Override
    public String getName() {
        return "MES下发状态校验器";
    }

    @Override
    protected boolean doValidate(ScheduleContext context) {
        // TODO: 实现MES下发状态校验
        // 1. 检查当前排程批次是否已下发
        // 2. 检查是否有正在进行的排程

        // 临时返回true，实际需要查询数据库
        return true;
    }
}
