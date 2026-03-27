package com.zlt.aps.lh.api.enums;

import lombok.AllArgsConstructor;
import lombok.Getter;

/**
 * 步骤执行结果枚举
 *
 * @author aps-lh
 * @date 2026-03-27
 */
@Getter
@AllArgsConstructor
public enum StepResultEnum {

    SUCCESS("1", "成功", true),
    FAILED("2", "失败", false),
    SKIP("3", "跳过", true),
    PARTIAL_SUCCESS("4", "部分成功", true);

    private final String code;
    private final String desc;
    private final boolean canProceed;

    public static StepResultEnum getByCode(String code) {
        for (StepResultEnum result : values()) {
            if (result.getCode().equals(code)) {
                return result;
            }
        }
        return null;
    }
}
