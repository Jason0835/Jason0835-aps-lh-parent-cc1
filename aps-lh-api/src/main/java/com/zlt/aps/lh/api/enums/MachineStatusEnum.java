package com.zlt.aps.lh.api.enums;

import lombok.AllArgsConstructor;
import lombok.Getter;

/**
 * 机台状态枚举
 *
 * @author aps-lh
 * @date 2026-03-27
 */
@Getter
@AllArgsConstructor
public enum MachineStatusEnum {

    AVAILABLE("1", "可用"),
    IN_PRODUCTION("2", "生产中"),
    MAINTENANCE("3", "维修中"),
    REPAIR("4", "保养中"),
    FAULT("5", "故障");

    private final String code;
    private final String desc;

    public static MachineStatusEnum getByCode(String code) {
        for (MachineStatusEnum status : values()) {
            if (status.getCode().equals(code)) {
                return status;
            }
        }
        return null;
    }
}
