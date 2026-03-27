package com.zlt.aps.lh.api.domain.entity;

import com.baomidou.mybatisplus.annotation.TableField;
import com.baomidou.mybatisplus.annotation.TableName;
import com.fasterxml.jackson.annotation.JsonFormat;
import com.zlt.aps.common.core.domain.BaseEntity;
import io.swagger.annotations.ApiModel;
import io.swagger.annotations.ApiModelProperty;
import lombok.Data;

import java.io.Serializable;
import java.util.Date;

/**
 * 模具清洗计划实体类
 * 对应表：T_LH_CLEANING_PLAN
 *
 * @author 自动生成
 * @date 2026-03-23
 */
@ApiModel(value = "模具清洗计划对象", description = "模具清洗计划表实体对象")
@Data
@TableName(value = "T_LH_CLEANING_PLAN")
public class LhCleaningPlan extends BaseEntity implements Serializable {

    private static final long serialVersionUID = 1L;

    /**
     * 模具编码
     */
    @ApiModelProperty(value = "模具编码", name = "moldCode")
    @TableField(value = "MOLD_CODE")
    private String moldCode;

    /**
     * 硫化机编码
     */
    @ApiModelProperty(value = "硫化机编码", name = "lhMachineCode")
    @TableField(value = "LH_MACHINE_CODE")
    private String lhMachineCode;

    /**
     * 计划类型：干冰清洗/喷砂清洗
     */
    @ApiModelProperty(value = "计划类型", name = "planType", notes = "干冰清洗/喷砂清洗")
    @TableField(value = "PLAN_TYPE")
    private String planType;

    /**
     * 计划清洗时间
     */
    @ApiModelProperty(value = "计划清洗时间", name = "planTime")
    @TableField(value = "PLAN_TIME")
    private Date planTime;

    /**
     * 实际清洗时间
     */
    @ApiModelProperty(value = "实际清洗时间", name = "actualTime")
    @TableField(value = "ACTUAL_TIME")
    private Date actualTime;

    /**
     * 计划状态：待清洗/清洗中/已清洗/已取消
     */
    @ApiModelProperty(value = "计划状态", name = "planStatus", notes = "待清洗/清洗中/已清洗/已取消")
    @TableField(value = "PLAN_STATUS")
    private String planStatus;

    /**
     * 删除标识
     */
    @ApiModelProperty(value = "删除标识", name = "isDelete")
    @TableField(value = "IS_DELETE")
    private Integer isDelete;

    // ========== 补充字段 ==========

    /**
     * 清洗前使用次数
     */
    @ApiModelProperty(value = "清洗前使用次数", name = "beforeUsedCount")
    @TableField(value = "BEFORE_USED_COUNT")
    private Integer beforeUsedCount;

    /**
     * 清洗次数
     */
    @ApiModelProperty(value = "清洗次数", name = "cleanCount")
    @TableField(value = "CLEAN_COUNT")
    private Integer cleanCount;

    /**
     * 损失条数
     */
    @ApiModelProperty(value = "损失条数", name = "lossQty")
    @TableField(value = "LOSS_QTY")
    private Integer lossQty;

    /**
     * 清洗人员
     */
    @ApiModelProperty(value = "清洗人员", name = "cleaner")
    @TableField(value = "CLEANER")
    private String cleaner;

    /**
     * 班次号（1-8）
     */
    @ApiModelProperty(value = "班次号", name = "shiftNo")
    @TableField(value = "SHIFT_NO")
    private Integer shiftNo;

    /**
     * 批次号
     */
    @ApiModelProperty(value = "批次号", name = "batchNo")
    @TableField(value = "BATCH_NO")
    private String batchNo;

    /**
     * 创建时间
     */
    @ApiModelProperty(value = "创建时间", name = "createTime")
    @TableField(value = "CREATE_TIME")
    private Date createTime;

    /**
     * 更新时间
     */
    @ApiModelProperty(value = "更新时间", name = "updateTime")
    @TableField(value = "UPDATE_TIME")
    private Date updateTime;

    /**
     * 清洗类型代码（1-干冰清洗，2-喷砂清洗）
     */
    @ApiModelProperty(value = "清洗类型代码", name = "cleanTypeCode")
    @TableField(value = "CLEAN_TYPE_CODE")
    private String cleanTypeCode;

    /**
     * 下次计划清洗日期
     */
    @ApiModelProperty(value = "下次计划清洗日期", name = "nextPlanDate")
    @TableField(value = "NEXT_PLAN_DATE")
    private Date nextPlanDate;

    /**
     * 提前清洗标志（0-否，1-是）
     */
    @ApiModelProperty(value = "提前清洗标志", name = "isEarlyCleaning")
    @TableField(value = "IS_EARLY_CLEANING")
    private String isEarlyCleaning;

    /**
     * 清洗班组
     */
    @ApiModelProperty(value = "清洗班组", name = "cleanTeam")
    @TableField(value = "CLEAN_TEAM")
    private String cleanTeam;

    /**
     * 清洗开始时间
     */
    @ApiModelProperty(value = "清洗开始时间", name = "actualStartTime")
    @JsonFormat(pattern = "yyyy-MM-dd HH:mm:ss")
    @TableField(value = "ACTUAL_START_TIME")
    private Date actualStartTime;

    /**
     * 清洗结束时间
     */
    @ApiModelProperty(value = "清洗结束时间", name = "actualEndTime")
    @JsonFormat(pattern = "yyyy-MM-dd HH:mm:ss")
    @TableField(value = "ACTUAL_END_TIME")
    private Date actualEndTime;

    /**
     * 备注
     */
    @ApiModelProperty(value = "备注", name = "remark")
    @TableField(value = "REMARK")
    private String remark;
}
