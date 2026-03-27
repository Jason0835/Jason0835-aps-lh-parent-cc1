package com.zlt.aps.lh.api.enums;

import lombok.AllArgsConstructor;
import lombok.Getter;

/**
 * 行状态枚举
 * 用于前端数据状态管理
 *
 * @author aps-lh
 * @date 2026-03-27
 */
@Getter
@AllArgsConstructor
public enum RowStateEnum {

    UNCHANGED(0, "未变更"),
    ADDED(1, "新增"),
    MODIFIED(2, "已修改"),
    DELETED(3, "已删除");

    private final int code;
    private final String desc;
}
