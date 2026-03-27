package com.zlt.aps.lh.api.enums;

import lombok.AllArgsConstructor;
import lombok.Getter;

/**
 * 模具交替类型枚举
 *
 * @author aps-lh
 * @date 2026-03-27
 */
@Getter
@AllArgsConstructor
public enum MoldChangeTypeEnum {

    NORMAL("1", "正规换模", "正常的模具更换"),
    SWITCH_BLOCK("2", "换活字块", "同胎胚同模具的活字块更换"),
    DRY_ICE_CLEANING("3", "模具干冰清洗", "模具干冰清洗"),
    SAND_BLAST_CLEANING("4", "模具喷砂清洗", "模具喷砂清洗");

    private final String code;
    private final String name;
    private final String desc;

    public static MoldChangeTypeEnum getByCode(String code) {
        for (MoldChangeTypeEnum type : values()) {
            if (type.getCode().equals(code)) {
                return type;
            }
        }
        return null;
    }

    /**
     * 是否需要首检
     * 干冰清洗不需要首检，其他都需要
     */
    public boolean needFirstInspection() {
        return this != DRY_ICE_CLEANING;
    }

    /**
     * 是否纳入换模次数统计
     * 干冰清洗不纳入换模次数统计
     */
    public boolean countAsMoldChange() {
        return this != DRY_ICE_CLEANING;
    }
}
