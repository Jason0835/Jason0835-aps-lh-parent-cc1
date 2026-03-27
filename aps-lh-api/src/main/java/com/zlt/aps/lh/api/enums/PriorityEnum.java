package com.zlt.aps.lh.api.enums;

import lombok.AllArgsConstructor;
import lombok.Getter;

/**
 * 优先级枚举
 *
 * @author aps-lh
 * @date 2026-03-27
 */
@Getter
@AllArgsConstructor
public enum PriorityEnum {

    HIGH("1", "高优先级", 1),
    CYCLE("2", "周期排产", 2),
    MEDIUM("3", "中优先级", 3),
    MATCH("4", "搭配排产", 4);

    private final String code;
    private final String name;
    private final int level;

    public static PriorityEnum getByCode(String code) {
        for (PriorityEnum priority : values()) {
            if (priority.getCode().equals(code)) {
                return priority;
            }
        }
        return null;
    }
}
