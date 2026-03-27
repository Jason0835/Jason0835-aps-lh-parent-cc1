package com.zlt.aps.lh.api.enums;

import lombok.AllArgsConstructor;
import lombok.Getter;

/**
 * 班次枚举
 *
 * @author aps-lh
 * @date 2026-03-27
 */
@Getter
@AllArgsConstructor
public enum ShiftEnum {

    NIGHT("1", "夜班", "22:00", "06:00"),
    MORNING("2", "早班", "06:00", "14:00"),
    AFTERNOON("3", "中班", "14:00", "22:00");

    private final String code;
    private final String name;
    private final String startTime;
    private final String endTime;

    public static ShiftEnum getByCode(String code) {
        for (ShiftEnum shift : values()) {
            if (shift.getCode().equals(code)) {
                return shift;
            }
        }
        return null;
    }

    /**
     * 判断是否可以换模的班次
     * 换模限制：换模集中在早班和中班，不能出现在夜班
     */
    public boolean canChangeMold() {
        return this == MORNING || this == AFTERNOON;
    }
}
