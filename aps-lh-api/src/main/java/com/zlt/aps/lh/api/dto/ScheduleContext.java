package com.zlt.aps.lh.api.dto;

import com.zlt.aps.lh.api.domain.entity.*;
import com.zlt.aps.lh.api.enums.ScheduleStatusEnum;
import com.zlt.aps.lh.api.enums.ShiftEnum;
import com.zlt.aps.lh.api.enums.StepResultEnum;
import com.zlt.aps.mdm.api.domain.entity.*;
import com.zlt.aps.mp.api.domain.entity.FactoryMonthPlanProductionFinalResult;
import lombok.Data;

import java.io.Serializable;
import java.math.BigDecimal;
import java.util.*;

/**
 * 排程上下文对象
 * 贯穿整个排程流程，包含所有中间数据和状态
 *
 * @author aps-lh
 * @date 2026-03-27
 */
@Data
public class ScheduleContext implements Serializable {

    private static final long serialVersionUID = 1L;

    // ==================== 基础信息 ====================

    /**
     * 批次号
     */
    private String batchNo;

    /**
     * 工厂编号
     */
    private String factoryCode;

    /**
     * 排程日期（T日）
     */
    private Date scheduleDate;

    /**
     * 创建时间
     */
    private Date createTime;

    /**
     * 排程状态
     */
    private ScheduleStatusEnum scheduleStatus;

    // ==================== 配置参数 ====================

    /**
     * 排程参数配置（从T_LH_PARAMS加载）
     * key: paramCode
     * value: paramValue
     */
    private Map<String, String> params;

    /**
     * 班次信息列表（8个班次）
     */
    private List<ShiftInfo> shiftInfoList;

    // ==================== 基础数据 ====================

    /**
     * 月生产计划数据
     */
    private List<FactoryMonthPlanProductionFinalResult> monthPlans;

    /**
     * 月生产计划Map（按物料编码索引）
     */
    private Map<String, FactoryMonthPlanProductionFinalResult> monthPlanMap;

    /**
     * 工作日历数据
     */
    private List<MdmWorkCalendar> workCalendars;

    /**
     * 工作日历Map（按日期索引）
     */
    private Map<String, MdmWorkCalendar> workCalendarMap;

    /**
     * SKU日硫化产能数据
     */
    private List<MdmSkuLhCapacity> skuCapacities;

    /**
     * SKU产能Map（按物料编码索引）
     */
    private Map<String, MdmSkuLhCapacity> skuCapacityMap;

    /**
     * 设备停机计划数据
     */
    private List<MdmDevicePlanShut> deviceShutPlans;

    /**
     * 设备停机计划Map（按机台编号+日期索引）
     */
    private Map<String, List<MdmDevicePlanShut>> deviceShutPlanMap;

    /**
     * SKU与模具关系数据
     */
    private List<MdmSkuMouldRel> skuMouldRels;

    /**
     * SKU模具关系Map（按物料编码索引）
     */
    private Map<String, List<MdmSkuMouldRel>> skuMouldRelMap;

    /**
     * 硫化机台信息数据
     */
    private List<LhMachineInfo> machineInfos;

    /**
     * 硫化机台Map（按机台编号索引）
     */
    private Map<String, LhMachineInfo> machineInfoMap;

    /**
     * 模具清洗计划数据
     */
    private List<LhCleaningPlan> cleaningPlans;

    /**
     * 月底计划余量数据
     */
    private List<MdmMonthSurplus> monthSurpluses;

    /**
     * 月底计划余量Map（按物料编码索引）
     */
    private Map<String, MdmMonthSurplus> monthSurplusMap;

    /**
     * 各班次完成量数据
     */
    private List<LhShiftFinishQty> shiftFinishQties;

    /**
     * 班次完成量Map（按机台编号+物料编码索引）
     */
    private Map<String, LhShiftFinishQty> shiftFinishQtyMap;

    /**
     * 物料信息数据
     */
    private List<MdmMaterialInfo> materialInfos;

    /**
     * 物料信息Map（按物料编码索引）
     */
    private Map<String, MdmMaterialInfo> materialInfoMap;

    /**
     * MES硫化在机信息数据
     */
    private List<MdmLhMachineOnlineInfo> machineOnlineInfos;

    /**
     * MES硫化在机信息Map（按机台编号索引）
     */
    private Map<String, MdmLhMachineOnlineInfo> machineOnlineInfoMap;

