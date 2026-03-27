package com.zlt.aps.lh.engine.core;

import com.zlt.aps.lh.api.dto.ScheduleContext;
import com.zlt.aps.lh.api.enums.ScheduleStatusEnum;
import com.zlt.aps.lh.api.enums.StepResultEnum;
import lombok.extern.slf4j.Slf4j;

import java.util.Date;

/**
 * 排程引擎抽象基类
 * 模板方法模式 - 定义排程的标准流程骨架
 *
 * 排程核心流程：
 * S4.1 前置校验与数据清理
 * S4.2 基础数据初始化
 * S4.3 排程调整与SKU归集
 * S4.4 续作规格排产
 * S4.5 新增规格排产
 * S4.6 结果校验与发布保存
 *
 * @author aps-lh
 * @date 2026-03-27
 */
@Slf4j
public abstract class AbstractScheduleEngine {

    /**
     * 执行排程（模板方法）
     * 定义排程的标准流程骨架
     *
     * @param context 排程上下文
     * @return 排程结果
     */
    public final StepResultEnum execute(ScheduleContext context) {
        String batchNo = context.getBatchNo();
        log.info("========== 开始执行排程引擎, 批次号: {} ==========", batchNo);

        try {
            // 设置排程状态
            context.setScheduleStatus(ScheduleStatusEnum.SCHEDULING);

            // S4.1 前置校验与数据清理
            StepResultEnum s41Result = step41_PreValidation(context);
            context.recordStepResult("S4.1", s41Result);
            if (!s41Result.isCanProceed()) {
                return handleFailure(context, "S4.1前置校验失败");
            }

            // S4.2 基础数据初始化
            StepResultEnum s42Result = step42_DataInitialization(context);
            context.recordStepResult("S4.2", s42Result);
            if (!s42Result.isCanProceed()) {
                return handleFailure(context, "S4.2基础数据初始化失败");
            }

            // S4.3 排程调整与SKU归集
            StepResultEnum s43Result = step43_SkuCollection(context);
            context.recordStepResult("S4.3", s43Result);
            if (!s43Result.isCanProceed()) {
                return handleFailure(context, "S4.3排程调整与SKU归集失败");
            }

            // S4.4 续作规格排产
            StepResultEnum s44Result = step44_ContinuousSchedule(context);
            context.recordStepResult("S4.4", s44Result);

            // S4.5 新增规格排产
            StepResultEnum s45Result = step45_NewSchedule(context);
            context.recordStepResult("S4.5", s45Result);

            // S4.6 结果校验与发布保存
            StepResultEnum s46Result = step46_ResultValidationAndSave(context);
            context.recordStepResult("S4.6", s46Result);
            if (!s46Result.isCanProceed()) {
                return handleFailure(context, "S4.6结果校验失败");
            }

            // 设置排程成功状态
            context.setScheduleStatus(ScheduleStatusEnum.SCHEDULED);
            log.info("========== 排程执行完成, 批次号: {} ==========", batchNo);

            return StepResultEnum.SUCCESS;

        } catch (Exception e) {
            log.error("排程执行异常", e);
            context.addError("排程执行异常: " + e.getMessage());
            context.setScheduleStatus(ScheduleStatusEnum.FAILED);
            return StepResultEnum.FAILED;
        }
    }

    // ==================== 模板方法 - 子类实现 ====================

    /**
     * S4.1 前置校验与数据清理
     * 核心目标：防止重复排程、清理历史脏数据，确保排程环境干净。
     *
     * 关键步骤：
     * 1. 选择排程日期（默认T+2日）
     * 2. 校验MES下发状态
     * 3. 删除旧排程数据 + 清理旧日志
     *
     * @param context 排程上下文
     * @return 执行结果
     */
    public abstract StepResultEnum step41_PreValidation(ScheduleContext context);

    /**
     * S4.2 基础数据初始化
     * 核心目标：加载并校验排程所需的所有基础数据，保证数据完整性与一致性。
     *
     * 关键步骤：
     * 1. 加载核心基础数据
     * 2. 完整性校验
     * 3. 一致性校验
     * 4. 封装标准化数据对象
     *
     * @param context 排程上下文
     * @return 执行结果
     */
    public abstract StepResultEnum step42_DataInitialization(ScheduleContext context);

