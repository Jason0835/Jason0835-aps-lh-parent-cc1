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
 * 模具交替计划实体类
 * 对应表：T_LH_MOULD_CHANGE_PLAN
 *
 * @author aps-lh
 * @date 2026-03-27
 */
@ApiModel(value = "模具交替计划对象", description = "模具交替计划表实体对象")
@Data
@EqualsAndHashCode(callSuper = true)
@TableName(value = "T_LH_MOULD_CHANGE_PLAN")
public class LhMouldChangePlan extends BaseEntity implements Serializable {

    private static final long serialVersionUID = 1L;

    @ApiModelProperty(value = "计划日期", name = "planDate")
    @JsonFormat(pattern = "yyyy-MM-dd")
    @TableField(value = "PLAN_DATE")
    private Date planDate;

    @ApiModelProperty(value = "硫化排程批次号", name = "batchNo")
    @TableField(value = "BATCH_NO")
    private String batchNo;

    @ApiModelProperty(value = "工单号（规则：CHG+yyyymmdd+3位流水号）", name = "orderNo")
    @TableField(value = "ORDER_NO")
    private String orderNo;

    @ApiModelProperty(value = "硫化机台", name = "lhMachineCode")
    @TableField(value = "LH_MACHINE_CODE")
    private String lhMachineCode;

    @ApiModelProperty(value = "计划顺位", name = "planSeq")
    @TableField(value = "PLAN_SEQ")
    private Integer planSeq;

    @ApiModelProperty(value = "左右模（L:左模；R:右模；LR:双模）", name = "leftRightMould")
    @TableField(value = "LEFT_RIGHT_MOULD")
    private String leftRightMould;

    @ApiModelProperty(value = "前规格物料编码", name = "beforeMaterialCode")
    @TableField(value = "BEFORE_MATERIAL_CODE")
    private String beforeMaterialCode;

    @ApiModelProperty(value = "前规格物料描述", name = "beforeMaterialDesc")
    @TableField(value = "BEFORE_MATERIAL_DESC")
    private String beforeMaterialDesc;

    @ApiModelProperty(value = "交替类型：1-正规、2-换活字块、3-模具干冰清洗、4-模具喷砂清洗", name = "changeType")
    @TableField(value = "CHANGE_TYPE")
    private String changeType;

    @ApiModelProperty(value = "后规格物料编码", name = "afterMaterialCode")
    @TableField(value = "AFTER_MATERIAL_CODE")
    private String afterMaterialCode;

    @ApiModelProperty(value = "后规格物料描述", name = "afterMaterialDesc")
    @TableField(value = "AFTER_MATERIAL_DESC")
    private String afterMaterialDesc;

    @ApiModelProperty(value = "模具号", name = "mouldCode")
    @TableField(value = "MOULD_CODE")
    private String mouldCode;

    @ApiModelProperty(value = "换模班次：1-夜班、2-早班、3-中班", name = "shiftCode")
    @TableField(value = "SHIFT_CODE")
    private String shiftCode;

    @ApiModelProperty(value = "换模时间", name = "changeTime")
    @JsonFormat(pattern = "yyyy-MM-dd HH:mm:ss")
    @TableField(value = "CHANGE_TIME")
    private Date changeTime;

    @ApiModelProperty(value = "是否发布：0-未发布、1-已发布、2-发布失败、3-超时发布、4-待发布", name = "isRelease")
    @TableField(value = "IS_RELEASE")
    private String isRelease;

    @ApiModelProperty(value = "模具交替完成状态：0-未完成、1-已完成", name = "completeStatus")
    @TableField(value = "COMPLETE_STATUS")
    private String completeStatus;

    @ApiModelProperty(value = "分厂编号", name = "factoryCode")
    @TableField(value = "FACTORY_CODE")
    private String factoryCode;

    @ApiModelProperty(value = "施工阶段", name = "constructionStage")
    @TableField(value = "CONSTRUCTION_STAGE")
    private String constructionStage;

    // ========== 补充字段 ==========

    /**
     * 是否需要首检（0-否，1-是）
     */
    @ApiModelProperty(value = "是否需要首检", name = "needFirstInspection")
    @TableField(value = "NEED_FIRST_INSPECTION")
    private String needFirstInspection;

    /**
     * 首检时间（分钟）
     */
    @ApiModelProperty(value = "首检时间", name = "firstInspectionMinutes")
    @TableField(value = "FIRST_INSPECTION_MINUTES")
    private Integer firstInspectionMinutes;

    /**
     * 预热时间（小时）
     */
    @ApiModelProperty(value = "预热时间", name = "preheatHours")
    @TableField(value = "PREHEAT_HOURS")
    private Integer preheatHours;

    /**
     * 换模时间（分钟）
     */
    @ApiModelProperty(value = "换模时间", name = "changeMinutes")
    @TableField(value = "CHANGE_MINUTES")
    private Integer changeMinutes;

    /**
     * 模块号（用于标识模具组）
     */
    @ApiModelProperty(value = "模号", name = "mouldGroupCode")
    @TableField(value = "MOULD_GROUP_CODE")
    private String mouldGroupCode;

    /**
     * 胎面花纹
     */
    @ApiModelProperty(value = "胎面花纹", name = "treadPattern")
    @TableField(value = "TREAD_PATTERN")
    private String treadPattern;

    /**
     * 胎胚规格
     */
    @ApiModelProperty(value = "胎胚规格", name = "embryoSpecification")
    @TableField(value = "EMBRYO_SPECIFICATION")
    private String embryoSpecification;

    /**
     * 换模类型：1-换模，2-降模，3-换活字块
     */
    @ApiModelProperty(value = "换模类型", name = "moldChangeType")
    @TableField(value = "MOLD_CHANGE_TYPE")
    private String moldChangeType;

    /**
     * 计划换模时间
     */
    @ApiModelProperty(value = "计划换模时间", name = "planChangeTime")
    @TableField(value = "PLAN_CHANGE_TIME")
    private String planChangeTime;

    /**
     * 预计开产时间
     */
    @ApiModelProperty(value = "预计开产时间", name = "estimatedProductionTime")
    @JsonFormat(pattern = "yyyy-MM-dd HH:mm:ss")
    @TableField(value = "ESTIMATED_PRODUCTION_TIME")
    private String estimatedProductionTime;

    /**
     * 班次序号（1-8）
     */
    @ApiModelProperty(value = "班次序号", name = "shiftIndex")
    @TableField(value = "SHIFT_INDEX")
    private Integer shiftIndex;

    /**
     * 备注
     */
    @ApiModelProperty(value = "备注", name = "remark")
    @TableField(value = "REMARK")
    private String remark;

    /**
     * 换模原因
     */
    @ApiModelProperty(value = "换模原因", name = "changeReason")
    @TableField(value = "CHANGE_REASON")
    private String changeReason;

    /**
     * 首检状态（0-未完成，1-已完成）
     */
    @ApiModelProperty(value = "首检状态", name = "firstInspectionStatus")
    @TableField(value = "FIRST_INSPECTION_STATUS")
    private String firstInspectionStatus;
}
