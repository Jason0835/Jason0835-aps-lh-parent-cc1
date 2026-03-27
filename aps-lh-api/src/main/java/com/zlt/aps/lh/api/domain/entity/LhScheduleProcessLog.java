package com.zlt.aps.lh.api.domain.entity;

import com.baomidou.mybatisplus.annotation.TableField;
import com.baomidou.mybatisplus.annotation.TableName;
import com.fasterxml.jackson.annotation.JsonFormat;
import com.zlt.aps.common.core.domain.BaseEntity;
import io.swagger.annotations.ApiModel;
import io.swagger.annotations.ApiModelProperty;
import lombok.Data;
import lombok.EqualsAndHashCode;

import java.io.Serializable;
import java.util.Date;

/**
 * 硫化排程日志实体类
 * 对应表：T_LH_SCHEDULE_PROCESS_LOG
 *
 * @author aps-lh
 * @date 2026-03-27
 */
@ApiModel(value = "硫化排程日志对象", description = "硫化排程日志表实体对象")
@Data
@EqualsAndHashCode(callSuper = true)
@TableName(value = "T_LH_SCHEDULE_PROCESS_LOG")
public class LhScheduleProcessLog extends BaseEntity implements Serializable {

    private static final long serialVersionUID = 1L;

    @ApiModelProperty(value = "批次号", name = "batchNo")
    @TableField(value = "BATCH_NO")
    private String batchNo;

    @ApiModelProperty(value = "排程日期", name = "scheduleDate")
    @JsonFormat(pattern = "yyyy-MM-dd")
    @TableField(value = "SCHEDULE_DATE")
    private Date scheduleDate;

    @ApiModelProperty(value = "步骤编号", name = "stepCode")
    @TableField(value = "STEP_CODE")
    private String stepCode;

    @ApiModelProperty(value = "步骤名称", name = "stepName")
    @TableField(value = "STEP_NAME")
    private String stepName;

    @ApiModelProperty(value = "开始时间", name = "startTime")
    @JsonFormat(pattern = "yyyy-MM-dd HH:mm:ss")
    @TableField(value = "START_TIME")
    private Date startTime;

    @ApiModelProperty(value = "结束时间", name = "endTime")
    @JsonFormat(pattern = "yyyy-MM-dd HH:mm:ss")
    @TableField(value = "END_TIME")
    private Date endTime;

    @ApiModelProperty(value = "执行状态", name = "status")
    @TableField(value = "STATUS")
    private String status;

    @ApiModelProperty(value = "执行结果信息", name = "message")
    @TableField(value = "MESSAGE")
    private String message;

    @ApiModelProperty(value = "异常信息", name = "errorMsg")
    @TableField(value = "ERROR_MSG")
    private String errorMsg;

    @ApiModelProperty(value = "处理数量", name = "processCount")
    @TableField(value = "PROCESS_COUNT")
    private Integer processCount;

    @ApiModelProperty(value = "分厂编码", name = "factoryCode")
    @TableField(value = "FACTORY_CODE")
    private String factoryCode;
}
