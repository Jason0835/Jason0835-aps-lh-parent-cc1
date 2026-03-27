package com.zlt.aps.lh.api.constants;

/**
 * 硫化排程参数代码常量
 * 对应表：T_LH_PARAMS
 *
 * @author aps-lh
 * @date 2026-03-27
 */
public class ParamCodeConstants {

    private ParamCodeConstants() {
    }

    // ==================== 换模约束参数 ====================

    /**
     * 早班换模次数上限
     */
    public static final String MORNING_MOLD_CHANGE_LIMIT = "MORNING_MOLD_CHANGE_LIMIT";

    /**
     * 中班换模次数上限
     */
    public static final String AFTERNOON_MOLD_CHANGE_LIMIT = "AFTERNOON_MOLD_CHANGE_LIMIT";

    /**
     * 总换模次数上限
     */
    public static final String TOTAL_MOLD_CHANGE_LIMIT = "TOTAL_MOLD_CHANGE_LIMIT";

    /**
     * 夜班换模次数（默认0）
     */
    public static final String NIGHT_MOLD_CHANGE_LIMIT = "NIGHT_MOLD_CHANGE_LIMIT";

    // ==================== 首检参数 ====================

    /**
     * 首检次数上限(每班)
     */
    public static final String FIRST_INSPECTION_LIMIT = "FIRST_INSPECTION_LIMIT";

    /**
     * 首检时间(小时)
     */
    public static final String FIRST_INSPECTION_HOURS = "FIRST_INSPECTION_HOURS";

    /**
     * 结构新增首检条数
     */
    public static final String STRUCTURE_FIRST_INSPECTION_QTY = "STRUCTURE_FIRST_INSPECTION_QTY";

    /**
     * 结构新增首检时间(小时)
     */
    public static final String STRUCTURE_FIRST_INSPECTION_HOURS = "STRUCTURE_FIRST_INSPECTION_HOURS";

    // ==================== 收尾判定参数 ====================

    /**
     * 收尾判定时长阈值(小时)
     */
    public static final String FINISH_HOURS_THRESHOLD = "FINISH_HOURS_THRESHOLD";

    /**
     * 收尾判定天数阈值
     */
    public static final String FINISHING_DAYS_THRESHOLD = "FINISHING_DAYS_THRESHOLD";

    /**
     * 收尾时间窗口（20:00后不换模）
     */
    public static final String NO_CHANGE_MOLD_AFTER_HOUR = "NO_CHANGE_MOLD_AFTER_HOUR";

    // ==================== 换模时间参数 ====================

    /**
     * 换模时间含预热(小时)
     */
    public static final String MOLD_CHANGE_WITH_PREHEAT_HOURS = "MOLD_CHANGE_WITH_PREHEAT_HOURS";

    /**
     * 其他时间(小时) - 首检+等待交替
     */
    public static final String OTHER_TIME_HOURS = "OTHER_TIME_HOURS";

    /**
     * 预热时间(小时)
     */
    public static final String PREHEAT_HOURS = "PREHEAT_HOURS";

    // ==================== 班次时间参数 ====================

    /**
     * 夜班开始时间
     */
    public static final String NIGHT_SHIFT_START = "NIGHT_SHIFT_START";

    /**
     * 夜班结束时间
     */
    public static final String NIGHT_SHIFT_END = "NIGHT_SHIFT_END";

    /**
     * 早班开始时间
     */
    public static final String MORNING_SHIFT_START = "MORNING_SHIFT_START";

    /**
     * 早班结束时间
     */
    public static final String MORNING_SHIFT_END = "MORNING_SHIFT_END";

    /**
     * 中班开始时间
     */
    public static final String AFTERNOON_SHIFT_START = "AFTERNOON_SHIFT_START";

    /**
     * 中班结束时间
     */
    public static final String AFTERNOON_SHIFT_END = "AFTERNOON_SHIFT_END";

    /**
     * 班次时间长度(小时)
     */
    public static final String SHIFT_DURATION_HOURS = "SHIFT_DURATION_HOURS";

    // ==================== 模具清洗参数 ====================

    /**
     * 干冰清洗间隔天数
     */
    public static final String DRY_ICE_CLEANING_INTERVAL_DAYS = "DRY_ICE_CLEANING_INTERVAL_DAYS";

    /**
     * 干冰清洗预警天数
     */
    public static final String DRY_ICE_CLEANING_WARNING_DAYS = "DRY_ICE_CLEANING_WARNING_DAYS";

    /**
     * 干冰清洗时间(小时)
     */
    public static final String DRY_ICE_CLEANING_HOURS = "DRY_ICE_CLEANING_HOURS";

    /**
     * 干冰清洗损失条数
     */
    public static final String DRY_ICE_CLEANING_LOSS_QTY = "DRY_ICE_CLEANING_LOSS_QTY";

    /**
     * 喷砂清洗时间(小时)
     */
    public static final String SAND_BLAST_CLEANING_HOURS = "SAND_BLAST_CLEANING_HOURS";

    /**
     * 干冰清洗每天上限
     */
    public static final String DRY_ICE_CLEANING_DAILY_LIMIT = "DRY_ICE_CLEANING_DAILY_LIMIT";

    /**
     * 喷砂清洗每天上限
     */
    public static final String SAND_BLAST_CLEANING_DAILY_LIMIT = "SAND_BLAST_CLEANING_DAILY_LIMIT";

    // ==================== 设备保养参数 ====================

    /**
     * 设备保养时间(小时)
     */
    public static final String MAINTENANCE_HOURS = "MAINTENANCE_HOURS";

