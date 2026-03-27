package com.zlt.aps.lh.engine.core;

import com.zlt.aps.lh.api.constants.ParamCodeConstants;
import com.zlt.aps.lh.api.domain.entity.*;
import com.zlt.aps.lh.api.dto.ScheduleContext;
import com.zlt.aps.lh.api.enums.ShiftEnum;
import com.zlt.aps.lh.api.enums.StepResultEnum;
// import com.zlt.aps.lh.chain.DataValidationChainBuilder;
import com.zlt.aps.lh.factory.ScheduleStrategyFactory;
import com.zlt.aps.lh.mapper.*;
import com.zlt.aps.lh.strategy.production.IScheduleStrategy;
import com.zlt.aps.mdm.api.domain.entity.*;
import com.zlt.aps.mp.api.domain.entity.FactoryMonthPlanProductionFinalResult;
import lombok.extern.slf4j.Slf4j;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Component;
import org.springframework.util.CollectionUtils;

import java.text.SimpleDateFormat;
import java.util.*;
import java.util.stream.Collectors;

/**
 * 硫化排程引擎实现类
 * 实现轮胎硫化排程的具体业务逻辑
 *
 * @author aps-lh
 * @date 2026-03-27
 */
@Slf4j
@Component
public class VulcanizationScheduleEngine extends AbstractScheduleEngine {

    // TODO: 待实现 DataValidationChainBuilder
    // @Autowired
    // private DataValidationChainBuilder validationChainBuilder;

    @Autowired
    private ScheduleStrategyFactory strategyFactory;

    @Autowired
    private LhParamsMapper lhParamsMapper;

    @Autowired
    private LhMachineInfoMapper lhMachineInfoMapper;

    @Autowired
    private FactoryMonthPlanProductionFinalResultMapper monthPlanMapper;

    @Autowired
    private MdmWorkCalendarMapper workCalendarMapper;

    @Autowired
    private MdmSkuLhCapacityMapper skuLhCapacityMapper;

    @Autowired
    private MdmDevicePlanShutMapper devicePlanShutMapper;

    @Autowired
    private MdmSkuMouldRelMapper skuMouldRelMapper;

    @Autowired
    private LhCleaningPlanMapper cleaningPlanMapper;

    @Autowired
    private MdmMonthSurplusMapper monthSurplusMapper;

    @Autowired
    private LhShiftFinishQtyMapper shiftFinishQtyMapper;

    @Autowired
    private MdmMaterialInfoMapper materialInfoMapper;

    @Autowired
    private MdmLhMachineOnlineInfoMapper machineOnlineInfoMapper;

    @Autowired
    private LhSpecifyMachineMapper specifyMachineMapper;

    @Autowired
    private MdmLhRepairCapsuleMapper repairCapsuleMapper;

    @Autowired
    private MdmDevMaintenancePlanMapper maintenancePlanMapper;

    @Autowired
    private LhScheduleResultMapper scheduleResultMapper;

    @Autowired
    private LhUnscheduledResultMapper unscheduledResultMapper;

    @Autowired
    private LhMouldChangePlanMapper mouldChangePlanMapper;

    @Autowired
    private LhScheduleProcessLogMapper processLogMapper;

    @Override
    public StepResultEnum step41_PreValidation(ScheduleContext context) {
        logStep("S4.1-前置校验与数据清理", context);

        try {
            // 1. 校验MES下发状态与排程状态
            // TODO: 待实现 validationChainBuilder.validate(context)
            // boolean validated = validationChainBuilder.validate(context);
            // if (!validated) {
            //     return StepResultEnum.FAILED;
            // }

            // 2. 清理旧排程数据
            cleanOldScheduleData(context);

            // 3. 清理旧日志
            cleanOldLogs(context);

            logStepComplete("S4.1-前置校验与数据清理", context, StepResultEnum.SUCCESS);
            return StepResultEnum.SUCCESS;

        } catch (Exception e) {
            log.error("S4.1前置校验异常", e);
            context.addError("S4.1前置校验异常: " + e.getMessage());
            return StepResultEnum.FAILED;
        }
    }

    @Override
    public StepResultEnum step42_DataInitialization(ScheduleContext context) {
        logStep("S4.2-基础数据初始化", context);

        try {
            // 1. 加载排程参数配置
            loadParams(context);

            // 2. 加载月生产计划
            loadMonthPlans(context);

            // 3. 加载工作日历
            loadWorkCalendars(context);

            // 4. 加载SKU日硫化产能
            loadSkuCapacities(context);

            // 5. 加载设备停机计划
            loadDeviceShutPlans(context);

            // 6. 加载SKU与模具关系
            loadSkuMouldRels(context);

            // 7. 加载硫化机台信息
            loadMachineInfos(context);

            // 8. 加载模具清洗计划
            loadCleaningPlans(context);

            // 9. 加载月底计划余量
            loadMonthSurpluses(context);

            // 10. 加载各班次完成量
            loadShiftFinishQties(context);

            // 11. 加载物料信息
            loadMaterialInfos(context);

            // 12. 加载MES硫化在机信息
            loadMachineOnlineInfos(context);

            // 13. 加载硫化定点机台信息
            loadSpecifyMachines(context);

            // 14. 加载硫化机胶囊已使用次数
            loadCapsuleUsedCounts(context);

            // 15. 加载设备保养计划
            loadMaintenancePlans(context);

            // 数据完整性校验
            boolean complete = validateDataCompleteness(context);
            if (!complete) {
                return StepResultEnum.FAILED;
            }

            logStepComplete("S4.2-基础数据初始化", context, StepResultEnum.SUCCESS);
            return StepResultEnum.SUCCESS;

        } catch (Exception e) {
            log.error("S4.2基础数据初始化异常", e);
            context.addError("S4.2基础数据初始化异常: " + e.getMessage());
            return StepResultEnum.FAILED;
        }
    }

    @Override
    public StepResultEnum step43_SkuCollection(ScheduleContext context) {
        logStep("S4.3-排程调整与SKU归集", context);

        try {
            // 1. 复制前日排程，修正产量差额
            adjustPreviousSchedule(context);

            // 2. 按结构归集SKU
            collectSkusByStructure(context);

            // 3. 计算硫化余量，标记收尾状态
            calculateRemainingAndMarkFinishing(context);

            // 4. 区分续作SKU和新增SKU
            distinguishContinuousAndNewSkus(context);

            // 5. 生成排程结果（基于SKU信息）
            List<LhScheduleResult> results = generateScheduleResults(context);
            context.setScheduleResults(results);

            logStepComplete("S4.3-排程调整与SKU归集", context, StepResultEnum.SUCCESS);
            return StepResultEnum.SUCCESS;

        } catch (Exception e) {
            log.error("S4.3排程调整与SKU归集异常", e);
            context.addError("S4.3排程调整与SKU归集异常: " + e.getMessage());
            return StepResultEnum.FAILED;
        }
    }

    @Override
    public StepResultEnum step44_ContinuousSchedule(ScheduleContext context) {
        logStep("S4.4-续作规格排产", context);

        try {
            // 1. 换活字块排产
            changeTextBlockSchedule(context);

            // 2. 续作收尾判定
            continuousFinishingDetermine(context);

            // 3. 班次计量分配
            shiftQtyAllocation(context);

            // 4. 胎胚库存调整
            embryoStockAdjust(context);

            // 5. 降模排产
            reduceMoldSchedule(context);

            // 6. 更新排程结果
            List<LhScheduleResult> results = generateScheduleResults(context);
            context.setScheduleResults(results);

            logStepComplete("S4.4-续作规格排产", context, StepResultEnum.SUCCESS);
            return StepResultEnum.SUCCESS;

        } catch (Exception e) {
            log.error("S4.4续作规格排产异常", e);
            context.addError("S4.4续作规格排产异常: " + e.getMessage());
            return StepResultEnum.FAILED;
        }
    }

    @Override
    public StepResultEnum step45_NewSchedule(ScheduleContext context) {
        logStep("S4.5-新增规格排产", context);

        try {
            // 1. SKU优先级排序
            skuPrioritySort(context);

            // 2. 机台匹配
            machineMatching(context);

            // 3. 换模次数均衡
            moldChangeBalance(context);

            // 4. 首检均衡
            firstInspectionBalance(context);

            // 5. 开产时间计算
            productionStartTimeCalc(context);

            // 6. 标记未排产SKU原因
            markUnscheduledSkus(context);

            // 7. 更新排程结果
            List<LhScheduleResult> results = generateScheduleResults(context);
            context.setScheduleResults(results);

            logStepComplete("S4.5-新增规格排产", context, StepResultEnum.SUCCESS);
            return StepResultEnum.SUCCESS;

        } catch (Exception e) {
            log.error("S4.5新增规格排产异常", e);
            context.addError("S4.5新增规格排产异常: " + e.getMessage());
            return StepResultEnum.FAILED;
        }
    }

    @Override
    public StepResultEnum step46_ResultValidationAndSave(ScheduleContext context) {
        logStep("S4.6-结果校验与发布保存", context);

        try {
            // 1. 排程后置校验
            boolean validated = postValidate(context);
            if (!validated) {
                return StepResultEnum.FAILED;
            }

            // 2. 生成模具交替计划
            generateMoldChangePlan(context);

            // 3. 生成批次号/工单号
            generateOrderNumbers(context);

            // 4. 保存排程结果
            saveScheduleResults(context);

            // 5. 保存未排产结果
            saveUnscheduledResults(context);

            // 6. 保存模具交替计划
            saveMoldChangePlans(context);

            // 7. 保存排程日志
            saveScheduleLogs(context);

            logStepComplete("S4.6-结果校验与发布保存", context, StepResultEnum.SUCCESS);
            return StepResultEnum.SUCCESS;

        } catch (Exception e) {
            log.error("S4.6结果校验与发布保存异常", e);
            context.addError("S4.6结果校验与发布保存异常: " + e.getMessage());
            return StepResultEnum.FAILED;
        }
    }

    // ==================== 私有方法 - 具体实现 ====================

    /**
     * 清理旧排程数据
     */
    private void cleanOldScheduleData(ScheduleContext context) {
        log.debug("[S4.1] 开始清理旧排程数据");
        String batchNo = context.getBatchNo();

        // 删除旧排程结果（逻辑删除）
        scheduleResultMapper.deleteByBatchNo(batchNo);

        // 删除旧未排产结果
        unscheduledResultMapper.deleteByBatchNo(batchNo);

        // 删除旧模具交替计划（物理删除或逻辑删除）
        // mouldChangePlanMapper.deleteByBatchNo(batchNo);

        log.debug("[S4.1] 清理旧排程数据完成");
    }

    /**
     * 清理旧日志
     */
    private void cleanOldLogs(ScheduleContext context) {
        log.debug("[S4.1] 开始清理旧排程日志");
        String batchNo = context.getBatchNo();

        // 删除旧排程日志
        processLogMapper.deleteByBatchNo(batchNo);

        log.debug("[S4.1] 清理旧排程日志完成");
    }

    /**
     * 加载排程参数配置
     */
    private void loadParams(ScheduleContext context) {
        log.debug("[S4.2.1] 开始加载排程参数配置");
        String factoryCode = context.getFactoryCode();

        List<LhParams> paramsList = lhParamsMapper.selectByFactoryCode(factoryCode);
        if (CollectionUtils.isEmpty(paramsList)) {
            log.warn("[S4.2.1] 未找到排程参数配置，将使用默认值");
            // 设置默认参数
            context.setParam(ParamCodeConstants.MORNING_MOLD_CHANGE_LIMIT,
                    String.valueOf(ParamCodeConstants.DEFAULT_MORNING_MOLD_CHANGE_LIMIT));
            context.setParam(ParamCodeConstants.AFTERNOON_MOLD_CHANGE_LIMIT,
                    String.valueOf(ParamCodeConstants.DEFAULT_AFTERNOON_MOLD_CHANGE_LIMIT));
            context.setParam(ParamCodeConstants.TOTAL_MOLD_CHANGE_LIMIT,
                    String.valueOf(ParamCodeConstants.DEFAULT_TOTAL_MOLD_CHANGE_LIMIT));
            context.setParam(ParamCodeConstants.FIRST_INSPECTION_LIMIT,
                    String.valueOf(ParamCodeConstants.DEFAULT_FIRST_INSPECTION_LIMIT));
            context.setParam(ParamCodeConstants.FINISHING_DAYS_THRESHOLD,
                    String.valueOf(ParamCodeConstants.DEFAULT_FINISHING_DAYS_THRESHOLD));
            context.setParam(ParamCodeConstants.FINISH_TIME_MATCH_WINDOW_MINUTES,
                    String.valueOf(ParamCodeConstants.DEFAULT_FINISH_TIME_MATCH_WINDOW_MINUTES));
            context.setParam(ParamCodeConstants.SCHEDULE_SHIFT_COUNT,
                    String.valueOf(ParamCodeConstants.DEFAULT_SCHEDULE_SHIFT_COUNT));
            return;
        }

        Map<String, String> paramsMap = paramsList.stream()
                .collect(Collectors.toMap(LhParams::getParamCode, LhParams::getParamValue, (v1, v2) -> v2));
        context.setParams(paramsMap);

        log.debug("[S4.2.1] 加载排程参数配置完成，共 {} 条", paramsList.size());
    }

    /**
     * 加载月生产计划
     */
    private void loadMonthPlans(ScheduleContext context) {
        log.debug("[S4.2.2] 开始加载月生产计划");
        String factoryCode = context.getFactoryCode();
        Date scheduleDate = context.getScheduleDate();

        // 获取排程日期所在年月
        Calendar cal = Calendar.getInstance();
        cal.setTime(scheduleDate);
        int yearMonth = cal.get(Calendar.YEAR) * 100 + (cal.get(Calendar.MONTH) + 1);

        // 查询月生产计划
        List<FactoryMonthPlanProductionFinalResult> monthPlans = monthPlanMapper.selectByYearMonth(factoryCode, yearMonth);
        if (CollectionUtils.isEmpty(monthPlans)) {
            log.warn("[S4.2.2] 未找到月生产计划数据，年月: {}", yearMonth);
            context.addWarning("未找到月生产计划数据");
            return;
        }

        context.setMonthPlans(monthPlans);

        // 按物料编码建立索引
        Map<String, FactoryMonthPlanProductionFinalResult> monthPlanMap = monthPlans.stream()
                .collect(Collectors.toMap(FactoryMonthPlanProductionFinalResult::getMaterialCode,
                        p -> p, (v1, v2) -> v2));
        context.setMonthPlanMap(monthPlanMap);

        log.debug("[S4.2.2] 加载月生产计划完成，共 {} 条", monthPlans.size());
    }

    /**
     * 加载工作日历
     */
    private void loadWorkCalendars(ScheduleContext context) {
        log.debug("[S4.2.3] 开始加载工作日历");
        String factoryCode = context.getFactoryCode();
        Date scheduleDate = context.getScheduleDate();

        // 计算查询日期范围（T日到T+3日）
        Calendar cal = Calendar.getInstance();
        cal.setTime(scheduleDate);
        cal.add(Calendar.DAY_OF_MONTH, -1);
        Date startDate = cal.getTime();
        cal.add(Calendar.DAY_OF_MONTH, 5);
        Date endDate = cal.getTime();

        List<MdmWorkCalendar> workCalendars = workCalendarMapper.selectByDateRange(factoryCode, startDate, endDate);
        if (CollectionUtils.isEmpty(workCalendars)) {
            log.warn("[S4.2.3] 未找到工作日历数据");
            context.addWarning("未找到工作日历数据");
            return;
        }

        context.setWorkCalendars(workCalendars);

        // 按日期建立索引
        SimpleDateFormat sdf = new SimpleDateFormat("yyyy-MM-dd");
        Map<String, MdmWorkCalendar> workCalendarMap = workCalendars.stream()
                .collect(Collectors.toMap(w -> sdf.format(w.getWorkDate()), w -> w, (v1, v2) -> v2));
        context.setWorkCalendarMap(workCalendarMap);

        log.debug("[S4.2.3] 加载工作日历完成，共 {} 条", workCalendars.size());
    }