    /**
     * 硫化定点机台信息数据
     */
    private List<LhSpecifyMachine> specifyMachines;

    /**
     * 硫化定点机台Map（按物料编码索引）
     */
    private Map<String, List<LhSpecifyMachine>> specifyMachineMap;

    /**
     * 硫化机胶囊已使用次数数据
     */
    private List<MdmLhRepairCapsule> capsuleUsedCounts;

    /**
     * 胶囊使用次数Map（按机台编号索引）
     */
    private Map<String, MdmLhRepairCapsule> capsuleUsedCountMap;

    /**
     * 设备保养计划数据
     */
    private List<MdmDevMaintenancePlan> maintenancePlans;

    /**
     * 设备保养计划Map（按机台编号+日期索引）
     */
    private Map<String, List<MdmDevMaintenancePlan>> maintenancePlanMap;

    // ==================== SKU归集结果 ====================

    /**
     * 续作SKU列表（前日在产延续）
     */
    private List<ScheduleSkuInfo> continuousSkus;

    /**
     * 新增SKU列表（新排产）
     */
    private List<ScheduleSkuInfo> newSkus;

    /**
     * 收尾SKU列表（硫化余量较少）
     */
    private List<ScheduleSkuInfo> finishingSkus;

    /**
     * 按结构归集的SKU Map
     * key: 结构名称
     * value: SKU列表
     */
    private Map<String, List<ScheduleSkuInfo>> structureSkuMap;

    // ==================== 机台排程状态 ====================

    /**
     * 机台排程状态列表
     */
    private List<MachineScheduleState> machineStates;

    /**
     * 机台排程状态Map（按机台编号索引）
     */
    private Map<String, MachineScheduleState> machineStateMap;

    /**
     * 机台收尾时间队列（按收尾时间升序）
     */
    private PriorityQueue<MachineScheduleState> machineFinishQueue;

    // ==================== 排程中间数据 ====================

    /**
     * 换模计划列表（临时存储）
     */
    private List<MoldChangeInfo> tempMoldChangePlans;

    /**
     * 早班换模次数计数器
     */
    private int morningMoldChangeCount;

    /**
     * 中班换模次数计数器
     */
    private int afternoonMoldChangeCount;

    /**
     * 早班首检次数计数器
     */
    private int morningFirstInspectionCount;

    /**
     * 中班首检次数计数器
     */
    private int afternoonFirstInspectionCount;

    // ==================== 排程结果 ====================

    /**
     * 排程结果列表
     */
    private List<LhScheduleResult> scheduleResults;

    /**
     * 未排产结果列表
     */
    private List<LhUnscheduledResult> unscheduledResults;

    /**
     * 模具交替计划列表
     */
    private List<LhMouldChangePlan> moldChangePlans;

    /**
     * 排程日志列表
     */
    private List<LhScheduleProcessLog> scheduleLogs;

    // ==================== 步骤执行状态 ====================

    /**
     * 各步骤执行结果
     * key: 步骤标识
     * value: 执行结果
     */
    private Map<String, StepResultEnum> stepResults;

    /**
     * 当前执行步骤
     */
    private String currentStep;

    /**
     * 错误信息列表
     */
    private List<String> errorMessages;

    /**
     * 警告信息列表
     */
    private List<String> warningMessages;

    // ==================== 扩展属性 ====================

    /**
     * 扩展属性（用于存储临时数据）
     */
    private Map<String, Object> extAttributes;