    /**
     * 设备保养预警天数
     */
    public static final String MAINTENANCE_WARNING_DAYS = "MAINTENANCE_WARNING_DAYS";

    /**
     * 上胶囊和预热时间(小时)
     */
    public static final String CAPSULE_PREHEAT_HOURS = "CAPSULE_PREHEAT_HOURS";

    // ==================== 胶囊参数 ====================

    /**
     * 胶囊使用预警次数
     */
    public static final String CAPSULE_WARNING_TIMES = "CAPSULE_WARNING_TIMES";

    /**
     * 胶囊强制下机次数
     */
    public static final String CAPSULE_FORCE_CHANGE_TIMES = "CAPSULE_FORCE_CHANGE_TIMES";

    /**
     * 换胶囊时间(分钟)
     */
    public static final String CAPSULE_CHANGE_MINUTES = "CAPSULE_CHANGE_MINUTES";

    // ==================== 排程参数 ====================

    /**
     * 排程班次数
     */
    public static final String SCHEDULE_SHIFT_COUNT = "SCHEDULE_SHIFT_COUNT";

    /**
     * 机台停机时间阈值(小时) - 超过此值自动换机台
     */
    public static final String MACHINE_SHUTDOWN_THRESHOLD_HOURS = "MACHINE_SHUTDOWN_THRESHOLD_HOURS";

    /**
     * 成型硫化配比阈值 - 大于此值触发停机
     */
    public static final String MOLDING_VULCANIZATION_RATIO_THRESHOLD = "MOLDING_VULCANIZATION_RATIO_THRESHOLD";

    /**
     * 试制量试每天上限
     */
    public static final String TRIAL_DAILY_LIMIT = "TRIAL_DAILY_LIMIT";

    // ==================== 匹配规则参数 ====================

    /**
     * 收尾时间匹配窗口(分钟)
     */
    public static final String FINISH_TIME_MATCH_WINDOW_MINUTES = "FINISH_TIME_MATCH_WINDOW_MINUTES";

    /**
     * 延误上机优先级权重
     */
    public static final String DELAY_PRIORITY_WEIGHT = "DELAY_PRIORITY_WEIGHT";

    // ==================== 默认值 ====================

    /**
     * 早班换模次数上限默认值
     */
    public static final int DEFAULT_MORNING_MOLD_CHANGE_LIMIT = 8;

    /**
     * 中班换模次数上限默认值
     */
    public static final int DEFAULT_AFTERNOON_MOLD_CHANGE_LIMIT = 7;

    /**
     * 总换模次数上限默认值
     */
    public static final int DEFAULT_TOTAL_MOLD_CHANGE_LIMIT = 15;

    /**
     * 首检次数上限默认值
     */
    public static final int DEFAULT_FIRST_INSPECTION_LIMIT = 5;

    /**
     * 收尾判定天数阈值默认值
     */
    public static final int DEFAULT_FINISHING_DAYS_THRESHOLD = 5;

    /**
     * 收尾时间匹配窗口默认值(分钟)
     */
    public static final int DEFAULT_FINISH_TIME_MATCH_WINDOW_MINUTES = 20;

    /**
     * 排程班次数默认值
     */
    public static final int DEFAULT_SCHEDULE_SHIFT_COUNT = 8;

    /**
     * 换模时间含预热默认值(小时)
     */
    public static final int DEFAULT_MOLD_CHANGE_WITH_PREHEAT_HOURS = 4;

    /**
     * 其他时间默认值(小时)
     */
    public static final int DEFAULT_OTHER_TIME_HOURS = 4;

    /**
     * 机台停机时间阈值默认值(小时)
     */
    public static final int DEFAULT_MACHINE_SHUTDOWN_THRESHOLD_HOURS = 24;

    // ==================== 模具清洗默认值 ====================

    /**
     * 干冰清洗时间默认值(小时)
     */
    public static final int DEFAULT_DRY_ICE_CLEANING_HOURS = 3;

    /**
     * 干冰清洗损失条数默认值
     */
    public static final int DEFAULT_DRY_ICE_CLEANING_LOSS_QTY = 6;

    /**
     * 干冰清洗每天上限默认值
     */
    public static final int DEFAULT_DRY_ICE_CLEANING_DAILY_LIMIT = 4;

    /**
     * 喷砂清洗时间默认值(小时)
     */
    public static final int DEFAULT_SAND_BLAST_CLEANING_HOURS = 10;

    /**
     * 喷砂清洗每天上限默认值
     */
    public static final int DEFAULT_SAND_BLAST_CLEANING_DAILY_LIMIT = 2;

    /**
     * 干冰清洗间隔天数默认值
     */
    public static final int DEFAULT_DRY_ICE_CLEANING_INTERVAL_DAYS = 25;

    /**
     * 干冰清洗预警天数默认值
     */
    public static final int DEFAULT_DRY_ICE_CLEANING_WARNING_DAYS = 5;

    // ==================== 胶囊默认值 ====================

    /**
     * 胶囊使用预警次数默认值
     */
    public static final int DEFAULT_CAPSULE_WARNING_TIMES = 430;

    /**
     * 胶囊强制下机次数默认值
     */
    public static final int DEFAULT_CAPSULE_FORCE_CHANGE_TIMES = 450;

    /**
     * 试制量试每天上限默认值
     */
    public static final int DEFAULT_TRIAL_DAILY_LIMIT = 2;

    // ==================== 设备保养默认值 ====================

    /**
     * 设备保养时间默认值(小时)
     */
    public static final int DEFAULT_MAINTENANCE_HOURS = 7;

    /**
     * 设备保养预警天数默认值
     */
    public static final int DEFAULT_MAINTENANCE_WARNING_DAYS = 30;
}
