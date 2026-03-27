package com.zlt.aps.lh.api.enums;

import lombok.AllArgsConstructor;
import lombok.Getter;

/**
 * 排程状态枚举
 *
 * @author aps-lh
 * @date 2026-03-27
 */
@Getter
@AllArgsConstructor
public enum ScheduleStatusEnum {

    NOT_SCHEDULED("0", "未排程"),
    SCHEDULING("1", "排程中"),
    SCHEDULED("2", "已排程"),
    RELEASED("3", "已发布"),
    FAILED("4", "排程失败");

    private final String code;
    private final String desc;

    public static ScheduleStatusEnum getByCode(String code) {
        for (ScheduleStatusEnum status : values()) {
            if (status.getCode().equals(code)) {
                return status;
            }
        }
        return null;
    }
}