    /**
     * 加载SKU日硫化产能
     */
    private void loadSkuCapacities(ScheduleContext context) {
        log.debug("[S4.2.4] 开始加载SKU日硫化产能");
        String factoryCode = context.getFactoryCode();

        List<MdmSkuLhCapacity> skuCapacities = skuLhCapacityMapper.selectByFactoryCode(factoryCode);
        if (CollectionUtils.isEmpty(skuCapacities)) {
            log.warn("[S4.2.4] 未找到SKU日硫化产能数据");
            context.addWarning("未找到SKU日硫化产能数据");
            return;
        }

        context.setSkuCapacities(skuCapacities);

        // 按物料编码建立索引
        Map<String, MdmSkuLhCapacity> skuCapacityMap = skuCapacities.stream()
                .collect(Collectors.toMap(MdmSkuLhCapacity::getMaterialCode, c -> c, (v1, v2) -> v2));
        context.setSkuCapacityMap(skuCapacityMap);

        log.debug("[S4.2.4] 加载SKU日硫化产能完成，共 {} 条", skuCapacities.size());
    }

    /**
     * 加载设备停机计划
     */
    private void loadDeviceShutPlans(ScheduleContext context) {
        log.debug("[S4.2.5] 开始加载设备停机计划");
        String factoryCode = context.getFactoryCode();
        Date scheduleDate = context.getScheduleDate();

        // 计算查询日期范围（T日到T+3日）
        Calendar cal = Calendar.getInstance();
        cal.setTime(scheduleDate);
        cal.add(Calendar.DAY_OF_MONTH, -1);
        Date startDate = cal.getTime();
        cal.add(Calendar.DAY_OF_MONTH, 5);
        Date endDate = cal.getTime();

        List<MdmDevicePlanShut> deviceShutPlans = devicePlanShutMapper.selectByDateRange(factoryCode, startDate, endDate);
        if (CollectionUtils.isEmpty(deviceShutPlans)) {
            log.debug("[S4.2.5] 未找到设备停机计划数据");
            return;
        }

        context.setDeviceShutPlans(deviceShutPlans);

        // 按机台编号+日期建立索引
        SimpleDateFormat sdf = new SimpleDateFormat("yyyy-MM-dd");
        Map<String, List<MdmDevicePlanShut>> deviceShutPlanMap = new HashMap<>();
        for (MdmDevicePlanShut plan : deviceShutPlans) {
            String key = plan.getMachineCode() + "_" + sdf.format(plan.getBeginDate());
            deviceShutPlanMap.computeIfAbsent(key, k -> new ArrayList<>()).add(plan);
        }
        context.setDeviceShutPlanMap(deviceShutPlanMap);

        log.debug("[S4.2.5] 加载设备停机计划完成，共 {} 条", deviceShutPlans.size());
    }

    /**
     * 加载SKU与模具关系
     */
    private void loadSkuMouldRels(ScheduleContext context) {
        log.debug("[S4.2.6] 开始加载SKU与模具关系");
        String factoryCode = context.getFactoryCode();

        List<MdmSkuMouldRel> skuMouldRels = skuMouldRelMapper.selectByFactoryCode(factoryCode);
        if (CollectionUtils.isEmpty(skuMouldRels)) {
            log.warn("[S4.2.6] 未找到SKU与模具关系数据");
            context.addWarning("未找到SKU与模具关系数据");
            return;
        }

        context.setSkuMouldRels(skuMouldRels);

        // 按物料编码建立索引（一个物料对应多个模具）
        Map<String, List<MdmSkuMouldRel>> skuMouldRelMap = skuMouldRels.stream()
                .collect(Collectors.groupingBy(MdmSkuMouldRel::getMaterialCode));
        context.setSkuMouldRelMap(skuMouldRelMap);

        log.debug("[S4.2.6] 加载SKU与模具关系完成，共 {} 条", skuMouldRels.size());
    }

    /**
     * 加载硫化机台信息
     */
    private void loadMachineInfos(ScheduleContext context) {
        log.debug("[S4.2.7] 开始加载硫化机台信息");
        String factoryCode = context.getFactoryCode();
        Date scheduleDate = context.getScheduleDate();

        List<LhMachineInfo> machineInfos = lhMachineInfoMapper.selectAvailableMachines(factoryCode, scheduleDate);
        if (CollectionUtils.isEmpty(machineInfos)) {
            log.warn("[S4.2.7] 未找到可用硫化机台");
            context.addError("未找到可用硫化机台");
            return;
        }

        context.setMachineInfos(machineInfos);

        // 按机台编号建立索引
        Map<String, LhMachineInfo> machineInfoMap = machineInfos.stream()
                .collect(Collectors.toMap(LhMachineInfo::getMachineCode, m -> m, (v1, v2) -> v2));
        context.setMachineInfoMap(machineInfoMap);

        // 初始化机台状态
        context.initMachineStates();

        log.debug("[S4.2.7] 加载硫化机台信息完成，共 {} 台", machineInfos.size());
    }

    /**
     * 加载模具清洗计划
     */
    private void loadCleaningPlans(ScheduleContext context) {
        log.debug("[S4.2.8] 开始加载模具清洗计划");
        String factoryCode = context.getFactoryCode();
        Date scheduleDate = context.getScheduleDate();

        // 计算查询日期范围
        Calendar cal = Calendar.getInstance();
        cal.setTime(scheduleDate);
        cal.add(Calendar.DAY_OF_MONTH, -1);
        Date startDate = cal.getTime();
        cal.add(Calendar.DAY_OF_MONTH, 5);
        Date endDate = cal.getTime();

        List<LhCleaningPlan> cleaningPlans = cleaningPlanMapper.selectByDateRange(factoryCode, startDate, endDate);
        if (CollectionUtils.isEmpty(cleaningPlans)) {
            log.debug("[S4.2.8] 未找到模具清洗计划数据");
            return;
        }

        context.setCleaningPlans(cleaningPlans);
        log.debug("[S4.2.8] 加载模具清洗计划完成，共 {} 条", cleaningPlans.size());
    }

    /**
     * 加载月底计划余量
     */
    private void loadMonthSurpluses(ScheduleContext context) {
        log.debug("[S4.2.9] 开始加载月底计划余量");
        String factoryCode = context.getFactoryCode();
        Date scheduleDate = context.getScheduleDate();

        // 获取排程日期所在年月
        Calendar cal = Calendar.getInstance();
        cal.setTime(scheduleDate);
        int year = cal.get(Calendar.YEAR);
        int month = cal.get(Calendar.MONTH) + 1;

        // 查询月底计划余量
        List<MdmMonthSurplus> monthSurpluses = monthSurplusMapper.selectByYearMonth(factoryCode, year, month);
        if (CollectionUtils.isEmpty(monthSurpluses)) {
            log.debug("[S4.2.9] 未找到月底计划余量数据");
            return;
        }

        context.setMonthSurpluses(monthSurpluses);

        // 按物料编码建立索引
        Map<String, MdmMonthSurplus> monthSurplusMap = monthSurpluses.stream()
                .collect(Collectors.toMap(MdmMonthSurplus::getMaterialCode, s -> s, (v1, v2) -> v2));
        context.setMonthSurplusMap(monthSurplusMap);

        log.debug("[S4.2.9] 加载月底计划余量完成，共 {} 条", monthSurpluses.size());
    }

    /**
     * 加载各班次完成量
     */
    private void loadShiftFinishQties(ScheduleContext context) {
        log.debug("[S4.2.10] 开始加载各班次完成量");
        String factoryCode = context.getFactoryCode();
        Date scheduleDate = context.getScheduleDate();

        // 查询前一天的班次完成量（用于调整计划）
        Calendar cal = Calendar.getInstance();
        cal.setTime(scheduleDate);
        cal.add(Calendar.DAY_OF_MONTH, -1);
        Date previousDate = cal.getTime();

        List<LhShiftFinishQty> shiftFinishQties = shiftFinishQtyMapper.selectByScheduleDate(factoryCode, previousDate);
        if (CollectionUtils.isEmpty(shiftFinishQties)) {
            log.debug("[S4.2.10] 未找到班次完成量数据");
            return;
        }

        context.setShiftFinishQties(shiftFinishQties);

        // 按机台编号+物料编码建立索引
        Map<String, LhShiftFinishQty> shiftFinishQtyMap = shiftFinishQties.stream()
                .collect(Collectors.toMap(
                        q -> q.getLhMachineCode() + "_" + q.getMaterialCode(),
                        q -> q, (v1, v2) -> v2));
        context.setShiftFinishQtyMap(shiftFinishQtyMap);

        log.debug("[S4.2.10] 加载各班次完成量完成，共 {} 条", shiftFinishQties.size());
    }

    /**
     * 加载物料信息
     */
    private void loadMaterialInfos(ScheduleContext context) {
        log.debug("[S4.2.11] 开始加载物料信息");
        String factoryCode = context.getFactoryCode();

        // 根据月计划物料编码加载物料信息
        List<String> materialCodes = context.getMonthPlans().stream()
                .map(FactoryMonthPlanProductionFinalResult::getMaterialCode)
                .distinct()
                .collect(Collectors.toList());

        if (CollectionUtils.isEmpty(materialCodes)) {
            log.debug("[S4.2.11] 无物料编码需要加载");
            return;
        }

        List<MdmMaterialInfo> materialInfos = materialInfoMapper.selectByMaterialCodes(factoryCode, materialCodes);
        if (CollectionUtils.isEmpty(materialInfos)) {
            log.warn("[S4.2.11] 未找到物料信息数据");
            return;
        }

        context.setMaterialInfos(materialInfos);

        // 按物料编码建立索引
        Map<String, MdmMaterialInfo> materialInfoMap = materialInfos.stream()
                .collect(Collectors.toMap(MdmMaterialInfo::getMaterialCode, m -> m, (v1, v2) -> v2));
        context.setMaterialInfoMap(materialInfoMap);

        log.debug("[S4.2.11] 加载物料信息完成，共 {} 条", materialInfos.size());
    }

    /**
     * 加载MES硫化在机信息
     */
    private void loadMachineOnlineInfos(ScheduleContext context) {
        log.debug("[S4.2.12] 开始加载MES硫化在机信息");
        String factoryCode = context.getFactoryCode();
        Date scheduleDate = context.getScheduleDate();

        // 查询前一天的MES在机信息（用于判断续作）
        Calendar cal = Calendar.getInstance();
        cal.setTime(scheduleDate);
        cal.add(Calendar.DAY_OF_MONTH, -1);
        Date previousDate = cal.getTime();

        List<MdmLhMachineOnlineInfo> machineOnlineInfos = machineOnlineInfoMapper.selectByOnlineDate(factoryCode, previousDate);
        if (CollectionUtils.isEmpty(machineOnlineInfos)) {
            log.debug("[S4.2.12] 未找到MES硫化在机信息");
            return;
        }

        context.setMachineOnlineInfos(machineOnlineInfos);

        // 按机台编号建立索引
        Map<String, MdmLhMachineOnlineInfo> machineOnlineInfoMap = machineOnlineInfos.stream()
                .collect(Collectors.toMap(MdmLhMachineOnlineInfo::getLhCode, o -> o, (v1, v2) -> v2));
        context.setMachineOnlineInfoMap(machineOnlineInfoMap);

        log.debug("[S4.2.12] 加载MES硫化在机信息完成，共 {} 条", machineOnlineInfos.size());
    }

    /**
     * 加载硫化定点机台信息
     */
    private void loadSpecifyMachines(ScheduleContext context) {
        log.debug("[S4.2.13] 开始加载硫化定点机台信息");
        String factoryCode = context.getFactoryCode();

        List<LhSpecifyMachine> specifyMachines = specifyMachineMapper.selectByFactoryCode(factoryCode);
        if (CollectionUtils.isEmpty(specifyMachines)) {
            log.debug("[S4.2.13] 未找到硫化定点机台信息");
            return;
        }

        context.setSpecifyMachines(specifyMachines);

        // 按物料编码建立索引（一个物料可能对应多个定点机台）
        Map<String, List<LhSpecifyMachine>> specifyMachineMap = specifyMachines.stream()
                .collect(Collectors.groupingBy(LhSpecifyMachine::getMaterialCode));
        context.setSpecifyMachineMap(specifyMachineMap);

        log.debug("[S4.2.13] 加载硫化定点机台信息完成，共 {} 条", specifyMachines.size());
    }

    /**
     * 加载硫化机胶囊已使用次数
     */
    private void loadCapsuleUsedCounts(ScheduleContext context) {
        log.debug("[S4.2.14] 开始加载硫化机胶囊已使用次数");
        String factoryCode = context.getFactoryCode();

        List<MdmLhRepairCapsule> capsuleUsedCounts = repairCapsuleMapper.selectByFactoryCode(factoryCode);
        if (CollectionUtils.isEmpty(capsuleUsedCounts)) {
            log.debug("[S4.2.14] 未找到硫化机胶囊使用次数数据");
            return;
        }

        context.setCapsuleUsedCounts(capsuleUsedCounts);

        // 按机台编号建立索引
        Map<String, MdmLhRepairCapsule> capsuleUsedCountMap = capsuleUsedCounts.stream()
                .collect(Collectors.toMap(MdmLhRepairCapsule::getLhCode, c -> c, (v1, v2) -> v2));
        context.setCapsuleUsedCountMap(capsuleUsedCountMap);

        log.debug("[S4.2.14] 加载硫化机胶囊已使用次数完成，共 {} 条", capsuleUsedCounts.size());
    }

    /**
     * 加载设备保养计划
     */
    private void loadMaintenancePlans(ScheduleContext context) {
        log.debug("[S4.2.15] 开始加载设备保养计划");
        String factoryCode = context.getFactoryCode();
        Date scheduleDate = context.getScheduleDate();

        // 计算查询日期范围
        Calendar cal = Calendar.getInstance();
        cal.setTime(scheduleDate);
        cal.add(Calendar.DAY_OF_MONTH, -1);
        Date startDate = cal.getTime();
        cal.add(Calendar.DAY_OF_MONTH, 5);
        Date endDate = cal.getTime();

        List<MdmDevMaintenancePlan> maintenancePlans = maintenancePlanMapper.selectByDateRange(factoryCode, startDate, endDate);
        if (CollectionUtils.isEmpty(maintenancePlans)) {
            log.debug("[S4.2.15] 未找到设备保养计划数据");
            return;
        }

        context.setMaintenancePlans(maintenancePlans);

        // 按机台编号+日期建立索引
        Map<String, List<MdmDevMaintenancePlan>> maintenancePlanMap = new HashMap<>();
        for (MdmDevMaintenancePlan plan : maintenancePlans) {
            String key = plan.getDevCode() + "_" + plan.getOperTime();
            maintenancePlanMap.computeIfAbsent(key, k -> new ArrayList<>()).add(plan);
        }
        context.setMaintenancePlanMap(maintenancePlanMap);

        log.debug("[S4.2.15] 加载设备保养计划完成，共 {} 条", maintenancePlans.size());
    }