    public ScheduleContext() {
        this.params = new HashMap<>();
        this.shiftInfoList = new ArrayList<>();
        this.monthPlans = new ArrayList<>();
        this.monthPlanMap = new HashMap<>();
        this.workCalendars = new ArrayList<>();
        this.workCalendarMap = new HashMap<>();
        this.skuCapacities = new ArrayList<>();
        this.skuCapacityMap = new HashMap<>();
        this.deviceShutPlans = new ArrayList<>();
        this.deviceShutPlanMap = new HashMap<>();
        this.skuMouldRels = new ArrayList<>();
        this.skuMouldRelMap = new HashMap<>();
        this.machineInfos = new ArrayList<>();
        this.machineInfoMap = new HashMap<>();
        this.cleaningPlans = new ArrayList<>();
        this.monthSurpluses = new ArrayList<>();
        this.monthSurplusMap = new HashMap<>();
        this.shiftFinishQties = new ArrayList<>();
        this.shiftFinishQtyMap = new HashMap<>();
        this.materialInfos = new ArrayList<>();
        this.materialInfoMap = new HashMap<>();
        this.machineOnlineInfos = new ArrayList<>();
        this.machineOnlineInfoMap = new HashMap<>();
        this.specifyMachines = new ArrayList<>();
        this.specifyMachineMap = new HashMap<>();
        this.capsuleUsedCounts = new ArrayList<>();
        this.capsuleUsedCountMap = new HashMap<>();
        this.maintenancePlans = new ArrayList<>();
        this.maintenancePlanMap = new HashMap<>();
        this.continuousSkus = new ArrayList<>();
        this.newSkus = new ArrayList<>();
        this.finishingSkus = new ArrayList<>();
        this.structureSkuMap = new HashMap<>();
        this.machineStates = new ArrayList<>();
        this.machineStateMap = new HashMap<>();
        this.machineFinishQueue = new PriorityQueue<>(Comparator.comparing(MachineScheduleState::getEstimatedFinishTime));
        this.tempMoldChangePlans = new ArrayList<>();
        this.scheduleResults = new ArrayList<>();
        this.unscheduledResults = new ArrayList<>();
        this.moldChangePlans = new ArrayList<>();
        this.scheduleLogs = new ArrayList<>();
        this.stepResults = new LinkedHashMap<>();
        this.errorMessages = new ArrayList<>();
        this.warningMessages = new ArrayList<>();
        this.extAttributes = new HashMap<>();
        this.createTime = new Date();
        this.scheduleStatus = ScheduleStatusEnum.NOT_SCHEDULED;
    }

    // ==================== 初始化方法 ====================

    /**
     * 初始化班次信息（8个班次）
     * T日：早班、中班
     * T+1日：夜班、早班、中班
     * T+2日：夜班、早班、中班
     *
     * @param scheduleDate 排程日期（T日）
     */
    public void initShiftInfoList(Date scheduleDate) {
        this.shiftInfoList = new ArrayList<>();
        Calendar cal = Calendar.getInstance();
        cal.setTime(scheduleDate);

        // T日：早班、中班
        shiftInfoList.add(new ShiftInfo(1, ShiftEnum.MORNING, cal.getTime(), "T日早班"));
        shiftInfoList.add(new ShiftInfo(2, ShiftEnum.AFTERNOON, cal.getTime(), "T日中班"));

        // T+1日：夜班、早班、中班
        cal.add(Calendar.DAY_OF_MONTH, 1);
        Date t1Date = cal.getTime();
        shiftInfoList.add(new ShiftInfo(3, ShiftEnum.NIGHT, t1Date, "T+1日夜班"));
        shiftInfoList.add(new ShiftInfo(4, ShiftEnum.MORNING, t1Date, "T+1日早班"));
        shiftInfoList.add(new ShiftInfo(5, ShiftEnum.AFTERNOON, t1Date, "T+1日中班"));

        // T+2日：夜班、早班、中班
        cal.add(Calendar.DAY_OF_MONTH, 1);
        Date t2Date = cal.getTime();
        shiftInfoList.add(new ShiftInfo(6, ShiftEnum.NIGHT, t2Date, "T+2日夜班"));
        shiftInfoList.add(new ShiftInfo(7, ShiftEnum.MORNING, t2Date, "T+2日早班"));
        shiftInfoList.add(new ShiftInfo(8, ShiftEnum.AFTERNOON, t2Date, "T+2日中班"));
    }

    /**
     * 初始化机台状态
     */
    public void initMachineStates() {
        this.machineStates = new ArrayList<>();
        this.machineStateMap = new HashMap<>();

        for (LhMachineInfo machineInfo : machineInfos) {
            MachineScheduleState state = new MachineScheduleState();
            state.setMachineCode(machineInfo.getMachineCode());
            state.setMachineName(machineInfo.getMachineName());
            state.setMaxMoldNum(machineInfo.getMaxMoldNum());
            state.setAvailable(true);
            state.setCurrentMaterialCode(null);
            state.setEstimatedFinishTime(null);
            state.setShiftFinishQtys(new HashMap<>());

            machineStates.add(state);
            machineStateMap.put(machineInfo.getMachineCode(), state);
        }
    }

    // ==================== 参数获取方法 ====================

    /**
     * 获取参数值
     *
     * @param paramCode 参数代码
     * @return 参数值
     */
    public String getParam(String paramCode) {
        return params.get(paramCode);
    }