    /**
     * S4.3 排程调整与SKU归集
     * 核心目标：基于前日排程修正产量，按结构归集SKU并标记属性。
     *
     * 关键步骤：
     * 1. 复制前日排程，修正实际完成量与计划量的差额
     * 2. 按结构归集SKU，计算硫化余量
     * 3. 标记收尾/常规状态
     * 4. 区分续作/新增SKU
     *
     * @param context 排程上下文
     * @return 执行结果
     */
    public abstract StepResultEnum step43_SkuCollection(ScheduleContext context);

    /**
     * S4.4 续作规格排产
     * 核心目标：对前日延续的SKU进行产能分配、胎胚库存匹配与降模处理。
     *
     * 关键步骤：
     * 1. 换活字块排产
     * 2. 续作收尾判定
     * 3. 班次计量分配
     * 4. 胎胚库存调整
     * 5. 降模排产
     *
     * @param context 排程上下文
     * @return 执行结果
     */
    public abstract StepResultEnum step44_ContinuousSchedule(ScheduleContext context);

    /**
     * S4.5 新增规格排产
     * 核心目标：对新SKU进行优先级排序、机台匹配、换模均衡、首检均衡与开产时间计算。
     *
     * 关键步骤：
     * 1. 按优先级排序新增SKU
     * 2. 筛选可用机台，匹配模具/胶囊
     * 3. 换模次数均衡校验
     * 4. 首检均衡分配
     * 5. 计算开产时间，分配计划量
     * 6. 标记未排产SKU原因
     *
     * @param context 排程上下文
     * @return 执行结果
     */
    public abstract StepResultEnum step45_NewSchedule(ScheduleContext context);

    /**
     * S4.6 结果校验与发布保存
     * 核心目标：最终校验排程结果，生成模具交替计划，保存并准备发布。
     *
     * 关键步骤：
     * 1. 排程后置校验
     * 2. 生成模具交替计划（含首检均衡）
     * 3. 生成批次号/工单号
     * 4. 保存排程结果到数据库
     *
     * @param context 排程上下文
     * @return 执行结果
     */
    public abstract StepResultEnum step46_ResultValidationAndSave(ScheduleContext context);

    // ==================== 辅助方法 ====================

    /**
     * 处理失败情况
     *
     * @param context   排程上下文
     * @param errorMsg  错误信息
     * @return 失败结果
     */
    protected StepResultEnum handleFailure(ScheduleContext context, String errorMsg) {
        log.error("排程失败: {}", errorMsg);
        context.addError(errorMsg);
        context.setScheduleStatus(ScheduleStatusEnum.FAILED);
        return StepResultEnum.FAILED;
    }

    /**
     * 记录步骤日志
     *
     * @param stepName 步骤名称
     * @param context  排程上下文
     */
    protected void logStep(String stepName, ScheduleContext context) {
        log.info("[{}] 批次号: {}, 开始执行", stepName, context.getBatchNo());
    }

    /**
     * 记录步骤完成日志
     *
     * @param stepName 步骤名称
     * @param context  排程上下文
     * @param result   执行结果
     */
    protected void logStepComplete(String stepName, ScheduleContext context, StepResultEnum result) {
        log.info("[{}] 批次号: {}, 执行完成, 结果: {}", stepName, context.getBatchNo(), result.getDesc());
    }

    /**
     * 获取排程日期（默认T+2日）
     *
     * @return 排程日期
     */
    protected Date getDefaultScheduleDate() {
        java.util.Calendar cal = java.util.Calendar.getInstance();
        cal.add(java.util.Calendar.DAY_OF_MONTH, 2);
        return cal.getTime();
    }

    /**
     * 生成批次号
     * 规则：LHPC+年月日+3位流水号
     *
     * @return 批次号
     */
    protected String generateBatchNo() {
        java.text.SimpleDateFormat sdf = new java.text.SimpleDateFormat("yyyyMMdd");
        String dateStr = sdf.format(new Date());
        int seq = (int) (Math.random() * 900) + 100;
        return "LHPC" + dateStr + seq;
    }
}
