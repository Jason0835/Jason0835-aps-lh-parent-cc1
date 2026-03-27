package com.zlt.aps.lh.service;

import com.zlt.aps.lh.api.dto.ScheduleContext;
import com.zlt.aps.lh.api.enums.StepResultEnum;

import java.util.Date;

/**
 * 硫化排程服务接口
 *
 * @author aps-lh
 * @date 2026-03-27
 */
public interface IScheduleService {

    /**
     * 执行排程
     *
     * @param factoryCode  工厂编号
     * @param scheduleDate 排程日期（可选，默认T+2日）
     * @return 排程上下文
     */
    ScheduleContext executeSchedule(String factoryCode, Date scheduleDate);

    /**
     * 执行排程（带上下文）
     *
     * @param context 排程上下文
     * @return 执行结果
     */
    StepResultEnum executeSchedule(ScheduleContext context);

    /**
     * 查询排程结果
     *
     * @param batchNo 批次号
     * @return 排程上下文
     */
    ScheduleContext getScheduleResult(String batchNo);

    /**
     * 发布排程结果到MES
     *
     * @param batchNo 批次号
     * @return 是否成功
     */
    boolean releaseSchedule(String batchNo);

    /**
     * 调整排程
     *
     * @param batchNo 批次号
     * @param context 调整上下文
     * @return 调整结果
     */
    StepResultEnum adjustSchedule(String batchNo, ScheduleContext context);
}
