package com.zlt.aps.lh.api.enums;

import lombok.AllArgsConstructor;
import lombok.Getter;

/**
 * SKU排产类型枚举
 *
 * @author aps-lh
 * @date 2026-03-27
 */
@Getter
@AllArgsConstructor
public enum SkuScheduleTypeEnum {

    CONTINUOUS("1", "续作", "前日在产延续生产的SKU"),
    NEW("2", "新增", "新排产的SKU"),
    SWITCH_BLOCK("3", "换活字块", "同胎胚同模具的规格切换");

    private final String code;
    private final String name;
    private final String desc;

    public static SkuScheduleTypeEnum getByCode(String code) {
        for (SkuScheduleTypeEnum type : values()) {
            if (type.getCode().equals(code)) {
                return type;
            }
        }
        return null;
    }
}