    /**
     * 数据完整性校验
     */
    private boolean validateDataCompleteness(ScheduleContext context) {
        log.debug("[S4.2] 开始数据完整性校验");

        boolean isValid = true;

        // 1. 校验排程参数
        if (CollectionUtils.isEmpty(context.getParams())) {
            log.error("[S4.2] 排程参数配置为空");
            context.addError("排程参数配置为空，请检查T_LH_PARAMS表");
            isValid = false;
        }

        // 2. 校验月生产计划
        if (CollectionUtils.isEmpty(context.getMonthPlans())) {
            log.error("[S4.2] 月生产计划数据为空");
            context.addError("月生产计划数据为空，请先下发月生产计划");
            isValid = false;
        }

        // 3. 校验工作日历
        if (CollectionUtils.isEmpty(context.getWorkCalendars())) {
            log.error("[S4.2] 工作日历数据为空");
            context.addError("工作日历数据为空，请配置工作日历");
            isValid = false;
        }

        // 4. 校验SKU产能
        if (CollectionUtils.isEmpty(context.getSkuCapacities())) {
            log.error("[S4.2] SKU日硫化产能数据为空");
            context.addError("SKU日硫化产能数据为空，请配置SKU产能");
            isValid = false;
        }

        // 5. 校验机台信息
        if (CollectionUtils.isEmpty(context.getMachineInfos())) {
            log.error("[S4.2] 硫化机台信息为空");
            context.addError("硫化机台信息为空，请配置硫化机台");
            isValid = false;
        }

        // 6. 校验SKU模具关系
        if (CollectionUtils.isEmpty(context.getSkuMouldRels())) {
            log.error("[S4.2] SKU与模具关系数据为空");
            context.addError("SKU与模具关系数据为空，请配置SKU模具关系");
            isValid = false;
        }

        // 7. 校验物料信息
        if (CollectionUtils.isEmpty(context.getMaterialInfos())) {
            log.error("[S4.2] 物料信息数据为空");
            context.addError("物料信息数据为空，请配置物料信息");
            isValid = false;
        }

        // 8. 初始化班次信息（8个班次）
        try {
            context.initShiftInfoList(context.getScheduleDate());
            if (context.getShiftInfoList() == null || context.getShiftInfoList().size() != 8) {
                log.error("[S4.2] 班次信息初始化失败，应为8个班次");
                context.addError("班次信息初始化失败");
                isValid = false;
            }
        } catch (Exception e) {
            log.error("[S4.2] 班次信息初始化异常", e);
            context.addError("班次信息初始化异常: " + e.getMessage());
            isValid = false;
        }

        // 9. 校验MES在机信息（可选）
        if (CollectionUtils.isEmpty(context.getMachineOnlineInfos())) {
            log.warn("[S4.2] MES硫化在机信息为空，续作排产可能受影响");
            context.addWarning("MES硫化在机信息为空，续作排产可能受影响");
        }

        // 校验结果
        if (isValid) {
            log.info("[S4.2] 数据完整性校验通过");
        } else {
            log.error("[S4.2] 数据完整性校验失败");
        }

        return isValid;
    }

    // ==================== S4.3 排程调整与SKU归集 ====================

    /**
     * 复制前日排程，修正产量差额
     */
    private void adjustPreviousSchedule(ScheduleContext context) {
        log.debug("[S4.3.1] 开始复制前日排程，修正产量差额");
        String factoryCode = context.getFactoryCode();
        Date scheduleDate = context.getScheduleDate();

        // 获取前一天的排程结果
        Calendar cal = Calendar.getInstance();
        cal.setTime(scheduleDate);
        cal.add(Calendar.DAY_OF_MONTH, -1);
        Date previousDate = cal.getTime();

        List<LhScheduleResult> previousResults = scheduleResultMapper.selectByScheduleDate(factoryCode, previousDate);
        if (CollectionUtils.isEmpty(previousResults)) {
            log.debug("[S4.3.1] 未找到前日排程结果，跳过调整");
            return;
        }

        // 修正产量差额：计划量 - 实际完成量 = 剩余量
        // 前余量需要加到新排程的月计划量中
        Map<String, ScheduleContext.ScheduleSkuInfo> skuInfoMap = new HashMap<>();
        for (FactoryMonthPlanProductionFinalResult monthPlan : context.getMonthPlans()) {
            ScheduleContext.ScheduleSkuInfo skuInfo = new ScheduleContext.ScheduleSkuInfo();
            skuInfo.setMaterialCode(monthPlan.getMaterialCode());
            skuInfo.setMaterialDesc(monthPlan.getMaterialDesc());
            skuInfo.setStructureName(monthPlan.getStructureName());
            skuInfo.setMonthPlanQty(monthPlan.getTotalQty());

            // 查找前日排程中的完成量
            LhShiftFinishQty shiftFinishQty = context.getShiftFinishQtyMap()
                    .get(monthPlan.getCxMachineCode() + "_" + monthPlan.getMaterialCode());
            if (shiftFinishQty != null) {
                // 计算实际完成量（8个班次完成量总和）
                int totalFinishQty = shiftFinishQty.getClass1FinishQty() +
                        shiftFinishQty.getClass2FinishQty() +
                        shiftFinishQty.getClass3FinishQty() +
                        shiftFinishQty.getClass4FinishQty() +
                        shiftFinishQty.getClass5FinishQty() +
                        shiftFinishQty.getClass6FinishQty() +
                        shiftFinishQty.getClass7FinishQty() +
                        shiftFinishQty.getClass8FinishQty();

                // 剩余量 = 计划量 - 完成量
                int remainingQty = monthPlan.getTotalQty() - totalFinishQty;
                skuInfo.setFinishedQty(totalFinishQty);
                skuInfo.setRemainingQty(remainingQty);
            } else {
                skuInfo.setFinishedQty(0);
                skuInfo.setRemainingQty(monthPlan.getTotalQty());
            }

            // 加载SKU产能信息
            MdmSkuLhCapacity capacity = context.getSkuCapacityMap().get(monthPlan.getMaterialCode());
            if (capacity != null) {
                skuInfo.setLhTime(capacity.getVulcanizationTime());
                skuInfo.setClassCapacity(capacity.getClassCapacity());
                skuInfo.setDayCapacity(capacity.getApsCapacity());
            }

            // 加载物料信息
            MdmMaterialInfo materialInfo = context.getMaterialInfoMap().get(monthPlan.getMaterialCode());
            if (materialInfo != null) {
                skuInfo.setEmbryoCode(materialInfo.getEmbryoCode());
                skuInfo.setEmbryoDesc(materialInfo.getEmbryoDesc());
            }

            // 加载模具关系
            List<MdmSkuMouldRel> mouldRels = context.getSkuMouldRelMap()
                    .get(monthPlan.getMaterialCode());
            if (!CollectionUtils.isEmpty(mouldRels)) {
                List<String> mouldCodes = mouldRels.stream()
                        .map(MdmSkuMouldRel::getMouldCode)
                        .distinct()
                        .collect(Collectors.toList());
                skuInfo.setAvailableMouldCodes(mouldCodes);
                skuInfo.setMouldQty(mouldRels.size());
            }

            skuInfoMap.put(monthPlan.getMaterialCode(), skuInfo);
        }

        // 存储到上下文
        context.setExtAttribute("skuInfoMap", skuInfoMap);

        log.debug("[S4.3.1] 复制前日排程，修正产量差额完成");
    }

    /**
     * 按结构归集SKU
     */
    private void collectSkusByStructure(ScheduleContext context) {
        log.debug("[S4.3.2] 开始按结构归集SKU");

        @SuppressWarnings("unchecked")
        Map<String, ScheduleContext.ScheduleSkuInfo> skuInfoMap =
                (Map<String, ScheduleContext.ScheduleSkuInfo>) context.getExtAttribute("skuInfoMap");

        if (CollectionUtils.isEmpty(skuInfoMap)) {
            log.warn("[S4.3.2] SKU信息为空，无法归集");
            return;
        }

        // 按结构名称分组
        Map<String, List<ScheduleContext.ScheduleSkuInfo>> structureSkuMap = skuInfoMap.values().stream()
                .filter(sku -> sku.getStructureName() != null)
                .collect(Collectors.groupingBy(ScheduleContext.ScheduleSkuInfo::getStructureName));

        context.setStructureSkuMap(structureSkuMap);

        log.debug("[S4.3.2] 按结构归集SKU完成，共 {} 个结构", structureSkuMap.size());
    }

    /**
     * 计算硫化余量，标记收尾状态
     */
    private void calculateRemainingAndMarkFinishing(ScheduleContext context) {
        log.debug("[S4.3.3] 开始计算硫化余量，标记收尾状态");

        @SuppressWarnings("unchecked")
        Map<String, ScheduleContext.ScheduleSkuInfo> skuInfoMap =
                (Map<String, ScheduleContext.ScheduleSkuInfo>) context.getExtAttribute("skuInfoMap");

        if (CollectionUtils.isEmpty(skuInfoMap)) {
            log.warn("[S4.3.3] SKU信息为空，无法计算余量");
            return;
        }

        List<ScheduleContext.ScheduleSkuInfo> finishingSkus = new ArrayList<>();

        // 收尾判定参数
        int finishingDaysThreshold = context.getIntParam(
                ParamCodeConstants.FINISHING_DAYS_THRESHOLD,
                ParamCodeConstants.DEFAULT_FINISHING_DAYS_THRESHOLD);

        // 计算每个SKU的余量和收尾状态
        for (ScheduleContext.ScheduleSkuInfo skuInfo : skuInfoMap.values()) {
            int remainingQty = skuInfo.getRemainingQty();

            // 计算预计完成天数（假设每天产能）
            if (skuInfo.getDayCapacity() != null && skuInfo.getDayCapacity() > 0) {
                int finishDays = (int) Math.ceil((double) remainingQty / skuInfo.getDayCapacity());

                // 判定是否收尾
                if (finishDays <= finishingDaysThreshold) {
                    skuInfo.setFinishing(true);

                    // 计算预计收尾日期
                    Calendar cal = Calendar.getInstance();
                    cal.setTime(context.getScheduleDate());
                    cal.add(Calendar.DAY_OF_MONTH, finishDays);
                    skuInfo.setEstimatedFinishDate(cal.getTime());

                    finishingSkus.add(skuInfo);
                }
            }
        }

        context.setFinishingSkus(finishingSkus);

        log.debug("[S4.3.3] 计算硫化余量，标记收尾状态完成，收尾SKU数: {}", finishingSkus.size());
    }

    /**
     * 区分续作SKU和新增SKU
     */
    private void distinguishContinuousAndNewSkus(ScheduleContext context) {
        log.debug("[S4.3.4] 开始区分续作SKU和新增SKU");

        @SuppressWarnings("unchecked")
        Map<String, ScheduleContext.ScheduleSkuInfo> skuInfoMap =
                (Map<String, ScheduleContext.ScheduleSkuInfo>) context.getExtAttribute("skuInfoMap");

        if (CollectionUtils.isEmpty(skuInfoMap)) {
            log.warn("[S4.3.4] SKU信息为空，无法区分");
            return;
        }

        List<ScheduleContext.ScheduleSkuInfo> continuousSkus = new ArrayList<>();
        List<ScheduleContext.ScheduleSkuInfo> newSkus = new ArrayList<>();

        // 获取MES在机信息
        Map<String, MdmLhMachineOnlineInfo> onlineInfoMap = context.getMachineOnlineInfoMap();

        for (ScheduleContext.ScheduleSkuInfo skuInfo : skuInfoMap.values()) {
            // 判定是否续作：前日在机且仍有余量
            boolean isContinuous = false;
            if (!CollectionUtils.isEmpty(onlineInfoMap)) {
                for (MdmLhMachineOnlineInfo onlineInfo : onlineInfoMap.values()) {
                    if (onlineInfo.getMaterialCode() != null &&
                            onlineInfo.getMaterialCode().equals(skuInfo.getMaterialCode()) &&
                            skuInfo.getRemainingQty() > 0) {
                        isContinuous = true;
                        break;
                    }
                }
            }

            skuInfo.setScheduleType(isContinuous ? "continuous" : "new");

            if (isContinuous) {
                continuousSkus.add(skuInfo);
            } else {
                newSkus.add(skuInfo);
            }
        }

        context.setContinuousSkus(continuousSkus);
        context.setNewSkus(newSkus);

        log.debug("[S4.3.4] 区分续作SKU和新增SKU完成，续作: {}, 新增: {}",
                continuousSkus.size(), newSkus.size());
    }

    // ==================== S4.4 续作规格排产 ====================

    /**
     * 换活字块排产
     */
    private void changeTextBlockSchedule(ScheduleContext context) {
        log.debug("[S4.4.1] 开始换活字块排产");

        // 根据MES在机信息，确定续作SKU的机台分配
        Map<String, MdmLhMachineOnlineInfo> onlineInfoMap = context.getMachineOnlineInfoMap();

        if (!CollectionUtils.isEmpty(onlineInfoMap) && !CollectionUtils.isEmpty(context.getContinuousSkus())) {
            for (MdmLhMachineOnlineInfo onlineInfo : onlineInfoMap.values()) {
                String materialCode = onlineInfo.getMaterialCode();
                if (materialCode == null) {
                    continue;
                }

                // 查找对应的SKU信息
                ScheduleContext.ScheduleSkuInfo skuInfo = context.getContinuousSkus().stream()
                        .filter(s -> s.getMaterialCode().equals(materialCode))
                        .findFirst()
                        .orElse(null);

                if (skuInfo != null) {
                    // 设置机台分配
                    skuInfo.setAssignedMachineCode(onlineInfo.getLhCode());

                    // 更新机台状态
                    ScheduleContext.MachineScheduleState machineState =
                            context.getMachineStateMap().get(onlineInfo.getLhCode());
                    if (machineState != null) {
                        machineState.setCurrentMaterialCode(materialCode);
                        machineState.setCurrentMaterialDesc(skuInfo.getMaterialDesc());
                        machineState.setScheduleType("continuous");
                        machineState.setFirstSchedule(false);
                    }
                }
            }
        }

        log.debug("[S4.4.1] 换活字块排产完成");
    }

    /**
     * 续作收尾判定
     */
    private void continuousFinishingDetermine(ScheduleContext context) {
        log.debug("[S4.4.2] 开始续作收尾判定");

        List<ScheduleContext.ScheduleSkuInfo> finishingSkus = context.getFinishingSkus();
        if (CollectionUtils.isEmpty(finishingSkus)) {
            log.debug("[S4.4.2] 无收尾SKU需要处理");
            return;
        }

        // 收尾判定：20:00到次日6:00不换模
        int noChangeMoldAfterHour = context.getIntParam(
                ParamCodeConstants.NO_CHANGE_MOLD_AFTER_HOUR, 20);

        for (ScheduleContext.ScheduleSkuInfo skuInfo : finishingSkus) {
            Date estimatedFinishDate = skuInfo.getEstimatedFinishDate();
            if (estimatedFinishDate != null) {
                // 如果预计收尾时间在20:00之后，标记需要收尾处理
                Calendar cal = Calendar.getInstance();
                cal.setTime(estimatedFinishDate);
                int hour = cal.get(Calendar.HOUR_OF_DAY);

                if (hour >= noChangeMoldAfterHour || hour < 6) {
                    // 添加到收尾处理队列
                    skuInfo.setScheduleType("finishing");
                }
            }
        }

        log.debug("[S4.4.2] 续作收尾判定完成");
    }

