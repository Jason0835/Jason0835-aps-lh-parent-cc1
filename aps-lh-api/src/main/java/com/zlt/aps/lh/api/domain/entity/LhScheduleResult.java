package com.zlt.aps.lh.api.domain.entity;

import com.baomidou.mybatisplus.annotation.IdType;
import com.baomidou.mybatisplus.annotation.TableField;
import com.baomidou.mybatisplus.annotation.TableId;
import com.baomidou.mybatisplus.annotation.TableName;
import com.fasterxml.jackson.annotation.JsonFormat;

import com.zlt.aps.common.core.domain.BaseEntity;
import com.zlt.aps.lh.api.enums.RowStateEnum;
import io.swagger.annotations.ApiModel;
import io.swagger.annotations.ApiModelProperty;
import lombok.Data;
import lombok.EqualsAndHashCode;

import java.io.Serializable;
import java.math.BigDecimal;
import java.util.Date;

/**
 * 硫化排程结果实体类
 * 对应表：T_LH_SCHEDULE_RESULT
 *
 * @author aps-lh
 * @date 2026-03-27
 */
@ApiModel(value = "硫化排程结果对象", description = "硫化排程结果表实体对象")
@Data
@EqualsAndHashCode(callSuper = true)
@TableName(value = "T_LH_SCHEDULE_RESULT")
public class LhScheduleResult extends BaseEntity implements Serializable {

    private static final long serialVersionUID = 1L;

    @ApiModelProperty(value = "分厂编号", name = "factoryCode")
    @TableField(value = "FACTORY_CODE")
    private String factoryCode;

    @ApiModelProperty(value = "批次号（规则：LHPC+年月日+3位流水号）", name = "batchNo")
    @TableField(value = "BATCH_NO")
    private String batchNo;

    @ApiModelProperty(value = "唯一工单号（规则：LHGD+年月日+3位流水号）", name = "orderNo")
    @TableField(value = "ORDER_NO")
    private String orderNo;

    @ApiModelProperty(value = "硫化机台编号", name = "lhMachineCode")
    @TableField(value = "LH_MACHINE_CODE")
    private String lhMachineCode;

    @ApiModelProperty(value = "左右模（L:左模；R:右模；LR:双模）", name = "leftRightMould")
    @TableField(value = "LEFT_RIGHT_MOULD")
    private String leftRightMould;

    @ApiModelProperty(value = "硫化机台名称", name = "lhMachineName")
    @TableField(value = "LH_MACHINE_NAME")
    private String lhMachineName;

    @ApiModelProperty(value = "物料编号", name = "materialCode")
    @TableField(value = "MATERIAL_CODE")
    private String materialCode;

    @ApiModelProperty(value = "规格代码", name = "specCode")
    @TableField(value = "SPEC_CODE")
    private String specCode;

    @ApiModelProperty(value = "胎胚代码", name = "embryoCode")
    @TableField(value = "EMBRYO_CODE")
    private String embryoCode;

    @ApiModelProperty(value = "产品结构", name = "structureName")
    @TableField(value = "STRUCTURE_NAME")
    private String structureName;

    @ApiModelProperty(value = "物料描述", name = "materialDesc")
    @TableField(value = "MATERIAL_DESC")
    private String materialDesc;

    @ApiModelProperty(value = "主物料(胎胚描述)", name = "mainMaterialDesc")
    @TableField(value = "MAIN_MATERIAL_DESC")
    private String mainMaterialDesc;

    @ApiModelProperty(value = "胎胚库存", name = "embryoStock")
    @TableField(value = "EMBRYO_STOCK")
    private Integer embryoStock;

    @ApiModelProperty(value = "规格描述信息", name = "specDesc")
    @TableField(value = "SPEC_DESC")
    private String specDesc;

    @ApiModelProperty(value = "硫化时长（秒）", name = "lhTime")
    @TableField(value = "LH_TIME")
    private Integer lhTime;

    @ApiModelProperty(value = "日计划数量", name = "dailyPlanQty")
    @TableField(value = "DAILY_PLAN_QTY")
    private Integer dailyPlanQty;

    @ApiModelProperty(value = "排程日期", name = "scheduleDate")
    @JsonFormat(pattern = "yyyy-MM-dd")
    @TableField(value = "SCHEDULE_DATE")
    private Date scheduleDate;

    @ApiModelProperty(value = "规格结束时间", name = "specEndTime")
    @JsonFormat(pattern = "yyyy-MM-dd HH:mm:ss")
    @TableField(value = "SPEC_END_TIME")
    private Date specEndTime;