    /**
     * 获取参数值，带默认值
     *
     * @param paramCode    参数代码
     * @param defaultValue 默认值
     * @return 参数值
     */
    public String getParam(String paramCode, String defaultValue) {
        return params.getOrDefault(paramCode, defaultValue);
    }

    /**
     * 获取整数参数
     *
     * @param paramCode    参数代码
     * @param defaultValue 默认值
     * @return 整数参数值
     */
    public int getIntParam(String paramCode, int defaultValue) {
        String value = params.get(paramCode);
        if (value == null) {
            return defaultValue;
        }
        try {
            return Integer.parseInt(value);
        } catch (NumberFormatException e) {
            return defaultValue;
        }
    }

    /**
     * 获取BigDecimal参数
     *
     * @param paramCode    参数代码
     * @param defaultValue 默认值
     * @return BigDecimal参数值
     */
    public BigDecimal getDecimalParam(String paramCode, BigDecimal defaultValue) {
        String value = params.get(paramCode);
        if (value == null) {
            return defaultValue;
        }
        try {
            return new BigDecimal(value);
        } catch (NumberFormatException e) {
            return defaultValue;
        }
    }

    /**
     * 设置参数
     *
     * @param paramCode  参数代码
     * @param paramValue 参数值
     */
    public void setParam(String paramCode, String paramValue) {
        params.put(paramCode, paramValue);
    }

    // ==================== 计数器方法 ====================

    /**
     * 增加早班换模次数
     */
    public void incrementMorningMoldChange() {
        this.morningMoldChangeCount++;
    }

    /**
     * 增加中班换模次数
     */
    public void incrementAfternoonMoldChange() {
        this.afternoonMoldChangeCount++;
    }

    /**
     * 增加早班首检次数
     */
    public void incrementMorningFirstInspection() {
        this.morningFirstInspectionCount++;
    }

    /**
     * 增加中班首检次数
     */
    public void incrementAfternoonFirstInspection() {
        this.afternoonFirstInspectionCount++;
    }

    /**
     * 检查早班换模是否超限
     *
     * @return true-超限
     */
    public boolean isMorningMoldChangeExceeded() {
        int limit = getIntParam("MORNING_MOLD_CHANGE_LIMIT", 8);
        return morningMoldChangeCount >= limit;
    }

    /**
     * 检查中班换模是否超限
     *
     * @return true-超限
     */
    public boolean isAfternoonMoldChangeExceeded() {
        int limit = getIntParam("AFTERNOON_MOLD_CHANGE_LIMIT", 7);
        return afternoonMoldChangeCount >= limit;
    }

    /**
     * 检查总换模次数是否超限
     *
     * @return true-超限
     */
    public boolean isTotalMoldChangeExceeded() {
        int limit = getIntParam("TOTAL_MOLD_CHANGE_LIMIT", 15);
        return (morningMoldChangeCount + afternoonMoldChangeCount) >= limit;
    }

    /**
     * 检查指定班次是否可以换模
     *
     * @param shiftEnum 班次
     * @return true-可以换模
     */
    public boolean canChangeMoldInShift(ShiftEnum shiftEnum) {
        if (shiftEnum == ShiftEnum.NIGHT) {
            return false;
        }
        if (shiftEnum == ShiftEnum.MORNING) {
            return !isMorningMoldChangeExceeded();
        }
        if (shiftEnum == ShiftEnum.AFTERNOON) {
            return !isAfternoonMoldChangeExceeded();
        }
        return false;
    }

    // ==================== 结果管理方法 ====================

    /**
     * 记录步骤执行结果
     *
     * @param stepCode 步骤代码
     * @param result   执行结果
     */
    public void recordStepResult(String stepCode, StepResultEnum result) {
        stepResults.put(stepCode, result);
        this.currentStep = stepCode;
    }

    /**
     * 添加错误信息
     *
     * @param errorMessage 错误信息
     */
    public void addError(String errorMessage) {
        errorMessages.add(errorMessage);
    }

    /**
     * 添加警告信息
     *
     * @param warningMessage 警告信息
     */
    public void addWarning(String warningMessage) {
        warningMessages.add(warningMessage);
    }

    /**
     * 设置扩展属性
     *
     * @param key   键
     * @param value 值
     */
    public void setExtAttribute(String key, Object value) {
        extAttributes.put(key, value);
    }

    /**
     * 获取扩展属性
     *
     * @param key 键
     * @return 值
     */
    public Object getExtAttribute(String key) {
        return extAttributes.get(key);
    }