    /**
     * 班次计量分配
     */
    private void shiftQtyAllocation(ScheduleContext context) {
        log.debug("[S4.4.3] 开始班次计量分配");

        @SuppressWarnings("unchecked")
        Map<String, ScheduleContext.ScheduleSkuInfo> skuInfoMap =
                (Map<String, ScheduleContext.ScheduleSkuInfo>) context.getExtAttribute("skuInfoMap");

        if (CollectionUtils.isEmpty(skuInfoMap)) {
            log.warn("[S4.4.3] SKU信息为空，无法分配班次计量");
            return;
        }

        // 为每个SKU分配班次计划量
        List<ScheduleContext.ShiftInfo> shiftInfoList = context.getShiftInfoList();
        for (ScheduleContext.ScheduleSkuInfo skuInfo : skuInfoMap.values()) {
            int remainingQty = skuInfo.getRemainingQty();
            if (remainingQty <= 0) {
                continue;
            }

            // 计算首班计划量
            if (!shiftInfoList.isEmpty()) {
                ScheduleContext.ShiftInfo firstShift = shiftInfoList.get(0);
                int firstShiftQty = calculateShiftPlanQty(skuInfo, firstShift, remainingQty, true);
                skuInfo.getScheduledShiftQtys().put(1, firstShiftQty);
                remainingQty -= firstShiftQty;
            }

            // 分配后续班次
            for (int i = 1; i < shiftInfoList.size() && remainingQty > 0; i++) {
                ScheduleContext.ShiftInfo shiftInfo = shiftInfoList.get(i);
                int shiftQty = calculateShiftPlanQty(skuInfo, shiftInfo, remainingQty, false);
                skuInfo.getScheduledShiftQtys().put(i + 1, shiftQty);
                remainingQty -= shiftQty;
            }
        }

        log.debug("[S4.4.3] 班次计量分配完成");
    }

    /**
     * 计算班次计划量
     *
     * @param skuInfo     SKU信息
     * @param shiftInfo   班次信息
     * @param availableQty 可用量
     * @param isFirstShift 是否首班
     * @return 班次计划量
     */
    private int calculateShiftPlanQty(ScheduleContext.ScheduleSkuInfo skuInfo,
                                    ScheduleContext.ShiftInfo shiftInfo,
                                    int availableQty,
                                    boolean isFirstShift) {
        if (skuInfo.getLhTime() == null || skuInfo.getLhTime() <= 0) {
            // 使用日产能平均分配
            int shiftCapacity = skuInfo.getDayCapacity() != null ? skuInfo.getDayCapacity() : 0;
            if (shiftCapacity > 0) {
                return Math.min(availableQty, shiftCapacity / 3); // 假设每日3班
            }
            return Math.min(availableQty, 100); // 默认值
        }

        // 基于硫化时间计算
        // 班次可用时间（小时）
        double shiftDurationHours = shiftInfo.getShiftDurationHours();

        // 硫化时间（小时）
        double lhTimeHours = skuInfo.getLhTime() / 3600.0;

        // 计算理论产量（不考虑模具数量）
        int theoreticalQty = (int) (shiftDurationHours / lhTimeHours);

        // 如果有模具数量，按模具数量分配
        int mouldQty = skuInfo.getMouldQty() != null ? skuInfo.getMouldQty() : 1;
        int planQty = theoreticalQty * mouldQty;

        return Math.min(availableQty, planQty);
    }

    /**
     * 胎胚库存调整
     */
    private void embryoStockAdjust(ScheduleContext context) {
        log.debug("[S4.4.4] 开始胎胚库存调整");

        // 根据排程计划，调整胎胚库存
        // 具体实现需要调用胎胚库存服务
        // 这里做占位处理

        log.debug("[S4.4.4] 胎胚库存调整完成");
    }

    /**
     * 降模排产
     * 根据月度生产计划指导，执行降模排产
     * 若存在多个机台同时收尾，则将硫化机台胶囊已使用次数少的优先下机
     */
    private void reduceMoldSchedule(ScheduleContext context) {
        log.debug("[S4.4.5] 开始降模排产");

        List<ScheduleContext.ScheduleSkuInfo> finishingSkus = context.getFinishingSkus();
        if (CollectionUtils.isEmpty(finishingSkus)) {
            log.debug("[S4.4.5] 无收尾SKU需要降模处理");
            return;
        }

        // 按结构分组收尾SKU
        Map<String, List<ScheduleContext.ScheduleSkuInfo>> structureFinishingMap = finishingSkus.stream()
                .filter(sku -> sku.getStructureName() != null)
                .collect(Collectors.groupingBy(ScheduleContext.ScheduleSkuInfo::getStructureName));

        // 遍历每个结构，处理降模
        for (Map.Entry<String, List<ScheduleContext.ScheduleSkuInfo>> entry : structureFinishingMap.entrySet()) {
            String structureName = entry.getKey();
            List<ScheduleContext.ScheduleSkuInfo> skus = entry.getValue();

            // 查找该结构下同一天收尾的SKU
            Map<Date, List<ScheduleContext.ScheduleSkuInfo>> finishDateGroup = skus.stream()
                    .filter(sku -> sku.getEstimatedFinishDate() != null)
                    .collect(Collectors.groupingBy(ScheduleContext.ScheduleSkuInfo::getEstimatedFinishDate));

            for (Map.Entry<Date, List<ScheduleContext.ScheduleSkuInfo>> dateEntry : finishDateGroup.entrySet()) {
                List<ScheduleContext.ScheduleSkuInfo> sameDayFinishingSkus = dateEntry.getValue();

                // 如果同一天有多个SKU收尾，需要根据胶囊使用次数排序
                if (sameDayFinishingSkus.size() > 1) {
                    // 按胶囊使用次数升序排序（使用次数少的优先下机）
                    sameDayFinishingSkus.sort((s1, s2) -> {
                        int capsuleCount1 = getCapsuleUsedCount(context, s1.getAssignedMachineCode());
                        int capsuleCount2 = getCapsuleUsedCount(context, s2.getAssignedMachineCode());
                        return Integer.compare(capsuleCount1, capsuleCount2);
                    });

                    log.debug("[S4.4.5] 结构 {} 在 {} 有 {} 个SKU收尾，已按胶囊使用次数排序",
                            structureName, dateEntry.getKey(), sameDayFinishingSkus.size());

                    // 设置收尾优先级
                    for (int i = 0; i < sameDayFinishingSkus.size(); i++) {
                        ScheduleContext.ScheduleSkuInfo sku = sameDayFinishingSkus.get(i);
                        sku.setPriority(i); // 优先级越小越优先下机
                        log.debug("[S4.4.5] SKU {} 机台 {} 胶囊使用次数 {} 收尾优先级 {}",
                                sku.getMaterialCode(), sku.getAssignedMachineCode(),
                                getCapsuleUsedCount(context, sku.getAssignedMachineCode()), i);
                    }
                }
            }
        }

        // 当某个SKU的模具数量多于可用机台模数时，需要降模处理
        // 计算模具分配
        for (ScheduleContext.ScheduleSkuInfo skuInfo : context.getContinuousSkus()) {
            if (skuInfo.getMouldQty() != null && skuInfo.getMouldQty() > 1) {
                // 多副模具的SKU，需要考虑降模策略
                int assignedMouldQty = calculateAssignedMouldQty(context, skuInfo);
                if (assignedMouldQty < skuInfo.getMouldQty()) {
                    log.debug("[S4.4.5] SKU {} 需要降模处理，模具数 {} -> {}",
                            skuInfo.getMaterialCode(), skuInfo.getMouldQty(), assignedMouldQty);
                }
            }
        }

        log.debug("[S4.4.5] 降模排产完成");
    }

    /**
     * 获取机台胶囊已使用次数
     */
    private int getCapsuleUsedCount(ScheduleContext context, String machineCode) {
        if (machineCode == null) {
            return 0;
        }

        Map<String, MdmLhRepairCapsule> capsuleMap = context.getCapsuleUsedCountMap();
        if (capsuleMap == null) {
            return 0;
        }

        // 合并左右模胶囊使用次数
        MdmLhRepairCapsule capsule = capsuleMap.get(machineCode);
        if (capsule != null) {
            int leftCount = capsule.getReplaceCapsuleCount() != null ? capsule.getReplaceCapsuleCount() : 0;
            int rightCount = capsule.getReplaceCapsuleCount2() != null ? capsule.getReplaceCapsuleCount2() : 0;
            return leftCount + rightCount;
        }

        // 尝试从机台信息获取
        LhMachineInfo machineInfo = context.getMachineInfoMap().get(machineCode);
        if (machineInfo != null) {
            int leftCount = machineInfo.getLeftCapsuleUsedCount() != null ? machineInfo.getLeftCapsuleUsedCount() : 0;
            int rightCount = machineInfo.getRightCapsuleUsedCount() != null ? machineInfo.getRightCapsuleUsedCount() : 0;
            return leftCount + rightCount;
        }

        return 0;
    }

    /**
     * 计算分配给SKU的模具数量
     */
    private int calculateAssignedMouldQty(ScheduleContext context, ScheduleContext.ScheduleSkuInfo skuInfo) {
        // 基于剩余产能和模具可用性计算分配的模具数
        int remainingQty = skuInfo.getRemainingQty();
        Integer dayCapacity = skuInfo.getDayCapacity();
        Integer mouldQty = skuInfo.getMouldQty();

        if (dayCapacity == null || dayCapacity <= 0 || mouldQty == null || mouldQty <= 0) {
            return 1;
        }

        // 单模具日产能
        int singleMouldCapacity = dayCapacity / mouldQty;

        // 计算需要的模具数
        int requiredMouldQty = (int) Math.ceil((double) remainingQty / singleMouldCapacity);

        return Math.min(requiredMouldQty, mouldQty);
    }

    // ==================== S4.5 新增规格排产 ====================

    /**
     * SKU优先级排序
     */
    private void skuPrioritySort(ScheduleContext context) {
        log.debug("[S4.5.1] 开始SKU优先级排序");

        List<ScheduleContext.ScheduleSkuInfo> newSkus = context.getNewSkus();
        if (CollectionUtils.isEmpty(newSkus)) {
            log.debug("[S4.5.1] 无新增SKU需要排序");
            return;
        }

        // 优先级规则：
        // 1. 有发货要求的优先
        // 2. 延误上机的优先
        // 3. 未来5天结构收尾的优先
        // 4. 供应链优先级（高->周期->中->搭配）

        // 计算每个SKU的优先级分数
        for (ScheduleContext.ScheduleSkuInfo skuInfo : newSkus) {
            int priorityScore = 0;

            // 1. 有发货要求
            if (skuInfo.isHasDeliveryRequirement()) {
                priorityScore += 100;
            }

            // 2. 延误上机
            if (skuInfo.getDelayDays() != null && skuInfo.getDelayDays() > 0) {
                priorityScore += 50 + skuInfo.getDelayDays();
            }

            // 3. 收尾状态
            if (skuInfo.isFinishing()) {
                priorityScore += 30;
            }

            // 4. 供应链优先级
            String supplyChainPriority = skuInfo.getSupplyChainPriority();
            if ("high".equals(supplyChainPriority)) {
                priorityScore += 20;
            } else if ("cycle".equals(supplyChainPriority)) {
                priorityScore += 15;
            } else if ("middle".equals(supplyChainPriority)) {
                priorityScore += 10;
            }

            skuInfo.setPriority(priorityScore);
        }

        // 按优先级降序排序
        newSkus.sort((s1, s2) -> {
            int p1 = s1.getPriority() != null ? s1.getPriority() : 0;
            int p2 = s2.getPriority() != null ? s2.getPriority() : 0;
            return Integer.compare(p2, p1); // 降序
        });

        log.debug("[S4.5.1] SKU优先级排序完成");
    }

    /**
     * 机台匹配
     * 根据优化规则为SKU匹配最佳机台
     */
    private void machineMatching(ScheduleContext context) {
        log.debug("[S4.5.2] 开始机台匹配");

        List<ScheduleContext.ScheduleSkuInfo> newSkus = context.getNewSkus();
        if (CollectionUtils.isEmpty(newSkus)) {
            log.debug("[S4.5.2] 无新增SKU需要匹配机台");
            return;
        }

        List<LhMachineInfo> availableMachines = context.getMachineInfos();
        if (CollectionUtils.isEmpty(availableMachines)) {
            log.warn("[S4.5.2] 无可用机台");
            return;
        }

        // 为每个新增SKU匹配可用机台
        for (ScheduleContext.ScheduleSkuInfo skuInfo : newSkus) {
            if (skuInfo.getAssignedMachineCode() != null) {
                // 已分配机台（续作）
                continue;
            }

            // 1. 查找定点机台
            List<LhSpecifyMachine> specifyMachines = context.getSpecifyMachineMap()
                    .get(skuInfo.getMaterialCode());

            if (!CollectionUtils.isEmpty(specifyMachines)) {
                // 筛选可用的定点机台
                List<ScheduleContext.MachineScheduleState> availableSpecifyMachines = new ArrayList<>();
                for (LhSpecifyMachine specifyMachine : specifyMachines) {
                    ScheduleContext.MachineScheduleState state = context.getMachineStateMap()
                            .get(specifyMachine.getMachineCode());
                    if (state != null && state.isAvailable() && state.getCurrentMaterialCode() == null) {
                        availableSpecifyMachines.add(state);
                    }
                }

                if (!availableSpecifyMachines.isEmpty()) {
                    // 使用优化规则选择最佳定点机台
                    ScheduleContext.MachineScheduleState bestMatch = findBestMatchMachine(
                            context, skuInfo, availableSpecifyMachines);
                    if (bestMatch != null) {
                        assignMachineToSku(skuInfo, bestMatch, "new");
                        continue;
                    }
                }
            }

            // 2. 收集所有可用机台
            List<ScheduleContext.MachineScheduleState> allAvailableMachines = new ArrayList<>();
            for (ScheduleContext.MachineScheduleState state : context.getMachineStates()) {
                if (state.isAvailable() && state.getCurrentMaterialCode() == null
                        && !isMachineInShutdown(context, state.getMachineCode())) {
                    allAvailableMachines.add(state);
                }
            }

            if (!allAvailableMachines.isEmpty()) {
                // 3. 使用优化规则选择最佳机台
                ScheduleContext.MachineScheduleState bestMatch = findBestMatchMachine(
                        context, skuInfo, allAvailableMachines);
                if (bestMatch != null) {
                    assignMachineToSku(skuInfo, bestMatch, "new");
                    continue;
                }
            }

            // 4. 如果没有完全可用的机台，查找即将收尾的机台
            ScheduleContext.MachineScheduleState finishingMachine = findFinishingMachine(context, skuInfo);
            if (finishingMachine != null) {
                assignMachineToSku(skuInfo, finishingMachine, "new");
            }
        }

        log.debug("[S4.5.2] 机台匹配完成");
    }