    @ApiModelProperty(value = "生产状态:0-未生产；1-生产中；2-生产完成", name = "productionStatus")
    @TableField(value = "PRODUCTION_STATUS")
    private String productionStatus;

    // ============ 1班 ============
    @ApiModelProperty(value = "1班计划量", name = "class1PlanQty")
    @TableField(value = "CLASS1_PLAN_QTY")
    private Integer class1PlanQty;

    @ApiModelProperty(value = "1班计划开始时间", name = "class1StartTime")
    @JsonFormat(pattern = "yyyy-MM-dd HH:mm:ss")
    @TableField(value = "CLASS1_START_TIME")
    private Date class1StartTime;

    @ApiModelProperty(value = "1班计划结束时间", name = "class1EndTime")
    @JsonFormat(pattern = "yyyy-MM-dd HH:mm:ss")
    @TableField(value = "CLASS1_END_TIME")
    private Date class1EndTime;

    @ApiModelProperty(value = "1班原因分析", name = "class1Analysis")
    @TableField(value = "CLASS1_ANALYSIS")
    private String class1Analysis;

    @ApiModelProperty(value = "1班完成量", name = "class1FinishQty")
    @TableField(value = "CLASS1_FINISH_QTY")
    private Integer class1FinishQty;

    // ============ 2班 ============
    @ApiModelProperty(value = "2班计划量", name = "class2PlanQty")
    @TableField(value = "CLASS2_PLAN_QTY")
    private Integer class2PlanQty;

    @ApiModelProperty(value = "2班计划开始时间", name = "class2StartTime")
    @JsonFormat(pattern = "yyyy-MM-dd HH:mm:ss")
    @TableField(value = "CLASS2_START_TIME")
    private Date class2StartTime;

    @ApiModelProperty(value = "2班计划结束时间", name = "class2EndTime")
    @JsonFormat(pattern = "yyyy-MM-dd HH:mm:ss")
    @TableField(value = "CLASS2_END_TIME")
    private Date class2EndTime;

    @ApiModelProperty(value = "2班原因分析", name = "class2Analysis")
    @TableField(value = "CLASS2_ANALYSIS")
    private String class2Analysis;

    @ApiModelProperty(value = "2班完成量", name = "class2FinishQty")
    @TableField(value = "CLASS2_FINISH_QTY")
    private Integer class2FinishQty;

    // ============ 3班 ============
    @ApiModelProperty(value = "3班计划量", name = "class3PlanQty")
    @TableField(value = "CLASS3_PLAN_QTY")
    private Integer class3PlanQty;

    @ApiModelProperty(value = "3班计划开始时间", name = "class3StartTime")
    @JsonFormat(pattern = "yyyy-MM-dd HH:mm:ss")
    @TableField(value = "CLASS3_START_TIME")
    private Date class3StartTime;

    @ApiModelProperty(value = "3班计划结束时间", name = "class3EndTime")
    @JsonFormat(pattern = "yyyy-MM-dd HH:mm:ss")
    @TableField(value = "CLASS3_END_TIME")
    private Date class3EndTime;

    @ApiModelProperty(value = "3班原因分析", name = "class3Analysis")
    @TableField(value = "CLASS3_ANALYSIS")
    private String class3Analysis;

    @ApiModelProperty(value = "3班完成量", name = "class3FinishQty")
    @TableField(value = "CLASS3_FINISH_QTY")
    private Integer class3FinishQty;

    // ============ 4班 ============
    @ApiModelProperty(value = "4班计划量", name = "class4PlanQty")
    @TableField(value = "CLASS4_PLAN_QTY")
    private Integer class4PlanQty;

    @ApiModelProperty(value = "4班计划开始时间", name = "class4StartTime")
    @JsonFormat(pattern = "yyyy-MM-dd HH:mm:ss")
    @TableField(value = "CLASS4_START_TIME")
    private Date class4StartTime;

    @ApiModelProperty(value = "4班计划结束时间", name = "class4EndTime")
    @JsonFormat(pattern = "yyyy-MM-dd HH:mm:ss")
    @TableField(value = "CLASS4_END_TIME")
    private Date class4EndTime;

    @ApiModelProperty(value = "4班原因分析", name = "class4Analysis")
    @TableField(value = "CLASS4_ANALYSIS")
    private String class4Analysis;

    @ApiModelProperty(value = "4班完成量", name = "class4FinishQty")
    @TableField(value = "CLASS4_FINISH_QTY")
    private Integer class4FinishQty;

    // ============ 5班 ============
    @ApiModelProperty(value = "5班计划量", name = "class5PlanQty")
    @TableField(value = "CLASS5_PLAN_QTY")
    private Integer class5PlanQty;

