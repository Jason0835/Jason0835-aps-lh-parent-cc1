package com.zlt.aps.lh.api.enums;

import lombok.AllArgsConstructor;
import lombok.Getter;

/**
 * SKU状态枚举
 *
 * @author aps-lh
 * @date 2026-03-27
 */
@Getter
@AllArgsConstructor
public enum SkuStatusEnum {

    NORMAL("0", "常规", "正常生产状态"),
    FINISHING("1", "收尾", "硫化余量较少，预计3天内可收尾"),
    FINISHED("2", "已收尾", "已完成月计划量");

    private final String code;
    private final String name;
    private final String desc;

    public static SkuStatusEnum getByCode(String code) {
        for (SkuStatusEnum status : values()) {
            if (status.getCode().equals(code)) {
                return status;
            }
        }
        return null;
    }
}