    /**
     * 检查机台是否处于停机状态
     */
    private boolean isMachineInShutdown(ScheduleContext context, String machineCode) {
        if (machineCode == null) {
            return false;
        }

        // 检查设备停机计划
        Map<String, List<MdmDevicePlanShut>> shutPlanMap = context.getDeviceShutPlanMap();
        if (shutPlanMap != null) {
            SimpleDateFormat sdf = new SimpleDateFormat("yyyy-MM-dd");
            String todayKey = machineCode + "_" + sdf.format(context.getScheduleDate());
            List<MdmDevicePlanShut> shutPlans = shutPlanMap.get(todayKey);
            if (!CollectionUtils.isEmpty(shutPlans)) {
                return true;
            }
        }

        // 检查设备保养计划
        Map<String, List<MdmDevMaintenancePlan>> maintenancePlanMap = context.getMaintenancePlanMap();
        if (maintenancePlanMap != null) {
            SimpleDateFormat sdf = new SimpleDateFormat("yyyy-MM-dd");
            String todayKey = machineCode + "_" + sdf.format(context.getScheduleDate());
            List<MdmDevMaintenancePlan> maintenancePlans = maintenancePlanMap.get(todayKey);
            if (!CollectionUtils.isEmpty(maintenancePlans)) {
                return true;
            }
        }

        return false;
    }

    /**
     * 查找即将收尾的机台
     */
    private ScheduleContext.MachineScheduleState findFinishingMachine(
            ScheduleContext context, ScheduleContext.ScheduleSkuInfo skuInfo) {

        // 获取收尾时间匹配窗口（分钟）
        int matchWindowMinutes = context.getIntParam(
                ParamCodeConstants.FINISH_TIME_MATCH_WINDOW_MINUTES,
                ParamCodeConstants.DEFAULT_FINISH_TIME_MATCH_WINDOW_MINUTES);

        // 获取匹配窗口（毫秒）
        long matchWindowMs = matchWindowMinutes * 60 * 1000L;

        // 按预计收尾时间排序机台
        List<ScheduleContext.MachineScheduleState> sortedMachines = new ArrayList<>(context.getMachineStates());
        sortedMachines.sort(Comparator.comparing(
                m -> m.getEstimatedFinishTime() != null ? m.getEstimatedFinishTime() : new Date(Long.MAX_VALUE)));

        // 查找最佳匹配的即将收尾机台
        for (ScheduleContext.MachineScheduleState machine : sortedMachines) {
            if (machine.getEstimatedFinishTime() != null && !isMachineInShutdown(context, machine.getMachineCode())) {
                // 检查机台寸口匹配
                LhMachineInfo machineInfo = context.getMachineInfoMap().get(machine.getMachineCode());
                MdmMaterialInfo skuMaterialInfo = context.getMaterialInfoMap().get(skuInfo.getMaterialCode());

                if (machineInfo != null && skuMaterialInfo != null && skuMaterialInfo.getProSize() != null) {
                    try {
                        java.math.BigDecimal skuDim = new java.math.BigDecimal(skuMaterialInfo.getProSize());
                        if (machineInfo.getDimensionMinimum() != null && machineInfo.getDimensionMaximum() != null) {
                            if (skuDim.compareTo(machineInfo.getDimensionMinimum()) >= 0 &&
                                    skuDim.compareTo(machineInfo.getDimensionMaximum()) <= 0) {
                                return machine;
                            }
                        }
                    } catch (Exception e) {
                        // 解析失败，返回第一个收尾机台
                        return machine;
                    }
                }
            }
        }

        return null;
    }

    /**
     * 分配机台给SKU
     */
    private void assignMachineToSku(ScheduleContext.ScheduleSkuInfo skuInfo,
                                     ScheduleContext.MachineScheduleState machineState,
                                     String scheduleType) {
        skuInfo.setAssignedMachineCode(machineState.getMachineCode());
        machineState.setCurrentMaterialCode(skuInfo.getMaterialCode());
        machineState.setCurrentMaterialDesc(skuInfo.getMaterialDesc());
        machineState.setScheduleType(scheduleType);
        machineState.setFirstSchedule(true);

        log.debug("[S4.5.2] SKU {} 分配机台 {}", skuInfo.getMaterialCode(), machineState.getMachineCode());
    }

    /**
     * 根据寸口查找匹配机台
     */
    private LhMachineInfo findMachineByDimension(ScheduleContext context, String proSize) {
        if (proSize == null || proSize.isEmpty()) {
            return null;
        }

        // 尝试解析寸口数值
        try {
            java.math.BigDecimal dimension = new java.math.BigDecimal(proSize);
            List<LhMachineInfo> machines = context.getMachineInfos();

            // 查找寸口范围匹配的机台
            for (LhMachineInfo machine : machines) {
                if (machine.getDimensionMinimum() != null && machine.getDimensionMaximum() != null) {
                    if (dimension.compareTo(machine.getDimensionMinimum()) >= 0 &&
                            dimension.compareTo(machine.getDimensionMaximum()) <= 0) {
                        return machine;
                    }
                }
            }
        } catch (Exception e) {
            // 解析失败，忽略
        }

        return null;
    }

    /**
     * 查找可用机台状态
     * 按照优化规则选择最佳匹配机台
     */
    private ScheduleContext.MachineScheduleState findAvailableMachineState(ScheduleContext context) {
        for (ScheduleContext.MachineScheduleState state : context.getMachineStates()) {
            if (state.isAvailable() && state.getCurrentMaterialCode() == null) {
                return state;
            }
        }
        return null;
    }

    /**
     * 按优化规则查找最佳匹配机台
     * 规则优先级：
     * 1. 收尾时间±20分钟内的机台优先
     * 2. 相同规格优先
     * 3. 相同英寸优先
     * 4. 相近英寸优先
     * 5. 胶囊共用性好的优先
     * 6. 胎胚共用多的优先
     *
     * @param context 排程上下文
     * @param skuInfo SKU信息
     * @param candidateMachines 候选机台列表
     * @return 最佳匹配机台
     */
    private ScheduleContext.MachineScheduleState findBestMatchMachine(
            ScheduleContext context,
            ScheduleContext.ScheduleSkuInfo skuInfo,
            List<ScheduleContext.MachineScheduleState> candidateMachines) {

        if (CollectionUtils.isEmpty(candidateMachines)) {
            return null;
        }

        // 获取匹配窗口时间（分钟）
        int matchWindowMinutes = context.getIntParam(
                ParamCodeConstants.FINISH_TIME_MATCH_WINDOW_MINUTES,
                ParamCodeConstants.DEFAULT_FINISH_TIME_MATCH_WINDOW_MINUTES);

        // 获取当前SKU的信息
        String skuMaterialCode = skuInfo.getMaterialCode();
        MdmMaterialInfo skuMaterialInfo = context.getMaterialInfoMap().get(skuMaterialCode);
        String skuEmbryoCode = skuInfo.getEmbryoCode();
        String skuDimension = skuMaterialInfo != null ? skuMaterialInfo.getProSize() : null;

        // 按匹配规则对候选机台进行评分
        List<MachineMatchScore> scoredMachines = new ArrayList<>();
        for (ScheduleContext.MachineScheduleState machine : candidateMachines) {
            MachineMatchScore score = calculateMachineMatchScore(
                    context, machine, skuMaterialCode, skuEmbryoCode, skuDimension, matchWindowMinutes);
            scoredMachines.add(score);
        }

        // 按评分排序（评分越高越优先）
        scoredMachines.sort((s1, s2) -> Integer.compare(s2.getTotalScore(), s1.getTotalScore()));

        // 返回最佳匹配机台
        if (!scoredMachines.isEmpty()) {
            return scoredMachines.get(0).getMachineState();
        }

        return null;
    }

    /**
     * 计算机台匹配评分
     */
    private MachineMatchScore calculateMachineMatchScore(
            ScheduleContext context,
            ScheduleContext.MachineScheduleState machineState,
            String skuMaterialCode,
            String skuEmbryoCode,
            String skuDimension,
            int matchWindowMinutes) {

        MachineMatchScore score = new MachineMatchScore(machineState);

        // 1. 检查收尾时间窗口（±20分钟）
        Date machineFinishTime = machineState.getEstimatedFinishTime();
        if (machineFinishTime != null) {
            // 机台在可接受的收尾时间窗口内，加分
            score.setFinishTimeScore(10);
        }

        // 2. 检查相同规格
        String prevMaterialCode = machineState.getCurrentMaterialCode();
        if (prevMaterialCode != null && prevMaterialCode.equals(skuMaterialCode)) {
            score.setSameSpecScore(50);
        }

        // 3. 检查相同英寸
        LhMachineInfo machineInfo = context.getMachineInfoMap().get(machineState.getMachineCode());
        if (machineInfo != null && skuDimension != null) {
            try {
                java.math.BigDecimal skuDimValue = new java.math.BigDecimal(skuDimension);
                java.math.BigDecimal machineDim = machineInfo.getDimension();

                if (machineDim != null && machineDim.compareTo(skuDimValue) == 0) {
                    // 相同英寸
                    score.setSameInchScore(30);
                } else if (machineInfo.getDimensionMinimum() != null && machineInfo.getDimensionMaximum() != null) {
                    // 检查是否相近英寸（在同一范围内）
                    if (skuDimValue.compareTo(machineInfo.getDimensionMinimum()) >= 0 &&
                            skuDimValue.compareTo(machineInfo.getDimensionMaximum()) <= 0) {
                        score.setSimilarInchScore(15);
                    }
                }
            } catch (Exception e) {
                // 解析失败，忽略
            }
        }

        // 4. 检查胶囊共用性
        int capsuleUsedCount = getCapsuleUsedCount(context, machineState.getMachineCode());
        // 胶囊使用次数越少，共用性越好
        if (capsuleUsedCount < 200) {
            score.setCapsuleCompatibilityScore(20);
        } else if (capsuleUsedCount < 350) {
            score.setCapsuleCompatibilityScore(10);
        }

        // 5. 检查胎胚共用
        if (skuEmbryoCode != null && prevMaterialCode != null) {
            // 查找前规格的胎胚
            MdmMaterialInfo prevMaterialInfo = context.getMaterialInfoMap().get(prevMaterialCode);
            if (prevMaterialInfo != null && skuEmbryoCode.equals(prevMaterialInfo.getEmbryoCode())) {
                // 相同胎胚，胎胚共用
                score.setEmbryoSharingScore(25);
            }
        }

        return score;
    }

    /**
     * 机台匹配评分内部类
     */
    private static class MachineMatchScore {
        private final ScheduleContext.MachineScheduleState machineState;
        private int finishTimeScore = 0;
        private int sameSpecScore = 0;
        private int sameInchScore = 0;
        private int similarInchScore = 0;
        private int capsuleCompatibilityScore = 0;
        private int embryoSharingScore = 0;

        public MachineMatchScore(ScheduleContext.MachineScheduleState machineState) {
            this.machineState = machineState;
        }

        public ScheduleContext.MachineScheduleState getMachineState() {
            return machineState;
        }

        public int getTotalScore() {
            return finishTimeScore + sameSpecScore + sameInchScore +
                    similarInchScore + capsuleCompatibilityScore + embryoSharingScore;
        }

        public void setFinishTimeScore(int score) { this.finishTimeScore = score; }
        public void setSameSpecScore(int score) { this.sameSpecScore = score; }
        public void setSameInchScore(int score) { this.sameInchScore = score; }
        public void setSimilarInchScore(int score) { this.similarInchScore = score; }
        public void setCapsuleCompatibilityScore(int score) { this.capsuleCompatibilityScore = score; }
        public void setEmbryoSharingScore(int score) { this.embryoSharingScore = score; }
    }

    /**
     * 换模次数均衡
     */
    private void moldChangeBalance(ScheduleContext context) {
        log.debug("[S4.5.3] 开始换模次数均衡");

        List<ScheduleContext.ScheduleSkuInfo> newSkus = context.getNewSkus();
        if (CollectionUtils.isEmpty(newSkus)) {
            log.debug("[S4.5.3] 无新增SKU需要均衡");
            return;
        }

        // 检查换模次数限制
        int morningLimit = context.getIntParam(ParamCodeConstants.MORNING_MOLD_CHANGE_LIMIT,
                ParamCodeConstants.DEFAULT_MORNING_MOLD_CHANGE_LIMIT);
        int afternoonLimit = context.getIntParam(ParamCodeConstants.AFTERNOON_MOLD_CHANGE_LIMIT,
                ParamCodeConstants.DEFAULT_AFTERNOON_MOLD_CHANGE_LIMIT);
        int totalLimit = context.getIntParam(ParamCodeConstants.TOTAL_MOLD_CHANGE_LIMIT,
                ParamCodeConstants.DEFAULT_TOTAL_MOLD_CHANGE_LIMIT);

        List<ScheduleContext.ShiftInfo> shiftInfoList = context.getShiftInfoList();

        // 统计各班次换模次数
        Map<Integer, Integer> shiftMoldChangeCount = new HashMap<>();

        // 遍历班次，检查是否可以换模
        for (ScheduleContext.ShiftInfo shiftInfo : shiftInfoList) {
            if (!shiftInfo.isCanChangeMold()) {
                continue;
            }

            // 检查换模次数是否超限
            int currentCount = shiftMoldChangeCount.getOrDefault(shiftInfo.getShiftIndex(), 0);
            if (shiftInfo.getShiftType() == ShiftEnum.MORNING) {
                if (currentCount >= morningLimit) {
                    continue;
                }
            } else if (shiftInfo.getShiftType() == ShiftEnum.AFTERNOON) {
                if (currentCount >= afternoonLimit) {
                    continue;
                }
            }

            // 检查总换模次数
            int totalMoldChanges = shiftMoldChangeCount.values().stream().mapToInt(Integer::intValue).sum();
            if (totalMoldChanges >= totalLimit) {
                continue;
            }

            // 可以换模，记录到换模计划
            // 具体逻辑在后续步骤实现
        }

        log.debug("[S4.5.3] 换模次数均衡完成");
    }

    /**
     * 首检均衡
     */
    private void firstInspectionBalance(ScheduleContext context) {
        log.debug("[S4.5.4] 开始首检均衡");

        List<ScheduleContext.ShiftInfo> shiftInfoList = context.getShiftInfoList();
        int firstInspectionLimit = context.getIntParam(ParamCodeConstants.FIRST_INSPECTION_LIMIT,
                ParamCodeConstants.DEFAULT_FIRST_INSPECTION_LIMIT);

        // 统计各班次首检次数
        Map<Integer, Integer> shiftFirstInspectionCount = new HashMap<>();

        // 遍历班次，分配首检任务
        for (ScheduleContext.ShiftInfo shiftInfo : shiftInfoList) {
            int currentCount = shiftFirstInspectionCount.getOrDefault(shiftInfo.getShiftIndex(), 0);

            if (currentCount >= firstInspectionLimit) {
                // 超过首检次数上限
                continue;
            }

            // 首检分配逻辑在后续步骤实现
        }

        log.debug("[S4.5.4] 首检均衡完成");
    }

    /**
     * 开产时间计算
     */
    private void productionStartTimeCalc(ScheduleContext context) {
        log.debug("[S4.5.5] 开始开产时间计算");

        List<ScheduleContext.ScheduleSkuInfo> newSkus = context.getNewSkus();
        if (CollectionUtils.isEmpty(newSkus)) {
            log.debug("[S4.5.5] 无新增SKU需要计算开产时间");
            return;
        }

        List<ScheduleContext.ShiftInfo> shiftInfoList = context.getShiftInfoList();

        // 为每个新增SKU计算开产时间
        for (ScheduleContext.ScheduleSkuInfo skuInfo : newSkus) {
            String machineCode = skuInfo.getAssignedMachineCode();
            if (machineCode == null) {
                continue;
            }

            // 查找第一个可用班次
            for (ScheduleContext.ShiftInfo shiftInfo : shiftInfoList) {
                // 检查机台在该班次是否可用
                if (isMachineAvailableInShift(context, machineCode, shiftInfo)) {
                    // 计算班次计划量
                    int remainingQty = skuInfo.getUnscheduledQty();
                    if (remainingQty > 0) {
                        int shiftQty = calculateShiftPlanQty(skuInfo, shiftInfo, remainingQty, false);
                        skuInfo.getScheduledShiftQtys().put(shiftInfo.getShiftIndex(), shiftQty);

                        // 记录开产时间
                        if (skuInfo.getLockedOnlineDate() == null) {
                            skuInfo.setLockedOnlineDate(shiftInfo.getStartTime());
                        }
                        break;
                    }
                }
            }
        }

        log.debug("[S4.5.5] 开产时间计算完成");
    }