    @ApiModelProperty(value = "5班计划开始时间", name = "class5StartTime")
    @JsonFormat(pattern = "yyyy-MM-dd HH:mm:ss")
    @TableField(value = "CLASS5_START_TIME")
    private Date class5StartTime;

    @ApiModelProperty(value = "5班计划结束时间", name = "class5EndTime")
    @JsonFormat(pattern = "yyyy-MM-dd HH:mm:ss")
    @TableField(value = "CLASS5_END_TIME")
    private Date class5EndTime;

    @ApiModelProperty(value = "5班原因分析", name = "class5Analysis")
    @TableField(value = "CLASS5_ANALYSIS")
    private String class5Analysis;

    @ApiModelProperty(value = "5班完成量", name = "class5FinishQty")
    @TableField(value = "CLASS5_FINISH_QTY")
    private Integer class5FinishQty;

    // ============ 6班 ============
    @ApiModelProperty(value = "6班计划量", name = "class6PlanQty")
    @TableField(value = "CLASS6_PLAN_QTY")
    private Integer class6PlanQty;

    @ApiModelProperty(value = "6班计划开始时间", name = "class6StartTime")
    @JsonFormat(pattern = "yyyy-MM-dd HH:mm:ss")
    @TableField(value = "CLASS6_START_TIME")
    private Date class6StartTime;

    @ApiModelProperty(value = "6班计划结束时间", name = "class6EndTime")
    @JsonFormat(pattern = "yyyy-MM-dd HH:mm:ss")
    @TableField(value = "CLASS6_END_TIME")
    private Date class6EndTime;

    @ApiModelProperty(value = "6班原因分析", name = "class6Analysis")
    @TableField(value = "CLASS6_ANALYSIS")
    private String class6Analysis;

    @ApiModelProperty(value = "6班完成量", name = "class6FinishQty")
    @TableField(value = "CLASS6_FINISH_QTY")
    private Integer class6FinishQty;

    // ============ 7班 ============
    @ApiModelProperty(value = "7班计划量", name = "class7PlanQty")
    @TableField(value = "CLASS7_PLAN_QTY")
    private Integer class7PlanQty;

    @ApiModelProperty(value = "7班计划开始时间", name = "class7StartTime")
    @JsonFormat(pattern = "yyyy-MM-dd HH:mm:ss")
    @TableField(value = "CLASS7_START_TIME")
    private Date class7StartTime;

    @ApiModelProperty(value = "7班计划结束时间", name = "class7EndTime")
    @JsonFormat(pattern = "yyyy-MM-dd HH:mm:ss")
    @TableField(value = "CLASS7_END_TIME")
    private Date class7EndTime;

    @ApiModelProperty(value = "7班原因分析", name = "class7Analysis")
    @TableField(value = "CLASS7_ANALYSIS")
    private String class7Analysis;

    @ApiModelProperty(value = "7班完成量", name = "class7FinishQty")
    @TableField(value = "CLASS7_FINISH_QTY")
    private Integer class7FinishQty;

    // ============ 8班 ============
    @ApiModelProperty(value = "8班计划量", name = "class8PlanQty")
    @TableField(value = "CLASS8_PLAN_QTY")
    private Integer class8PlanQty;

    @ApiModelProperty(value = "8班计划开始时间", name = "class8StartTime")
    @JsonFormat(pattern = "yyyy-MM-dd HH:mm:ss")
    @TableField(value = "CLASS8_START_TIME")
    private Date class8StartTime;

    @ApiModelProperty(value = "8班计划结束时间", name = "class8EndTime")
    @JsonFormat(pattern = "yyyy-MM-dd HH:mm:ss")
    @TableField(value = "CLASS8_END_TIME")
    private Date class8EndTime;

    @ApiModelProperty(value = "8班原因分析", name = "class8Analysis")
    @TableField(value = "CLASS8_ANALYSIS")
    private String class8Analysis;

    @ApiModelProperty(value = "8班完成量", name = "class8FinishQty")
    @TableField(value = "CLASS8_FINISH_QTY")
    private Integer class8FinishQty;

    // ============ 其他字段 ============
    @ApiModelProperty(value = "是否交期，0--否，1--是", name = "isDelivery")
    @TableField(value = "IS_DELIVERY")
    private String isDelivery;

    @ApiModelProperty(value = "是否发布，0-未发布，1-已发布 2-发布失败 3-超时发布 4-待发布", name = "isRelease")
    @TableField(value = "IS_RELEASE")
    private String isRelease;