    /**
     * 是否有错误
     *
     * @return true-有错误
     */
    public boolean hasError() {
        return !errorMessages.isEmpty();
    }

    // ==================== 内部类：班次信息 ====================

    /**
     * 班次信息
     */
    @Data
    public static class ShiftInfo implements Serializable {
        private static final long serialVersionUID = 1L;

        /**
         * 班次序号（1-8）
         */
        private int shiftIndex;

        /**
         * 班次类型
         */
        private ShiftEnum shiftType;

        /**
         * 班次日期
         */
        private Date shiftDate;

        /**
         * 班次描述
         */
        private String shiftDesc;

        /**
         * 班次开始时间
         */
        private Date startTime;

        /**
         * 班次结束时间
         */
        private Date endTime;

        /**
         * 是否可换模
         */
        private boolean canChangeMold;

        /**
         * 换模次数
         */
        private int moldChangeCount;

        /**
         * 首检次数
         */
        private int firstInspectionCount;

        public ShiftInfo() {
        }

        public ShiftInfo(int shiftIndex, ShiftEnum shiftType, Date shiftDate, String shiftDesc) {
            this.shiftIndex = shiftIndex;
            this.shiftType = shiftType;
            this.shiftDate = shiftDate;
            this.shiftDesc = shiftDesc;
            this.canChangeMold = shiftType.canChangeMold();
            this.moldChangeCount = 0;
            this.firstInspectionCount = 0;

            // 计算班次开始和结束时间
            calculateShiftTime();
        }

        /**
         * 计算班次开始和结束时间
         */
        private void calculateShiftTime() {
            Calendar cal = Calendar.getInstance();
            cal.setTime(shiftDate);

            String[] startParts = shiftType.getStartTime().split(":");
            String[] endParts = shiftType.getEndTime().split(":");

            cal.set(Calendar.HOUR_OF_DAY, Integer.parseInt(startParts[0]));
            cal.set(Calendar.MINUTE, Integer.parseInt(startParts[1]));
            cal.set(Calendar.SECOND, 0);
            this.startTime = cal.getTime();

            // 处理跨天情况（夜班）
            if (shiftType == ShiftEnum.NIGHT) {
                cal.add(Calendar.DAY_OF_MONTH, 1);
            }
            cal.set(Calendar.HOUR_OF_DAY, Integer.parseInt(endParts[0]));
            cal.set(Calendar.MINUTE, Integer.parseInt(endParts[1]));
            this.endTime = cal.getTime();
        }

        /**
         * 获取班次时长（小时）
         */
        public double getShiftDurationHours() {
            return (endTime.getTime() - startTime.getTime()) / (1000.0 * 60 * 60);
        }

        /**
         * 检查时间是否在班次内
         */
        public boolean isInShift(Date time) {
            return !time.before(startTime) && !time.after(endTime);
        }
    }

    // ==================== 内部类：机台排程状态 ====================

    /**
     * 机台排程状态
     */
    @Data
    public static class MachineScheduleState implements Serializable, Comparable<MachineScheduleState> {
        private static final long serialVersionUID = 1L;

        /**
         * 机台编号
         */
        private String machineCode;

        /**
         * 机台名称
         */
        private String machineName;

        /**
         * 最大模数
         */
        private Integer maxMoldNum;

        /**
         * 是否可用
         */
        private boolean available;

        /**
         * 当前在产物料编码
         */
        private String currentMaterialCode;

        /**
         * 当前在产物料描述
         */
        private String currentMaterialDesc;

        /**
         * 当前模具号
         */
        private String currentMouldCode;

        /**
         * 预计收尾时间
         */
        private Date estimatedFinishTime;

        /**
         * 收尾班次序号
         */
        private Integer finishShiftIndex;

        /**
         * 各班次计划量
         */
        private Map<Integer, Integer> shiftPlanQtys;

        /**
         * 各班次完成量
         */
        private Map<Integer, Integer> shiftFinishQtys;

        /**
         * 是否需要换模
         */
        private boolean needMoldChange;

        /**
         * 换模类型
         */
        private String moldChangeType;

        /**
         * 排程类型（续作/新增）
         */
        private String scheduleType;

        /**
         * 是否首排
         */
        private boolean firstSchedule;

        public MachineScheduleState() {
            this.shiftPlanQtys = new HashMap<>();
            this.shiftFinishQtys = new HashMap<>();
        }

        /**
         * 获取总计划量
         */
        public int getTotalPlanQty() {
            return shiftPlanQtys.values().stream().mapToInt(Integer::intValue).sum();
        }