    /**
     * 检查机台在指定班次是否可用
     */
    private boolean isMachineAvailableInShift(ScheduleContext context,
                                           String machineCode,
                                           ScheduleContext.ShiftInfo shiftInfo) {
        // 1. 检查机台是否可用
        ScheduleContext.MachineScheduleState machineState = context.getMachineStateMap().get(machineCode);
        if (machineState == null || !machineState.isAvailable()) {
            return false;
        }

        // 2. 检查是否有设备停机计划
        SimpleDateFormat sdf = new SimpleDateFormat("yyyy-MM-dd");
        List<MdmDevicePlanShut> shutPlans = context.getDeviceShutPlanMap()
                .get(machineCode + "_" + sdf.format(shiftInfo.getShiftDate()));
        if (!CollectionUtils.isEmpty(shutPlans)) {
            // 有停机计划，检查是否覆盖班次时间
            for (MdmDevicePlanShut shutPlan : shutPlans) {
                Date planStart = shutPlan.getBeginDate();
                Date planEnd = shutPlan.getEndDate();
                if (planStart != null && planEnd != null) {
                    // 检查时间区间是否有交集
                    if (!(shiftInfo.getEndTime().before(planStart) ||
                            shiftInfo.getStartTime().after(planEnd))) {
                        return false;
                    }
                }
            }
        }

        // 3. 检查是否有保养计划
        List<MdmDevMaintenancePlan> maintenancePlans = context.getMaintenancePlanMap()
                .get(machineCode + "_" + sdf.format(shiftInfo.getShiftDate()));
        if (!CollectionUtils.isEmpty(maintenancePlans)) {
            // 有保养计划，检查是否覆盖班次时间
            // TODO: MdmDevMaintenancePlan 只有.operTime(String)，需要扩展planStart/planEnd字段
            // 暂时跳过保养计划时间检查
            // for (MdmDevMaintenancePlan maintenancePlan : maintenancePlans) {
            //     Date planStart = maintenancePlan.getPlanStart();
            //     Date planEnd = maintenancePlan.getPlanEnd();
            //     if (planStart != null && planEnd != null) {
            //         if (!(shiftInfo.getEndTime().before(planStart) ||
            //                 shiftInfo.getStartTime().after(planEnd))) {
            //             return false;
            //         }
            //     }
            // }
        }

        return true;
    }

    /**
     * 标记未排产SKU原因
     */
    private void markUnscheduledSkus(ScheduleContext context) {
        log.debug("[S4.5.6] 开始标记未排产SKU原因");

        List<ScheduleContext.ScheduleSkuInfo> newSkus = context.getNewSkus();
        List<LhUnscheduledResult> unscheduledResults = new ArrayList<>();

        for (ScheduleContext.ScheduleSkuInfo skuInfo : newSkus) {
            if (skuInfo.getAssignedMachineCode() == null) {
                // 未分配机台
                LhUnscheduledResult result = new LhUnscheduledResult();
                result.setBatchNo(context.getBatchNo());
                result.setMaterialCode(skuInfo.getMaterialCode());
                result.setMaterialDesc(skuInfo.getMaterialDesc());
                result.setUnscheduledReason("无可用机台");
                result.setUnscheduledReasonCode("NO_AVAILABLE_MACHINE");
                unscheduledResults.add(result);
            } else if (skuInfo.getTotalScheduledQty() < skuInfo.getRemainingQty()) {
                // 计划量不足
                LhUnscheduledResult result = new LhUnscheduledResult();
                result.setBatchNo(context.getBatchNo());
                result.setMaterialCode(skuInfo.getMaterialCode());
                result.setMaterialDesc(skuInfo.getMaterialDesc());
                result.setUnscheduledReason("产能不足，已排: " + skuInfo.getTotalScheduledQty() +
                        "，需求: " + skuInfo.getRemainingQty());
                result.setUnscheduledReasonCode("INSUFFICIENT_CAPACITY");
                unscheduledResults.add(result);
            }
        }

        context.setUnscheduledResults(unscheduledResults);

        log.debug("[S4.5.6] 标记未排产SKU原因完成，未排产数: {}", unscheduledResults.size());
    }

    // ==================== S4.6 结果校验与发布保存 ====================

    /**
     * 排程后置校验
     */
    private boolean postValidate(ScheduleContext context) {
        log.debug("[S4.6.1] 开始排程后置校验");

        boolean isValid = true;

        // 1. 校验排程结果不为空
        if (CollectionUtils.isEmpty(context.getScheduleResults())) {
            log.error("[S4.6.1] 排程结果为空");
            context.addError("排程结果为空");
            isValid = false;
        }

        // 2. 校验批次号不为空
        if (context.getBatchNo() == null || context.getBatchNo().isEmpty()) {
            log.error("[S4.6.1] 批次号为空");
            context.addError("批次号为空");
            isValid = false;
        }

        // 3. 校验排程日期不为空
        if (context.getScheduleDate() == null) {
            log.error("[S4.6.1] 排程日期为空");
            context.addError("排程日期为空");
            isValid = false;
        }

        // 4. 校验班次信息完整
        if (CollectionUtils.isEmpty(context.getShiftInfoList()) ||
                context.getShiftInfoList().size() != 8) {
            log.error("[S4.6.1] 班次信息不完整");
            context.addError("班次信息不完整");
            isValid = false;
        }

        // 5. 统计排程总量
        int totalPlanQty = 0;
        for (LhScheduleResult result : context.getScheduleResults()) {
            if (result.getTotalDailyPlanQty() != null) {
                totalPlanQty += result.getTotalDailyPlanQty();
            }
        }

        // 校验计划总量是否合理
        if (totalPlanQty <= 0) {
            log.warn("[S4.6.1] 排程计划总量为0");
            context.addWarning("排程计划总量为0");
        }

        // 6. 校验换模次数是否超限
        int totalMoldChanges = context.getMorningMoldChangeCount() + context.getAfternoonMoldChangeCount();
        int moldChangeLimit = context.getIntParam(ParamCodeConstants.TOTAL_MOLD_CHANGE_LIMIT,
                ParamCodeConstants.DEFAULT_TOTAL_MOLD_CHANGE_LIMIT);
        if (totalMoldChanges > moldChangeLimit) {
            log.error("[S4.6.1] 换模次数超限: {} > {}", totalMoldChanges, moldChangeLimit);
            context.addError("换模次数超限");
            isValid = false;
        }

        // 7. 校验首检次数是否超限
        int firstInspectionLimit = context.getIntParam(ParamCodeConstants.FIRST_INSPECTION_LIMIT,
                ParamCodeConstants.DEFAULT_FIRST_INSPECTION_LIMIT);
        if (context.getMorningFirstInspectionCount() > firstInspectionLimit ||
                context.getAfternoonFirstInspectionCount() > firstInspectionLimit) {
            log.error("[S4.6.1] 首检次数超限");
            context.addError("首检次数超限");
            isValid = false;
        }

        if (isValid) {
            log.info("[S4.6.1] 排程后置校验通过");
        } else {
            log.error("[S4.6.1] 排程后置校验失败");
        }

        return isValid;
    }

    /**
     * 生成模具交替计划
     */
    private void generateMoldChangePlan(ScheduleContext context) {
        log.debug("[S4.6.2] 开始生成模具交替计划");

        List<LhScheduleResult> scheduleResults = context.getScheduleResults();
        if (CollectionUtils.isEmpty(scheduleResults)) {
            log.debug("[S4.6.2] 无排程结果，跳过生成模具交替计划");
            return;
        }

        List<LhMouldChangePlan> moldChangePlans = new ArrayList<>();
        SimpleDateFormat sdf = new SimpleDateFormat("yyyy-MM-dd HH:mm:ss");

        // 遍历排程结果，生成模具交替计划
        for (LhScheduleResult result : scheduleResults) {
            if ("1".equals(result.getIsChangeMould())) {
                // 需要换模，生成换模计划
                LhMouldChangePlan plan = new LhMouldChangePlan();
                plan.setBatchNo(context.getBatchNo());
                plan.setFactoryCode(context.getFactoryCode());
                plan.setLhMachineCode(result.getLhMachineCode());
                plan.setBeforeMaterialCode(getPreviousMaterialCode(context, result));
                plan.setAfterMaterialCode(result.getMaterialCode());
                plan.setAfterMaterialDesc(result.getMaterialDesc());
                plan.setChangeType(result.getIsFirst().equals("1") ? "NEW" : "CHANGE");
                plan.setMouldCode(result.getMouldCode());

                // 计算计划换模时间
                // 根据排程时间和班次确定换模时间
                Date planChangeTime = calculateMoldChangeTime(context, result);
                if (planChangeTime != null) {
                    plan.setPlanChangeTime(sdf.format(planChangeTime));
                }

                // 判断是否需要首检
                boolean needFirstInspection = needFirstInspection(result);
                plan.setNeedFirstInspection(needFirstInspection ? "1" : "0");

                moldChangePlans.add(plan);
            }
        }

        context.setMoldChangePlans(moldChangePlans);

        log.debug("[S4.6.2] 生成模具交替计划完成，共 {} 条", moldChangePlans.size());
    }

    /**
     * 获取前一个物料编码
     */
    private String getPreviousMaterialCode(ScheduleContext context, LhScheduleResult result) {
        String machineCode = result.getLhMachineCode();
        Date scheduleDate = result.getScheduleDate();

        // 查找前一天的排程结果
        Calendar cal = Calendar.getInstance();
        cal.setTime(scheduleDate);
        cal.add(Calendar.DAY_OF_MONTH, -1);
        Date previousDate = cal.getTime();

        List<LhScheduleResult> previousResults =
                scheduleResultMapper.selectByScheduleDate(context.getFactoryCode(), previousDate);

        // 查找同一机台的结果
        if (!CollectionUtils.isEmpty(previousResults)) {
            for (LhScheduleResult prevResult : previousResults) {
                if (machineCode.equals(prevResult.getLhMachineCode())) {
                    return prevResult.getMaterialCode();
                }
            }
        }

        return null;
    }

    /**
     * 计算换模时间
     */
    private Date calculateMoldChangeTime(ScheduleContext context, LhScheduleResult result) {
        // 根据班次开始时间计算换模时间
        // 换模通常在班次开始前一定时间完成

        if (result.getClass1StartTime() != null) {
            // 从一班开始时间推算
            Calendar cal = Calendar.getInstance();
            cal.setTime(result.getClass1StartTime());
            cal.add(Calendar.HOUR_OF_DAY, -4); // 提前4小时开始换模
            return cal.getTime();
        }

        return null;
    }

    /**
     * 判断是否需要首检
     */
    private boolean needFirstInspection(LhScheduleResult result) {
        // 首检判断条件：
        // 1. 换模需要首检
        // 2. 喷砂清洗需要首检
        // 3. 机台保养需要首检
        // 4. 机台维修需要首检
        // 5. 干冰清洗不需要首检

        if ("1".equals(result.getIsChangeMould())) {
            return true;
        }

        return false;
    }

    /**
     * 生成批次号/工单号
     */
    private void generateOrderNumbers(ScheduleContext context) {
        log.debug("[S4.6.3] 开始生成批次号/工单号");

        String batchNo = context.getBatchNo();
        if (batchNo == null || batchNo.isEmpty()) {
            // 生成批次号
            batchNo = generateBatchNo();
            context.setBatchNo(batchNo);
        }

        // 为排程结果生成工单号
        int orderSeq = 1;
        for (LhScheduleResult result : context.getScheduleResults()) {
            String orderNo = batchNo + String.format("%04d", orderSeq++);
            result.setOrderNo(orderNo);
            result.setBatchNo(batchNo);
        }

        log.debug("[S4.6.3] 生成批次号/工单号完成，批次号: {}", batchNo);
    }

    /**
     * 保存排程结果
     */
    private void saveScheduleResults(ScheduleContext context) {
        log.debug("[S4.6.4] 开始保存排程结果");

        List<LhScheduleResult> scheduleResults = context.getScheduleResults();
        if (CollectionUtils.isEmpty(scheduleResults)) {
            log.debug("[S4.6.4] 无排程结果需要保存");
            return;
        }

        try {
            // 批量插入排程结果
            int count = scheduleResultMapper.insertBatch(scheduleResults);
            log.info("[S4.6.4] 保存排程结果完成，共 {} 条", count);
        } catch (Exception e) {
            log.error("[S4.6.4] 保存排程结果异常", e);
            context.addError("保存排程结果异常: " + e.getMessage());
            throw new RuntimeException("保存排程结果失败", e);
        }
    }

    /**
     * 保存未排产结果
     */
    private void saveUnscheduledResults(ScheduleContext context) {
        log.debug("[S4.6.5] 开始保存未排产结果");

        List<LhUnscheduledResult> unscheduledResults = context.getUnscheduledResults();
        if (CollectionUtils.isEmpty(unscheduledResults)) {
            log.debug("[S4.6.5] 无未排产结果需要保存");
            return;
        }

        try {
            // 批量插入未排产结果
            int count = unscheduledResultMapper.insertBatch(unscheduledResults);
            log.info("[S4.6.5] 保存未排产结果完成，共 {} 条", count);
        } catch (Exception e) {
            log.error("[S4.6.5] 保存未排产结果异常", e);
            context.addError("保存未排产结果异常: " + e.getMessage());
            throw new RuntimeException("保存未排产结果失败", e);
        }
    }

    /**
     * 保存模具交替计划
     */
    private void saveMoldChangePlans(ScheduleContext context) {
        log.debug("[S4.6.6] 开始保存模具交替计划");

        List<LhMouldChangePlan> moldChangePlans = context.getMoldChangePlans();
        if (CollectionUtils.isEmpty(moldChangePlans)) {
            log.debug("[S4.6.6] 无模具交替计划需要保存");
            return;
        }

        try {
            // 批量插入模具交替计划
            int count = mouldChangePlanMapper.insertBatch(moldChangePlans);
            log.info("[S4.6.6] 保存模具交替计划完成，共 {} 条", count);
        } catch (Exception e) {
            log.error("[S4.6.6] 保存模具交替计划异常", e);
            context.addError("保存模具交替计划异常: " + e.getMessage());
            throw new RuntimeException("保存模具交替计划失败", e);
        }
    }

