package com.zlt.aps.lh.controller;

import com.zlt.aps.common.core.domain.AjaxResult;
import com.zlt.aps.lh.api.dto.ScheduleContext;
import com.zlt.aps.lh.service.IScheduleService;
import io.swagger.annotations.Api;
import io.swagger.annotations.ApiOperation;
import io.swagger.annotations.ApiParam;
import lombok.extern.slf4j.Slf4j;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.format.annotation.DateTimeFormat;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;

import java.util.Date;

/**
 * 硫化排程控制器
 *
 * @author aps-lh
 * @date 2026-03-27
 */
@Slf4j
@Api(tags = "硫化排程管理")
@RestController
@RequestMapping("/schedule")
public class ScheduleController {

    @Autowired
    private IScheduleService scheduleService;

    /**
     * 执行硫化排程
     *
     * @param factoryCode  工厂编号
     * @param scheduleDate 排程日期（可选）
     * @return 排程结果
     */
    @ApiOperation("执行硫化排程")
    @PostMapping("/execute")
    public AjaxResult executeSchedule(
            @ApiParam(value = "工厂编号", required = true) @RequestParam String factoryCode,
            @ApiParam(value = "排程日期(yyyy-MM-dd)") @RequestParam(required = false)
            @DateTimeFormat(pattern = "yyyy-MM-dd") Date scheduleDate) {

        log.info("收到排程请求, 工厂: {}, 排程日期: {}", factoryCode, scheduleDate);

        try {
            ScheduleContext context = scheduleService.executeSchedule(factoryCode, scheduleDate);

            if (context.hasError()) {
                return AjaxResult.error("排程执行完成，但存在错误: " + String.join("; ", context.getErrorMessages()));
            }

            return AjaxResult.success("排程执行成功", context);

        } catch (Exception e) {
            log.error("排程执行异常", e);
            return AjaxResult.error("排程执行失败: " + e.getMessage());
        }
    }

    /**
     * 查询排程结果
     *
     * @param batchNo 批次号
     * @return 排程结果
     */
    @ApiOperation("查询排程结果")
    @GetMapping("/result/{batchNo}")
    public AjaxResult getScheduleResult(
            @ApiParam(value = "批次号", required = true) @PathVariable String batchNo) {

        ScheduleContext context = scheduleService.getScheduleResult(batchNo);
        return AjaxResult.success(context);
    }

    /**
     * 发布排程结果到MES
     *
     * @param batchNo 批次号
     * @return 发布结果
     */
    @ApiOperation("发布排程结果到MES")
    @PostMapping("/release/{batchNo}")
    public AjaxResult releaseSchedule(
            @ApiParam(value = "批次号", required = true) @PathVariable String batchNo) {

        boolean success = scheduleService.releaseSchedule(batchNo);

        if (success) {
            return AjaxResult.success("发布成功");
        } else {
            return AjaxResult.error("发布失败");
        }
    }

    /**
     * 调整排程
     *
     * @param batchNo 批次号
     * @param context 调整参数
     * @return 调整结果
     */
    @ApiOperation("调整排程")
    @PostMapping("/adjust/{batchNo}")
    public AjaxResult adjustSchedule(
            @ApiParam(value = "批次号", required = true) @PathVariable String batchNo,
            @RequestBody ScheduleContext context) {

        try {
            scheduleService.adjustSchedule(batchNo, context);
            return AjaxResult.success("调整成功");

        } catch (Exception e) {
            log.error("调整排程异常", e);
            return AjaxResult.error("调整失败: " + e.getMessage());
        }
    }
}