        /**
         * 获取总完成量
         */
        public int getTotalFinishQty() {
            return shiftFinishQtys.values().stream().mapToInt(Integer::intValue).sum();
        }

        /**
         * 获取剩余计划量
         */
        public int getRemainingQty() {
            return getTotalPlanQty() - getTotalFinishQty();
        }

        @Override
        public int compareTo(MachineScheduleState other) {
            if (this.estimatedFinishTime == null && other.estimatedFinishTime == null) {
                return 0;
            }
            if (this.estimatedFinishTime == null) {
                return 1;
            }
            if (other.estimatedFinishTime == null) {
                return -1;
            }
            return this.estimatedFinishTime.compareTo(other.estimatedFinishTime);
        }
    }

    // ==================== 内部类：SKU排程信息 ====================

    /**
     * SKU排程信息
     */
    @Data
    public static class ScheduleSkuInfo implements Serializable {
        private static final long serialVersionUID = 1L;

        /**
         * 物料编码
         */
        private String materialCode;

        /**
         * 物料描述
         */
        private String materialDesc;

        /**
         * 产品结构
         */
        private String structureName;

        /**
         * 胎胚代码
         */
        private String embryoCode;

        /**
         * 胎胚描述
         */
        private String embryoDesc;

        /**
         * 月计划量
         */
        private Integer monthPlanQty;

        /**
         * 已完成量
         */
        private Integer finishedQty;

        /**
         * 硫化余量
         */
        private Integer remainingQty;

        /**
         * 硫化时间（秒）
         */
        private Integer lhTime;

        /**
         * 班产标准
         */
        private Integer classCapacity;

        /**
         * 日硫化量
         */
        private Integer dayCapacity;

        /**
         * 使用模数
         */
        private Integer mouldQty;

        /**
         * 可用模具号列表
         */
        private List<String> availableMouldCodes;

        /**
         * 排程类型（续作/新增）
         */
        private String scheduleType;

        /**
         * 是否收尾
         */
        private boolean finishing;

        /**
         * 预计收尾日期
         */
        private Date estimatedFinishDate;

        /**
         * 优先级
         */
        private Integer priority;

        /**
         * 供应链优先级
         */
        private String supplyChainPriority;

        /**
         * 是否有发货要求
         */
        private boolean hasDeliveryRequirement;

        /**
         * 锁定上机日期
         */
        private Date lockedOnlineDate;

        /**
         * 延误天数
         */
        private Integer delayDays;

        /**
         * 已排班次计划
         */
        private Map<Integer, Integer> scheduledShiftQtys;

        /**
         * 分配的机台编号
         */
        private String assignedMachineCode;

        /**
         * 分配的模具号
         */
        private String assignedMouldCode;

        public ScheduleSkuInfo() {
            this.availableMouldCodes = new ArrayList<>();
            this.scheduledShiftQtys = new HashMap<>();
        }

        /**
         * 获取已排总计划量
         */
        public int getTotalScheduledQty() {
            return scheduledShiftQtys.values().stream().mapToInt(Integer::intValue).sum();
        }

        /**
         * 获取剩余待排量
         */
        public int getUnscheduledQty() {
            return remainingQty - getTotalScheduledQty();
        }

        /**
         * 获取排程Key（物料编码）
         */
        public String getKey() {
            return materialCode;
        }
    }

    // ==================== 内部类：换模信息 ====================

    /**
     * 换模信息
     */
    @Data
    public static class MoldChangeInfo implements Serializable {
        private static final long serialVersionUID = 1L;

        /**
         * 机台编号
         */
        private String machineCode;

        /**
         * 前物料编码
         */
        private String beforeMaterialCode;

        /**
         * 前物料描述
         */
        private String beforeMaterialDesc;

        /**
         * 后物料编码
         */
        private String afterMaterialCode;

        /**
         * 后物料描述
         */
        private String afterMaterialDesc;

        /**
         * 换模类型
         */
        private String changeType;

        /**
         * 计划换模时间
         */
        private Date planChangeTime;

        /**
         * 班次序号
         */
        private Integer shiftIndex;

        /**
         * 模具号
         */
        private String mouldCode;

        /**
         * 是否需要首检
         */
        private boolean needFirstInspection;

        /**
         * 预热时间（小时）
         */
        private Integer preheatHours;

        /**
         * 换模时间（分钟）
         */
        private Integer changeMinutes;
    }
}
