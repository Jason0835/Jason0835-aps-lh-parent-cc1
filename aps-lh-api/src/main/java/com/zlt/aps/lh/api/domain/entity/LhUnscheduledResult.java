package com.zlt.aps.lh.api.domain.entity;

import com.baomidou.mybatisplus.annotation.TableField;
import com.baomidou.mybatisplus.annotation.TableName;

import com.zlt.aps.common.core.domain.BaseEntity;
import com.fasterxml.jackson.annotation.JsonFormat;
import io.swagger.annotations.ApiModel;
import io.swagger.annotations.ApiModelProperty;
import lombok.Data;
import lombok.EqualsAndHashCode;

import java.io.Serializable;
import java.util.Date;

/**
 * 硫化未排结果实体类
 * 对应表：T_LH_UNSCHEDULED_RESULT
 *
 * @author aps-lh
 * @date 2026-03-27
 */
@ApiModel(value = "硫化未排结果对象", description = "硫化未排结果表实体对象")
@Data
@EqualsAndHashCode(callSuper = true)
@TableName(value = "T_LH_UNSCHEDULED_RESULT")
public class LhUnscheduledResult extends BaseEntity implements Serializable {

    private static final long serialVersionUID = 1L;

    @ApiModelProperty(value = "分厂编号", name = "factoryCode")
    @TableField(value = "FACTORY_CODE")
    private String factoryCode;

    @ApiModelProperty(value = "自动排程批次号", name = "batchNo")
    @TableField(value = "BATCH_NO")
    private String batchNo;

    @ApiModelProperty(value = "工单号", name = "orderNo")
    @TableField(value = "ORDER_NO")
    private String orderNo;

    @ApiModelProperty(value = "物料编码", name = "materialCode")
    @TableField(value = "MATERIAL_CODE")
    private String materialCode;

    @ApiModelProperty(value = "物料描述", name = "materialDesc")
    @TableField(value = "MATERIAL_DESC")
    private String materialDesc;

    @ApiModelProperty(value = "规格代码", name = "specCode")
    @TableField(value = "SPEC_CODE")
    private String specCode;

    @ApiModelProperty(value = "产品结构", name = "structureName")
    @TableField(value = "STRUCTURE_NAME")
    private String structureName;

    @ApiModelProperty(value = "胎胚代码", name = "embryoCode")
    @TableField(value = "EMBRYO_CODE")
    private String embryoCode;

    @ApiModelProperty(value = "月计划需求量", name = "monthPlanQty")
    @TableField(value = "MONTH_PLAN_QTY")
    private Integer monthPlanQty;

    @ApiModelProperty(value = "硫化已完成量", name = "finishedQty")
    @TableField(value = "FINISHED_QTY")
    private Integer finishedQty;

    @ApiModelProperty(value = "硫化余量", name = "remainingQty")
    @TableField(value = "REMAINING_QTY")
    private Integer remainingQty;

    @ApiModelProperty(value = "未排产原因", name = "unscheduledReason")
    @TableField(value = "UNSCHEDULED_REASON")
    private String unscheduledReason;

    @ApiModelProperty(value = "未排产原因代码", name = "unscheduledReasonCode")
    @TableField(value = "UNSCHEDULED_REASON_CODE")
    private String unscheduledReasonCode;

    @ApiModelProperty(value = "排程日期", name = "scheduleDate")
    @TableField(value = "SCHEDULE_DATE")
    private Date scheduleDate;

    @ApiModelProperty(value = "供应链优先级", name = "supplyChainPriority")
    @TableField(value = "SUPPLY_CHAIN_PRIORITY")
    private String supplyChainPriority;

    @ApiModelProperty(value = "可用模具数", name = "availableMoldQty")
    @TableField(value = "AVAILABLE_MOLD_QTY")
    private Integer availableMoldQty;

    @ApiModelProperty(value = "胎胚库存", name = "embryoStock")
    @TableField(value = "EMBRYO_STOCK")
    private Integer embryoStock;

    @ApiModelProperty(value = "施工阶段", name = "constructionStage")
    @TableField(value = "CONSTRUCTION_STAGE")
    private String constructionStage;

    @ApiModelProperty(value = "月计划需求版本", name = "monthPlanVersion")
    @TableField(value = "MONTH_PLAN_VERSION")
    private String monthPlanVersion;

    // ========== 补充字段 ==========

    /**
     * 锁定上机日期
     */
    @ApiModelProperty(value = "锁定上机日期", name = "lockedOnlineDate")
    @JsonFormat(pattern = "yyyy-MM-dd")
    @TableField(value = "LOCKED_ONLINE_DATE")
    private Date lockedOnlineDate;

    /**
     * 延误天数
     */
    @ApiModelProperty(value = "延误天数", name = "delayDays")
    @TableField(value = "DELAY_DAYS")
    private Integer delayDays;

    /**
     * 是否首排（0-否，1-是）
     */
    @ApiModelProperty(value = "是否首排", name = "isFirst")
    @TableField(value = "IS_FIRST")
    private String isFirst;

    /**
     * 排程类型（01-续作，02-新增）
     */
    @ApiModelProperty(value = "排程类型", name = "scheduleType")
    @TableField(value = "SCHEDULE_TYPE")
    private String scheduleType;

    /**
     * 是否收尾（0-否，1-是）
     */
    @ApiModelProperty(value = "是否收尾", name = "isFinishing")
    @TableField(value = "IS_FINISHING")
    private String isFinishing;

    /**
     * 预计收尾日期
     */
    @ApiModelProperty(value = "预计收尾日期", name = "estimatedFinishDate")
    @JsonFormat(pattern = "yyyy-MM-dd")
    @TableField(value = "ESTIMATED_FINISH_DATE")
    private Date estimatedFinishDate;

    /**
     * 分配的机台编号
     */
    @ApiModelProperty(value = "分配的机台编号", name = "assignedMachineCode")
    @TableField(value = "ASSIGNED_MACHINE_CODE")
    private String assignedMachineCode;

    /**
     * 分配的模具号
     */
    @ApiModelProperty(value = "分配的模具号", name = "assignedMouldCode")
    @TableField(value = "ASSIGNED_MOULD_CODE")
    private String assignedMouldCode;

    /**
     * 优先级分数
     */
    @ApiModelProperty(value = "优先级分数", name = "priorityScore")
    @TableField(value = "PRIORITY_SCORE")
    private Integer priorityScore;

    /**
     * 延误开始日期
     */
    @ApiModelProperty(value = "延误开始日期", name = "delayStartDate")
    @JsonFormat(pattern = "yyyy-MM-dd")
    @TableField(value = "DELAY_START_DATE")
    private Date delayStartDate;

    /**
     * 未排产数量
     */
    @ApiModelProperty(value = "未排产数量", name = "unscheduledQty")
    @TableField(value = "UNSCHEDULED_QTY")
    private Integer unscheduledQty;
}