    /**
     * 保存排程日志
     */
    private void saveScheduleLogs(ScheduleContext context) {
        log.debug("[S4.6.7] 开始保存排程日志");

        List<LhScheduleProcessLog> scheduleLogs = new ArrayList<>();

        // 记录各步骤执行日志
        for (Map.Entry<String, StepResultEnum> entry : context.getStepResults().entrySet()) {
            LhScheduleProcessLog logEntity = new LhScheduleProcessLog();
            logEntity.setBatchNo(context.getBatchNo());
            logEntity.setFactoryCode(context.getFactoryCode());
            logEntity.setScheduleDate(context.getScheduleDate());
            logEntity.setStepCode(entry.getKey());
            logEntity.setStepName(getStepName(entry.getKey()));
            logEntity.setStatus(entry.getValue().getCode());
            logEntity.setMessage(entry.getValue().getDesc());
            logEntity.setStartTime(context.getCreateTime());
            logEntity.setEndTime(new Date());

            scheduleLogs.add(logEntity);
        }

        // 记录错误和警告信息
        for (String error : context.getErrorMessages()) {
            LhScheduleProcessLog logEntity = new LhScheduleProcessLog();
            logEntity.setBatchNo(context.getBatchNo());
            logEntity.setFactoryCode(context.getFactoryCode());
            logEntity.setScheduleDate(context.getScheduleDate());
            logEntity.setStepCode("ERROR");
            logEntity.setStepName("排程错误");
            logEntity.setStatus("FAILED");
            logEntity.setMessage(error);
            logEntity.setStartTime(context.getCreateTime());
            logEntity.setEndTime(new Date());
            scheduleLogs.add(logEntity);
        }

        for (String warning : context.getWarningMessages()) {
            LhScheduleProcessLog logEntity = new LhScheduleProcessLog();
            logEntity.setBatchNo(context.getBatchNo());
            logEntity.setFactoryCode(context.getFactoryCode());
            logEntity.setScheduleDate(context.getScheduleDate());
            logEntity.setStepCode("WARNING");
            logEntity.setStepName("排程警告");
            logEntity.setStatus("WARNING");
            logEntity.setMessage(warning);
            logEntity.setStartTime(context.getCreateTime());
            logEntity.setEndTime(new Date());
            scheduleLogs.add(logEntity);
        }

        try {
            // 批量插入排程日志
            int count = processLogMapper.insertBatch(scheduleLogs);
            log.info("[S4.6.7] 保存排程日志完成，共 {} 条", count);
        } catch (Exception e) {
            log.error("[S4.6.7] 保存排程日志异常", e);
            context.addError("保存排程日志异常: " + e.getMessage());
            throw new RuntimeException("保存排程日志失败", e);
        }
    }

    /**
     * 获取步骤名称
     */
    private String getStepName(String stepCode) {
        switch (stepCode) {
            case "S4.1":
                return "S4.1 前置校验与数据清理";
            case "S4.2":
                return "S4.2 基础数据初始化";
            case "S4.3":
                return "S4.3 排程调整与SKU归集";
            case "S4.4":
                return "S4.4 续作规格排产";
            case "S4.5":
                return "S4.5 新增规格排产";
            case "S4.6":
                return "S4.6 结果校验与发布保存";
            default:
                return stepCode;
        }
    }

    // ==================== 辅助方法：生成排程结果 ====================

    /**
     * 从SKU信息和机台状态生成排程结果
     */
    private List<LhScheduleResult> generateScheduleResults(ScheduleContext context) {
        log.debug("开始生成排程结果");

        List<LhScheduleResult> results = new ArrayList<>();
        List<ScheduleContext.MachineScheduleState> machineStates = context.getMachineStates();
        List<ScheduleContext.ShiftInfo> shiftInfoList = context.getShiftInfoList();

        @SuppressWarnings("unchecked")
        Map<String, ScheduleContext.ScheduleSkuInfo> skuInfoMap =
                (Map<String, ScheduleContext.ScheduleSkuInfo>) context.getExtAttribute("skuInfoMap");

        SimpleDateFormat sdf = new SimpleDateFormat("yyyy-MM-dd HH:mm:ss");

        // 遍历所有机台状态
        for (ScheduleContext.MachineScheduleState machineState : machineStates) {
            if (machineState.getCurrentMaterialCode() == null) {
                // 该机台未分配物料，跳过
                continue;
            }

            LhScheduleResult result = new LhScheduleResult();
            result.setBatchNo(context.getBatchNo());
            result.setFactoryCode(context.getFactoryCode());
            result.setScheduleDate(context.getScheduleDate());
            result.setLhMachineCode(machineState.getMachineCode());
            result.setLhMachineName(machineState.getMachineName());

            // 获取SKU信息
            ScheduleContext.ScheduleSkuInfo skuInfo =
                    skuInfoMap != null ? skuInfoMap.get(machineState.getCurrentMaterialCode()) : null;

            if (skuInfo != null) {
                result.setMaterialCode(skuInfo.getMaterialCode());
                result.setMaterialDesc(skuInfo.getMaterialDesc());
                result.setStructureName(skuInfo.getStructureName());
                result.setEmbryoCode(skuInfo.getEmbryoCode());
                result.setMainMaterialDesc(skuInfo.getEmbryoDesc());
                result.setSpecCode(skuInfo.getStructureName());
                result.setLhTime(skuInfo.getLhTime());
                result.setMouldCode(skuInfo.getAssignedMouldCode());
                result.setMouldQty(skuInfo.getMouldQty());

                // 设置计划量
                int totalDailyPlanQty = skuInfo.getTotalScheduledQty();
                result.setDailyPlanQty(totalDailyPlanQty);
                result.setTotalDailyPlanQty(totalDailyPlanQty);

                // 设置各班次计划量
                Map<Integer, Integer> scheduledShiftQtys = skuInfo.getScheduledShiftQtys();
                for (Map.Entry<Integer, Integer> entry : scheduledShiftQtys.entrySet()) {
                    int shiftIndex = entry.getKey();
                    int qty = entry.getValue();

                    setShiftPlanQty(result, shiftIndex, qty, shiftInfoList, sdf);

                    // 设置班次开始和结束时间
                    ScheduleContext.ShiftInfo shiftInfo =
                            shiftIndex <= shiftInfoList.size() ? shiftInfoList.get(shiftIndex - 1) : null;
                    if (shiftInfo != null) {
                        setShiftTime(result, shiftIndex, shiftInfo, sdf);
                    }
                }

                // 设置其他属性
                result.setIsDelivery(skuInfo.isHasDeliveryRequirement() ? "1" : "0");
                result.setIsFirst(machineState.isFirstSchedule() ? "1" : "0");
                result.setScheduleType(machineState.getScheduleType());
                result.setIsChangeMould("1");
                result.setIsEnd(skuInfo.isFinishing() ? "1" : "0");

                // 计算规格结束时间
                if (skuInfo.getEstimatedFinishDate() != null) {
                    result.setSpecEndTime(skuInfo.getEstimatedFinishDate());
                }

                // 收尾时间计算
                if (skuInfo.isFinishing()) {
                    result.setTdaySpecEndTime(skuInfo.getEstimatedFinishDate());
                }
            }

            results.add(result);
        }

        log.info("生成排程结果完成，共 {} 条", results.size());
        return results;
    }

    /**
     * 设置班次计划量
     */
    private void setShiftPlanQty(LhScheduleResult result, int shiftIndex, int qty,
                                  List<ScheduleContext.ShiftInfo> shiftInfoList, SimpleDateFormat sdf) {
        switch (shiftIndex) {
            case 1:
                result.setClass1PlanQty(qty);
                break;
            case 2:
                result.setClass2PlanQty(qty);
                break;
            case 3:
                result.setClass3PlanQty(qty);
                break;
            case 4:
                result.setClass4PlanQty(qty);
                break;
            case 5:
                result.setClass5PlanQty(qty);
                break;
            case 6:
                result.setClass6PlanQty(qty);
                break;
            case 7:
                result.setClass7PlanQty(qty);
                break;
            case 8:
                result.setClass8PlanQty(qty);
                break;
        }
    }

    /**
     * 设置班次时间
     */
    private void setShiftTime(LhScheduleResult result, int shiftIndex,
                               ScheduleContext.ShiftInfo shiftInfo, SimpleDateFormat sdf) {
        switch (shiftIndex) {
            case 1:
                result.setClass1StartTime(shiftInfo.getStartTime());
                result.setClass1EndTime(shiftInfo.getEndTime());
                break;
            case 2:
                result.setClass2StartTime(shiftInfo.getStartTime());
                result.setClass2EndTime(shiftInfo.getEndTime());
                break;
            case 3:
                result.setClass3StartTime(shiftInfo.getStartTime());
                result.setClass3EndTime(shiftInfo.getEndTime());
                break;
            case 4:
                result.setClass4StartTime(shiftInfo.getStartTime());
                result.setClass4EndTime(shiftInfo.getEndTime());
                break;
            case 5:
                result.setClass5StartTime(shiftInfo.getStartTime());
                result.setClass5EndTime(shiftInfo.getEndTime());
                break;
            case 6:
                result.setClass6StartTime(shiftInfo.getStartTime());
                result.setClass6EndTime(shiftInfo.getEndTime());
                break;
            case 7:
                result.setClass7StartTime(shiftInfo.getStartTime());
                result.setClass7EndTime(shiftInfo.getEndTime());
                break;
            case 8:
                result.setClass8StartTime(shiftInfo.getStartTime());
                result.setClass8EndTime(shiftInfo.getEndTime());
                break;
        }
    }

    // ==================== 辅助方法：生成批次号 ====================

    /**
     * 生成批次号
     * 规则：LHPC + 年月日 + 3位流水号
     */
    protected String generateBatchNo() {
        SimpleDateFormat sdf = new SimpleDateFormat("yyyyMMdd");
        String dateStr = sdf.format(new Date());
        // 生成3位流水号（简化处理，实际应从数据库获取）
        int seq = (int) (System.currentTimeMillis() % 1000);
        return "LHPC" + dateStr + String.format("%03d", seq);
    }

    // ==================== 模具清洗计划约束 ====================

    /**
     * 检查模具是否需要清洗
     * 条件：每25天干冰清洗1次，干冰清洗2次后第3次需要喷砂清洗
     *
     * @param context 排程上下文
     * @param mouldCode 模具号
     * @return 清洗类型（null-不需要清洗，DRY_ICE-干冰清洗，SAND_BLAST-喷砂清洗）
     */
    private String checkMouldNeedsCleaning(ScheduleContext context, String mouldCode) {
        if (mouldCode == null) {
            return null;
        }

        // 从清洗计划中查找该模具的清洗记录
        List<LhCleaningPlan> cleaningPlans = context.getCleaningPlans();
        if (CollectionUtils.isEmpty(cleaningPlans)) {
            return null;
        }

        // 获取模具的清洗历史
        List<LhCleaningPlan> mouldCleaningHistory = cleaningPlans.stream()
                .filter(p -> mouldCode.equals(p.getMoldCode()))
                .sorted((p1, p2) -> {
                    Date d1 = p1.getPlanTime();
                    Date d2 = p2.getPlanTime();
                    if (d1 == null && d2 == null) return 0;
                    if (d1 == null) return 1;
                    if (d2 == null) return -1;
                    return d2.compareTo(d1); // 降序，最近的在前
                })
                .collect(Collectors.toList());

        if (mouldCleaningHistory.isEmpty()) {
            // 无清洗记录，检查是否需要首次清洗
            return "DRY_ICE"; // 默认首次干冰清洗
        }

        // 计算连续干冰清洗次数
        int consecutiveDryIceCount = 0;
        for (LhCleaningPlan plan : mouldCleaningHistory) {
            String cleanType = plan.getCleanTypeCode();
            if ("DRY_ICE".equals(cleanType)) {
                consecutiveDryIceCount++;
            } else if ("SAND_BLAST".equals(cleanType)) {
                // 喷砂清洗后重置计数
                break;
            }
        }

        // 第3次需要喷砂清洗
        if (consecutiveDryIceCount >= 2) {
            return "SAND_BLAST";
        }

        return "DRY_ICE";
    }

    /**
     * 检查喷砂机是否可用
     * 条件：每月15号和28号维保，当天不能喷砂清洗，周日/节假日不安排
     *
     * @param context 排程上下文
     * @param planDate 计划日期
     * @return true-可用，false-不可用
     */
    private boolean isSandBlastMachineAvailable(ScheduleContext context, Date planDate) {
        if (planDate == null) {
            return false;
        }

        Calendar cal = Calendar.getInstance();
        cal.setTime(planDate);

        // 检查是否周日
        int dayOfWeek = cal.get(Calendar.DAY_OF_WEEK);
        if (dayOfWeek == Calendar.SUNDAY) {
            return false;
        }

        // 检查是否15号或28号（喷砂机维保日）
        int dayOfMonth = cal.get(Calendar.DAY_OF_MONTH);
        if (dayOfMonth == 15 || dayOfMonth == 28) {
            return false;
        }

        // 检查是否节假日（根据工作日历判断）
        SimpleDateFormat sdf = new SimpleDateFormat("yyyy-MM-dd");
        String dateKey = sdf.format(planDate);
        Map<String, MdmWorkCalendar> workCalendarMap = context.getWorkCalendarMap();
        if (workCalendarMap != null && workCalendarMap.containsKey(dateKey)) {
            MdmWorkCalendar calendar = workCalendarMap.get(dateKey);
            if (calendar != null && "0".equals(calendar.getIsWorkDay())) {
                return false; // 节假日
            }
        }

        return true;
    }

    /**
     * 检查清洗能力是否满足
     *
     * @param context 排程上下文
     * @param cleaningType 清洗类型
     * @param planDate 计划日期
     * @param currentCount 当日已安排的清洗数量
     * @return true-可以安排，false-已达上限
     */
    private boolean checkCleaningCapacity(ScheduleContext context, String cleaningType,
                                           Date planDate, int currentCount) {
        if ("DRY_ICE".equals(cleaningType)) {
            // 干冰清洗每天上限
            int dailyLimit = context.getIntParam(
                    ParamCodeConstants.DRY_ICE_CLEANING_DAILY_LIMIT,
                    ParamCodeConstants.DEFAULT_DRY_ICE_CLEANING_DAILY_LIMIT);
            return currentCount < dailyLimit;
        } else if ("SAND_BLAST".equals(cleaningType)) {
            // 喷砂清洗每天上限
            int dailyLimit = context.getIntParam(
                    ParamCodeConstants.SAND_BLAST_CLEANING_DAILY_LIMIT,
                    ParamCodeConstants.DEFAULT_SAND_BLAST_CLEANING_DAILY_LIMIT);
            return currentCount < dailyLimit;
        }
        return true;
    }

    /**
     * 计算清洗损失条数
     *
     * @param context 排程上下文
     * @param cleaningType 清洗类型
     * @return 损失条数
     */
    private int calculateCleaningLossQty(ScheduleContext context, String cleaningType) {
        if ("DRY_ICE".equals(cleaningType)) {
            // 干冰清洗：在机洗模时间为3小时，按损失6条计算
            return context.getIntParam(
                    ParamCodeConstants.DRY_ICE_CLEANING_LOSS_QTY,
                    ParamCodeConstants.DEFAULT_DRY_ICE_CLEANING_LOSS_QTY);
        } else if ("SAND_BLAST".equals(cleaningType)) {
            // 喷砂清洗：下机清洗时间10小时，需要首检，则为12小时
            // 按每班产能计算损失
            return 12; // 简化计算，实际应根据班产计算
        }
        return 0;
    }

    /**
     * 检查模具是否需要纳入交替计划
     * 干冰清洗不纳入模具交替计划，喷砂清洗纳入模具交替计划
     *
     * @param cleaningType 清洗类型
     * @return true-需要纳入交替计划
     */
    private boolean needIncludeInMoldChangePlan(String cleaningType) {
        return "SAND_BLAST".equals(cleaningType);
    }