    @ApiModelProperty(value = "发布成功计数器", name = "publishSuccessCount")
    @TableField(value = "PUBLISH_SUCCESS_COUNT")
    private BigDecimal publishSuccessCount;

    @ApiModelProperty(value = "最新发布成功时间", name = "newestPublishTime")
    @JsonFormat(pattern = "yyyy-MM-dd HH:mm:ss")
    @TableField(value = "NEWEST_PUBLISH_TIME")
    private Date newestPublishTime;

    @ApiModelProperty(value = "数据来源：0 自动排程；1 插单；2 导入", name = "dataSource")
    @TableField(value = "DATA_SOURCE")
    private String dataSource;

    @ApiModelProperty(value = "使用模数", name = "mouldQty")
    @TableField(value = "MOULD_QTY")
    private Integer mouldQty;

    @ApiModelProperty(value = "单班硫化量", name = "singleMouldShiftQty")
    @TableField(value = "SINGLE_MOULD_SHIFT_QTY")
    private Integer singleMouldShiftQty;

    @ApiModelProperty(value = "模具信息 JSON字符串", name = "mouldInfo")
    @TableField(value = "MOULD_INFO")
    private String mouldInfo;

    @ApiModelProperty(value = "硫化方式", name = "mouldMethod")
    @TableField(value = "MOULD_METHOD")
    private String mouldMethod;

    @ApiModelProperty(value = "施工阶段 00 无工艺 01 试制 02 量试 03 正式", name = "constructionStage")
    @TableField(value = "CONSTRUCTION_STAGE")
    private String constructionStage;

    @ApiModelProperty(value = "制造示方书号", name = "embryoNo")
    @TableField(value = "EMBRYO_NO")
    private String embryoNo;

    @ApiModelProperty(value = "文字示方书号", name = "textNo")
    @TableField(value = "TEXT_NO")
    private String textNo;

    @ApiModelProperty(value = "硫化示方书号", name = "lhNo")
    @TableField(value = "LH_NO")
    private String lhNo;

    @ApiModelProperty(value = "月计划需求版本", name = "monthPlanVersion")
    @TableField(value = "MONTH_PLAN_VERSION")
    private String monthPlanVersion;

    @ApiModelProperty(value = "机台排序号", name = "machineOrder")
    @TableField(value = "MACHINE_ORDER")
    private Integer machineOrder;

    @ApiModelProperty(value = "是否试制量试", name = "isTrial")
    @TableField(value = "IS_TRIAL")
    private String isTrial;

    @ApiModelProperty(value = "实际排程日期", name = "realScheduleDate")
    @JsonFormat(pattern = "yyyy-MM-dd")
    @TableField(value = "REAL_SCHEDULE_DATE")
    private Date realScheduleDate;

    @ApiModelProperty(value = "T日规格结束时间", name = "tdaySpecEndTime")
    @JsonFormat(pattern = "yyyy-MM-dd HH:mm:ss")
    @TableField(value = "TDAY_SPEC_END_TIME")
    private Date tdaySpecEndTime;

    @ApiModelProperty(value = "是否首排", name = "isFirst")
    @TableField(value = "IS_FIRST")
    private String isFirst;

    @ApiModelProperty(value = "硫化余量", name = "mouldSurplusQty")
    @TableField(value = "MOULD_SURPLUS_QTY")
    private Integer mouldSurplusQty;

    @ApiModelProperty(value = "是否收尾", name = "isEnd")
    @TableField(value = "IS_END")
    private String isEnd;

    @ApiModelProperty(value = "月计划排产版本", name = "productionVersion")
    @TableField(value = "PRODUCTION_VERSION")
    private String productionVersion;

    @ApiModelProperty(value = "模具号 多个以逗号分隔", name = "mouldCode")
    @TableField(value = "MOULD_CODE")
    private String mouldCode;

    @ApiModelProperty(value = "是否拆分", name = "isSplit")
    @TableField(value = "IS_SPLIT")
    private String isSplit;

    @ApiModelProperty(value = "排程顺序", name = "scheduleOrder")
    @TableField(value = "SCHEDULE_ORDER")
    private String scheduleOrder;

    @ApiModelProperty(value = "排程类型 01-续作 02-新增", name = "scheduleType")
    @TableField(value = "SCHEDULE_TYPE")
    private String scheduleType;

    @ApiModelProperty(value = "是否换模", name = "isChangeMould")
    @TableField(value = "IS_CHANGE_MOULD")
    private String isChangeMould;

    @ApiModelProperty(value = "总计划数量", name = "totalDailyPlanQty")
    @TableField(value = "TOTAL_DAILY_PLAN_QTY")
    private Integer totalDailyPlanQty;
}
