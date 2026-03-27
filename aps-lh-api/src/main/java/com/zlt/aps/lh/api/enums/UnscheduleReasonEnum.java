package com.zlt.aps.lh.api.enums;

import lombok.AllArgsConstructor;
import lombok.Getter;

/**
 * 未排产原因枚举
 *
 * @author aps-lh
 * @date 2026-03-27
 */
@Getter
@AllArgsConstructor
public enum UnscheduleReasonEnum {

    NO_AVAILABLE_MOLD("1", "无可用模具"),
    MOLD_CHANGE_LIMIT("2", "换模次数超限"),
    NO_AVAILABLE_MACHINE("3", "无可用机台"),
    CAP_INSUFFICIENT("4", "胶囊使用次数不足"),
    SHIFT_TIME_CONFLICT("5", "班次时间冲突"),
    MAINTENANCE_PLAN_CONFLICT("6", "维保计划冲突"),
    OTHER("99", "其他原因");

    private final String code;
    private final String desc;

    public static UnscheduleReasonEnum getByCode(String code) {
        for (UnscheduleReasonEnum reason : values()) {
            if (reason.getCode().equals(code)) {
                return reason;
            }
        }
        return null;
    }
}