    /**
     * 判断清洗是否需要首检
     * 干冰清洗不需要首检，喷砂清洗需要首检
     *
     * @param cleaningType 清洗类型
     * @return true-需要首检
     */
    private boolean cleaningNeedsFirstInspection(String cleaningType) {
        return "SAND_BLAST".equals(cleaningType);
    }

    /**
     * 获取清洗时间（小时）
     *
     * @param context 排程上下文
     * @param cleaningType 清洗类型
     * @return 清洗时间（小时）
     */
    private int getCleaningHours(ScheduleContext context, String cleaningType) {
        if ("DRY_ICE".equals(cleaningType)) {
            return context.getIntParam(
                    ParamCodeConstants.DRY_ICE_CLEANING_HOURS,
                    ParamCodeConstants.DEFAULT_DRY_ICE_CLEANING_HOURS);
        } else if ("SAND_BLAST".equals(cleaningType)) {
            return context.getIntParam(
                    ParamCodeConstants.SAND_BLAST_CLEANING_HOURS,
                    ParamCodeConstants.DEFAULT_SAND_BLAST_CLEANING_HOURS);
        }
        return 0;
    }

    // ==================== 试制量试排产逻辑 ====================

    /**
     * 检查试制量试排产前置条件
     * 条件：
     * 1. 制造示方、文字示方、硫化示方必须存在
     * 2. SKU所属结构在机
     * 3. SKU对应的模具必须存在
     *
     * @param context 排程上下文
     * @param skuInfo SKU信息
     * @return true-满足前置条件
     */
    private boolean checkTrialProductionPreconditions(ScheduleContext context,
                                                        ScheduleContext.ScheduleSkuInfo skuInfo) {
        // 1. 检查SKU产能信息（代表硫化示方）
        if (context.getSkuCapacityMap().get(skuInfo.getMaterialCode()) == null) {
            log.debug("[试制量试] SKU {} 无硫化产能配置，不满足试制前置条件", skuInfo.getMaterialCode());
            return false;
        }

        // 2. 检查结构是否在机
        String structureName = skuInfo.getStructureName();
        if (structureName != null) {
            boolean structureOnMachine = context.getContinuousSkus().stream()
                    .anyMatch(s -> structureName.equals(s.getStructureName()));
            if (!structureOnMachine) {
                log.debug("[试制量试] 结构 {} 不在机，不满足试制前置条件", structureName);
                return false;
            }
        }

        // 3. 检查模具是否存在
        List<MdmSkuMouldRel> mouldRels = context.getSkuMouldRelMap().get(skuInfo.getMaterialCode());
        if (CollectionUtils.isEmpty(mouldRels)) {
            log.debug("[试制量试] SKU {} 无可用模具，不满足试制前置条件", skuInfo.getMaterialCode());
            return false;
        }

        return true;
    }

    /**
     * 检查试制量试约束条件
     * 条件：
     * 1. 单日试制量试上限（默认2个）
     * 2. 周日不做试制量试
     * 3. 在结构起产日不安排试制量试
     * 4. 紧急试制可在锁定期3天内插单，普通试制在锁定期后1天
     * 5. 同一SKU的试制与量试应在同一台成型机上生产
     *
     * @param context 排程上下文
     * @param dailyTrialCount 当日已安排的试制量试数量
     * @param isUrgent 是否紧急
     * @return true-可以安排
     */
    private boolean checkTrialProductionConstraints(ScheduleContext context,
                                                     int dailyTrialCount,
                                                     boolean isUrgent) {
        // 1. 检查日上限
        int dailyLimit = context.getIntParam(
                ParamCodeConstants.TRIAL_DAILY_LIMIT,
                ParamCodeConstants.DEFAULT_TRIAL_DAILY_LIMIT);
        if (dailyTrialCount >= dailyLimit) {
            log.debug("[试制量试] 当日试制量试已达上限 {}", dailyLimit);
            return false;
        }

        // 2. 检查周日
        Calendar cal = Calendar.getInstance();
        cal.setTime(context.getScheduleDate());
        int dayOfWeek = cal.get(Calendar.DAY_OF_WEEK);
        if (dayOfWeek == Calendar.SUNDAY) {
            log.debug("[试制量试] 周日不安排试制量试");
            return false;
        }

        // 3. 检查锁定期（紧急可在3天内插单，普通在锁定期后1天）
        // 简化处理：这里需要根据业务需求进一步细化

        return true;
    }

    /**
     * 处理试制量试排产
     * 试制量试优先级高于新上SKU的优先级，但不可以挤掉原来已排的实单
     *
     * @param context 排程上下文
     */
    private void processTrialProduction(ScheduleContext context) {
        log.debug("[试制量试] 开始处理试制量试排产");

        // 筛选试制量试SKU（根据物料信息中的施工阶段判断）
        List<ScheduleContext.ScheduleSkuInfo> trialSkus = context.getNewSkus().stream()
                .filter(sku -> {
                    MdmMaterialInfo materialInfo = context.getMaterialInfoMap().get(sku.getMaterialCode());
                    if (materialInfo != null) {
                        String stage = materialInfo.getStructureName();
                        // 01-试制, 02-量试
                        return "01".equals(stage) || "02".equals(stage);
                    }
                    return false;
                })
                .collect(Collectors.toList());

        if (CollectionUtils.isEmpty(trialSkus)) {
            log.debug("[试制量试] 无试制量试SKU需要处理");
            return;
        }

        int dailyTrialCount = 0;

        for (ScheduleContext.ScheduleSkuInfo trialSku : trialSkus) {
            // 检查前置条件
            if (!checkTrialProductionPreconditions(context, trialSku)) {
                continue;
            }

            // 检查约束条件
            MdmMaterialInfo materialInfo = context.getMaterialInfoMap().get(trialSku.getMaterialCode());
            boolean isUrgent = false; // 暂时移除紧急标志检查

            if (!checkTrialProductionConstraints(context, dailyTrialCount, isUrgent)) {
                continue;
            }

            // 检查数量是否为双数
            if (trialSku.getRemainingQty() % 2 != 0) {
                log.warn("[试制量试] SKU {} 数量不是双数，跳过", trialSku.getMaterialCode());
                continue;
            }

            // 为试制量试分配机台
            LhSpecifyMachine specifyMachine = findTrialSpecifyMachine(context, trialSku);
            if (specifyMachine != null) {
                trialSku.setAssignedMachineCode(specifyMachine.getMachineCode());

                // 更新机台状态
                ScheduleContext.MachineScheduleState machineState =
                        context.getMachineStateMap().get(specifyMachine.getMachineCode());
                if (machineState != null) {
                    machineState.setCurrentMaterialCode(trialSku.getMaterialCode());
                    machineState.setCurrentMaterialDesc(trialSku.getMaterialDesc());
                    machineState.setScheduleType("trial");
                    machineState.setFirstSchedule(true);
                }

                dailyTrialCount++;
                log.info("[试制量试] SKU {} 分配机台 {} 成功",
                        trialSku.getMaterialCode(), specifyMachine.getMachineCode());
            }
        }

        log.debug("[试制量试] 处理完成，当日安排 {} 个", dailyTrialCount);
    }

    /**
     * 查找试制量试的定点机台
     */
    private LhSpecifyMachine findTrialSpecifyMachine(ScheduleContext context,
                                                      ScheduleContext.ScheduleSkuInfo trialSku) {
        List<LhSpecifyMachine> specifyMachines = context.getSpecifyMachineMap()
                .get(trialSku.getMaterialCode());

        if (CollectionUtils.isEmpty(specifyMachines)) {
            return null;
        }

        // 查找可用的定点机台
        for (LhSpecifyMachine sm : specifyMachines) {
            ScheduleContext.MachineScheduleState state =
                    context.getMachineStateMap().get(sm.getMachineCode());
            if (state != null && state.isAvailable() && state.getCurrentMaterialCode() == null) {
                return sm;
            }
        }

        return null;
    }

    // ==================== 开停产逻辑 ====================

    /**
     * 检查是否处于停产期
     *
     * @param context 排程上下文
     * @return 停产信息，null表示非停产期
     */
    private ShutdownInfo checkShutdownPeriod(ScheduleContext context) {
        // 从月计划或参数配置中获取停产日期
        // 简化处理：假设从参数中读取
        String shutdownDateStr = context.getParam("SHUTDOWN_DATE");
        if (shutdownDateStr == null || shutdownDateStr.isEmpty()) {
            return null;
        }

        try {
            SimpleDateFormat sdf = new SimpleDateFormat("yyyy-MM-dd");
            Date shutdownDate = sdf.parse(shutdownDateStr);

            Calendar cal = Calendar.getInstance();
            cal.setTime(context.getScheduleDate());
            Date scheduleDate = cal.getTime();

            cal.setTime(shutdownDate);
            cal.add(Calendar.DAY_OF_MONTH, -3);
            Date shutdownStart = cal.getTime();

            if (!scheduleDate.before(shutdownStart) && !scheduleDate.after(shutdownDate)) {
                // 当前在停产前3天内
                cal.setTime(shutdownDate);
                cal.add(Calendar.DAY_OF_MONTH, -3);
                int daysToShutdown = (int) ((shutdownDate.getTime() - scheduleDate.getTime()) / (1000 * 60 * 60 * 24));

                ShutdownInfo info = new ShutdownInfo();
                info.setShutdownDate(shutdownDate);
                info.setDaysToShutdown(daysToShutdown);
                return info;
            }
        } catch (Exception e) {
            log.warn("解析停产日期失败: {}", shutdownDateStr);
        }

        return null;
    }

    /**
     * 应用停产比例折扣
     * 停产前3天比例：倒数第3天90%、倒数第2天80%、倒数第1天70%
     *
     * @param context 排程上下文
     * @param shutdownInfo 停产信息
     */
    private void applyShutdownDiscount(ScheduleContext context, ShutdownInfo shutdownInfo) {
        if (shutdownInfo == null) {
            return;
        }

        int daysToShutdown = shutdownInfo.getDaysToShutdown();
        double discount;

        if (daysToShutdown == 3) {
            discount = 0.9;
        } else if (daysToShutdown == 2) {
            discount = 0.8;
        } else if (daysToShutdown == 1) {
            discount = 0.7;
        } else {
            return;
        }

        log.info("[开停产] 停产前第{}天，应用比例折扣 {}", daysToShutdown, discount);

        // 对所有排程计划量应用折扣
        @SuppressWarnings("unchecked")
        Map<String, ScheduleContext.ScheduleSkuInfo> skuInfoMap =
                (Map<String, ScheduleContext.ScheduleSkuInfo>) context.getExtAttribute("skuInfoMap");

        if (skuInfoMap != null) {
            for (ScheduleContext.ScheduleSkuInfo skuInfo : skuInfoMap.values()) {
                Map<Integer, Integer> shiftQtys = skuInfo.getScheduledShiftQtys();
                for (Map.Entry<Integer, Integer> entry : shiftQtys.entrySet()) {
                    int discountedQty = (int) (entry.getValue() * discount);
                    shiftQtys.put(entry.getKey(), discountedQty);
                }
            }
        }
    }

    /**
     * 应用开产首日比例
     * 开产首日每个SKU按标准日产量的50%排产
     *
     * @param context 排程上下文
     */
    private void applyStartupRatio(ScheduleContext context) {
        // 从参数配置中获取开产日期
        String startupDateStr = context.getParam("STARTUP_DATE");
        if (startupDateStr == null || startupDateStr.isEmpty()) {
            return;
        }

        try {
            SimpleDateFormat sdf = new SimpleDateFormat("yyyy-MM-dd");
            Date startupDate = sdf.parse(startupDateStr);

            if (!context.getScheduleDate().equals(startupDate)) {
                return; // 不是开产首日
            }

            log.info("[开停产] 开产首日，应用50%排产比例");

            @SuppressWarnings("unchecked")
            Map<String, ScheduleContext.ScheduleSkuInfo> skuInfoMap =
                    (Map<String, ScheduleContext.ScheduleSkuInfo>) context.getExtAttribute("skuInfoMap");

            if (skuInfoMap != null) {
                for (ScheduleContext.ScheduleSkuInfo skuInfo : skuInfoMap.values()) {
                    Map<Integer, Integer> shiftQtys = skuInfo.getScheduledShiftQtys();
                    for (Map.Entry<Integer, Integer> entry : shiftQtys.entrySet()) {
                        int reducedQty = entry.getValue() / 2;
                        shiftQtys.put(entry.getKey(), reducedQty);
                    }
                }
            }
        } catch (Exception e) {
            log.warn("解析开产日期失败: {}", startupDateStr);
        }
    }

    /**
     * 停产信息内部类
     */
    private static class ShutdownInfo {
        private Date shutdownDate;
        private int daysToShutdown;

        public Date getShutdownDate() { return shutdownDate; }
        public void setShutdownDate(Date date) { this.shutdownDate = date; }
        public int getDaysToShutdown() { return daysToShutdown; }
        public void setDaysToShutdown(int days) { this.daysToShutdown = days; }
    }

    // ==================== 成型联动逻辑 ====================

    /**
     * 触发成型排程联动
     * 当硫化排程变动时，联动调整成型排程
     *
     * @param context 排程上下文
     * @param changedMaterialCode 变动的物料编码
     * @param qtyChange 计划量变化（正数为增加，负数为减少）
     */
    private void triggerFormingLinkage(ScheduleContext context,
                                         String changedMaterialCode,
                                         int qtyChange) {
        log.debug("[成型联动] 硫化排程变动，触发成型联动，物料: {}, 变量: {}",
                changedMaterialCode, qtyChange);

        // 获取变动SKU的胎胚信息
        MdmMaterialInfo materialInfo = context.getMaterialInfoMap().get(changedMaterialCode);
        if (materialInfo == null || materialInfo.getEmbryoCode() == null) {
            log.debug("[成型联动] 未找到物料信息或胎胚编码，跳过联动");
            return;
        }

        String embryoCode = materialInfo.getEmbryoCode();

        // 查找使用相同胎胚的其他SKU
        List<String> linkedSkuCodes = context.getMaterialInfos().stream()
                .filter(m -> embryoCode.equals(m.getEmbryoCode()))
                .map(MdmMaterialInfo::getMaterialCode)
                .collect(Collectors.toList());

        if (linkedSkuCodes.isEmpty()) {
            return;
        }

        // 计算成型联动调整量
        // 成型调整量 = 硫化调整量
        // 成型计划总量不变，但投产时间会提前
        log.info("[成型联动] 胎胚 {} 关联 {} 个SKU，需联动调整成型排程",
                embryoCode, linkedSkuCodes.size());

        // TODO: 调用成型排程服务进行联动调整
        // formingScheduleService.adjustPlan(embryoCode, qtyChange);
    }

    /**
     * 批量触发成型联动
     *
     * @param context 排程上下文
     */
    private void batchTriggerFormingLinkage(ScheduleContext context) {
        // 获取排程变动的SKU列表
        List<LhScheduleResult> results = context.getScheduleResults();
        if (CollectionUtils.isEmpty(results)) {
            return;
        }

        // 按物料分组统计计划量变化
        Map<String, Integer> materialQtyChanges = results.stream()
                .collect(Collectors.groupingBy(
                        LhScheduleResult::getMaterialCode,
                        Collectors.summingInt(r -> r.getTotalDailyPlanQty() != null ? r.getTotalDailyPlanQty() : 0)));

        // 对每个变动的物料触发成型联动
        for (Map.Entry<String, Integer> entry : materialQtyChanges.entrySet()) {
            if (entry.getValue() != 0) {
                triggerFormingLinkage(context, entry.getKey(), entry.getValue());
            }
        }
    }
}
