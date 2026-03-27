package com.zlt.aps.mp.api.domain.entity;

import com.baomidou.mybatisplus.annotation.TableField;
import com.baomidou.mybatisplus.annotation.TableName;
import com.zlt.aps.common.core.domain.BaseEntity;
import io.swagger.annotations.ApiModel;
import io.swagger.annotations.ApiModelProperty;
import lombok.Data;
import lombok.EqualsAndHashCode;

import java.io.Serializable;
import java.math.BigDecimal;

/**
 * 月生产计划实体类（最终排产计划定稿）
 * 对应表：T_MP_MONTH_PLAN_PROD_FINAL
 *
 * @author aps-lh
 * @date 2026-03-27
 */
@ApiModel(value = "工厂月生产计划-最终排产计划定稿对象", description = "工厂月生产计划-最终排产计划定稿对象")
@Data
@EqualsAndHashCode(callSuper = true)
@TableName(value = "T_MP_MONTH_PLAN_PROD_FINAL")
public class FactoryMonthPlanProductionFinalResult extends BaseEntity implements Serializable {

    private static final long serialVersionUID = 1L;

    @ApiModelProperty(value = "工单号", name = "productionNo")
    @TableField(value = "PRODUCTION_NO")
    private String productionNo;

    @ApiModelProperty(value = "工厂编码", name = "factoryCode")
    @TableField(value = "FACTORY_CODE")
    private String factoryCode;

    @ApiModelProperty(value = "年份", name = "year")
    @TableField(value = "YEAR")
    private Integer year;

    @ApiModelProperty(value = "月份", name = "month")
    @TableField(value = "MONTH")
    private Integer month;

    @ApiModelProperty(value = "年月:YYYYMM", name = "yearMonth")
    @TableField(value = "`YEAR_MONTH`")
    private Integer yearMonth;

    @ApiModelProperty(value = "需求计划版本", name = "monthPlanVersion")
    @TableField(value = "MONTH_PLAN_VERSION")
    private String monthPlanVersion;

    @ApiModelProperty(value = "最新需求计划版本", name = "lastMonthPlanVersion")
    @TableField(value = "LAST_MONTH_PLAN_VERSION")
    private String lastMonthPlanVersion;

    @ApiModelProperty(value = "月度生产计划版本", name = "productionVersion")
    @TableField(value = "PRODUCTION_VERSION")
    private String productionVersion;

    @ApiModelProperty(value = "产品品类", name = "productTypeCode")
    @TableField(value = "PRODUCT_TYPE_CODE")
    private String productTypeCode;

    @ApiModelProperty(value = "物料编码", name = "materialCode")
    @TableField(value = "MATERIAL_CODE")
    private String materialCode;

    @ApiModelProperty(value = "物料描述", name = "materialDesc")
    @TableField(value = "MATERIAL_DESC")
    private String materialDesc;

    @ApiModelProperty(value = "MES物料编码", name = "mesMaterialCode")
    @TableField(value = "MES_MATERIAL_CODE")
    private String mesMaterialCode;

    @ApiModelProperty(value = "产品结构", name = "structureName")
    @TableField(value = "STRUCTURE_NAME")
    private String structureName;

    @ApiModelProperty(value = "英寸", name = "proSize")
    @TableField(value = "PRO_SIZE")
    private String proSize;

    @ApiModelProperty(value = "产品分类", name = "productCategory")
    @TableField(value = "PRODUCT_CATEGORY")
    private String productCategory;

    @ApiModelProperty(value = "产品状态", name = "productStatus")
    @TableField(value = "PRODUCT_STATUS")
    private String productStatus;

    @ApiModelProperty(value = "结构类型", name = "structureType")
    @TableField(value = "STRUCTURE_TYPE")
    private String structureType;

    @ApiModelProperty(value = "排产分类", name = "productionType")
    @TableField(value = "PRODUCTION_TYPE")
    private String productionType;

    @ApiModelProperty(value = "生胎代码", name = "embryoCode")
    @TableField(value = "EMBRYO_CODE")
    private String embryoCode;

    @ApiModelProperty(value = "主物料(胎胚号)", name = "mainMaterialDesc")
    @TableField(value = "MAIN_MATERIAL_DESC")
    private String mainMaterialDesc;

    @ApiModelProperty(value = "施工阶段", name = "constructionStage")
    @TableField(value = "CONSTRUCTION_STAGE")
    private String constructionStage;

    @ApiModelProperty(value = "是否零度材料", name = "isZeroRack")
    @TableField(value = "IS_ZERO_RACK")
    private String isZeroRack;

    @ApiModelProperty(value = "制造示方书号", name = "embryoNo")
    @TableField(value = "EMBRYO_NO")
    private String embryoNo;

    @ApiModelProperty(value = "文字示方书号", name = "textNo")
    @TableField(value = "TEXT_NO")
    private String textNo;

    @ApiModelProperty(value = "硫化示方书号", name = "lhNo")
    @TableField(value = "LH_NO")
    private String lhNo;

    @ApiModelProperty(value = "品牌", name = "brand")
    @TableField(value = "BRAND")
    private String brand;

    @ApiModelProperty(value = "规格", name = "specifications")
    @TableField(value = "SPECIFICATIONS")
    private String specifications;

    @ApiModelProperty(value = "主花纹", name = "mainPattern")
    @TableField(value = "MAIN_PATTERN")
    private String mainPattern;

    @ApiModelProperty(value = "花纹", name = "pattern")
    @TableField(value = "PATTERN")
    private String pattern;

    @ApiModelProperty(value = "型腔数量", name = "mouldCavityQty")
    @TableField(value = "MOULD_CAVITY_QTY")
    private Integer mouldCavityQty;

    @ApiModelProperty(value = "活块数量", name = "typeBlockQty")
    @TableField(value = "TYPE_BLOCK_QTY")
    private Integer typeBlockQty;

    @ApiModelProperty(value = "高优先级数量", name = "heightQty")
    @TableField(value = "HEIGHT_QTY")
    private Integer heightQty;

    @ApiModelProperty(value = "月均销量", name = "averageSaleQty")
    @TableField(value = "AVERAGE_SALE_QTY")
    private Integer averageSaleQty;

    @ApiModelProperty(value = "库销比", name = "inventorySalesRatio")
    @TableField(value = "INVENTORY_SALES_RATIO")
    private BigDecimal inventorySalesRatio;

    @ApiModelProperty(value = "日硫化量", name = "dayVulcanizationQty")
    @TableField(value = "DAY_VULCANIZATION_QTY")
    private Integer dayVulcanizationQty;

    @ApiModelProperty(value = "成型机台信息", name = "cxMachineCode")
    @TableField(value = "CX_MACHINE_CODE")
    private String cxMachineCode;

    @ApiModelProperty(value = "模具使用变化信息", name = "mouldChangeInfo")
    @TableField(value = "MOULD_CHANGE_INFO")
    private String mouldChangeInfo;

    @ApiModelProperty(value = "排产顺序", name = "productionSequence")
    @TableField(value = "PRODUCTION_SEQUENCE")
    private Long productionSequence;

    @ApiModelProperty(value = "单条硫化时间", name = "curingTime")
    @TableField(value = "CURING_TIME")
    private Integer curingTime;

    @ApiModelProperty(value = "净需求", name = "prodReqPlan")
    @TableField(value = "PROD_REQ_PLAN")
    private Integer prodReqPlan;

    @ApiModelProperty(value = "试制量试计划需求量", name = "trialQty")
    @TableField(value = "TRIAL_QTY")
    private Integer trialQty;

    @ApiModelProperty(value = "高优先级排产数量", name = "heightProductionQty")
    @TableField(value = "HEIGHT_PRODUCTION_QTY")
    private Integer heightProductionQty;

    @ApiModelProperty(value = "实际生产需求", name = "factProdReqQty")
    @TableField(value = "FACT_PROD_REQ_QTY")
    private Integer factProdReqQty;

    @ApiModelProperty(value = "生产实际排产量", name = "totalQty")
    @TableField(value = "TOTAL_QTY")
    private Integer totalQty;

    @ApiModelProperty(value = "中优先级排产数量", name = "midProductionQty")
    @TableField(value = "MID_PRODUCTION_QTY")
    private Integer midProductionQty;

    @ApiModelProperty(value = "周期排产储备排产数量", name = "cycleProductionQty")
    @TableField(value = "CYCLE_PRODUCTION_QTY")
    private Integer cycleProductionQty;

    @ApiModelProperty(value = "常规储备排产数量", name = "conventionProductionQty")
    @TableField(value = "CONVENTION_PRODUCTION_QTY")
    private Integer conventionProductionQty;

    @ApiModelProperty(value = "暂缓订单排产数量", name = "postponeProductionQty")
    @TableField(value = "POSTPONE_PRODUCTION_QTY")
    private Integer postponeProductionQty;

    @ApiModelProperty(value = "试制量试排产量", name = "trialProductionQty")
    @TableField(value = "TRIAL_PRODUCTION_QTY")
    private Integer trialProductionQty;

    @ApiModelProperty(value = "差异量(未排产数量)", name = "differenceQty")
    @TableField(value = "DIFFERENCE_QTY")
    private Integer differenceQty;

    // 周调整量
    @ApiModelProperty(value = "第1周调整量", name = "adjustQty1")
    @TableField(value = "ADJUST_QTY1")
    private Integer adjustQty1;

    @ApiModelProperty(value = "第2周调整量", name = "adjustQty2")
    @TableField(value = "ADJUST_QTY2")
    private Integer adjustQty2;

    @ApiModelProperty(value = "第3周调整量", name = "adjustQty3")
    @TableField(value = "ADJUST_QTY3")
    private Integer adjustQty3;

    @ApiModelProperty(value = "第4周调整量", name = "adjustQty4")
    @TableField(value = "ADJUST_QTY4")
    private Integer adjustQty4;

    @ApiModelProperty(value = "未排产原因", name = "reason")
    @TableField(value = "REASON")
    private String reason;

    @ApiModelProperty(value = "开始日期", name = "beginDay")
    @TableField(value = "BEGIN_DAY")
    private Integer beginDay;

    @ApiModelProperty(value = "结束日期", name = "endDay")
    @TableField(value = "END_DAY")
    private Integer endDay;

    // 日计划量 day1 - day31
    @ApiModelProperty(value = "DAY_1", name = "day1") @TableField(value = "DAY_1") private Integer day1;
    @ApiModelProperty(value = "DAY_2", name = "day2") @TableField(value = "DAY_2") private Integer day2;
    @ApiModelProperty(value = "DAY_3", name = "day3") @TableField(value = "DAY_3") private Integer day3;
    @ApiModelProperty(value = "DAY_4", name = "day4") @TableField(value = "DAY_4") private Integer day4;
    @ApiModelProperty(value = "DAY_5", name = "day5") @TableField(value = "DAY_5") private Integer day5;
    @ApiModelProperty(value = "DAY_6", name = "day6") @TableField(value = "DAY_6") private Integer day6;
    @ApiModelProperty(value = "DAY_7", name = "day7") @TableField(value = "DAY_7") private Integer day7;
    @ApiModelProperty(value = "DAY_8", name = "day8") @TableField(value = "DAY_8") private Integer day8;
    @ApiModelProperty(value = "DAY_9", name = "day9") @TableField(value = "DAY_9") private Integer day9;
    @ApiModelProperty(value = "DAY_10", name = "day10") @TableField(value = "DAY_10") private Integer day10;
    @ApiModelProperty(value = "DAY_11", name = "day11") @TableField(value = "DAY_11") private Integer day11;
    @ApiModelProperty(value = "DAY_12", name = "day12") @TableField(value = "DAY_12") private Integer day12;
    @ApiModelProperty(value = "DAY_13", name = "day13") @TableField(value = "DAY_13") private Integer day13;
    @ApiModelProperty(value = "DAY_14", name = "day14") @TableField(value = "DAY_14") private Integer day14;
    @ApiModelProperty(value = "DAY_15", name = "day15") @TableField(value = "DAY_15") private Integer day15;
    @ApiModelProperty(value = "DAY_16", name = "day16") @TableField(value = "DAY_16") private Integer day16;
    @ApiModelProperty(value = "DAY_17", name = "day17") @TableField(value = "DAY_17") private Integer day17;
    @ApiModelProperty(value = "DAY_18", name = "day18") @TableField(value = "DAY_18") private Integer day18;
    @ApiModelProperty(value = "DAY_19", name = "day19") @TableField(value = "DAY_19") private Integer day19;
    @ApiModelProperty(value = "DAY_20", name = "day20") @TableField(value = "DAY_20") private Integer day20;
    @ApiModelProperty(value = "DAY_21", name = "day21") @TableField(value = "DAY_21") private Integer day21;
    @ApiModelProperty(value = "DAY_22", name = "day22") @TableField(value = "DAY_22") private Integer day22;
    @ApiModelProperty(value = "DAY_23", name = "day23") @TableField(value = "DAY_23") private Integer day23;
    @ApiModelProperty(value = "DAY_24", name = "day24") @TableField(value = "DAY_24") private Integer day24;
    @ApiModelProperty(value = "DAY_25", name = "day25") @TableField(value = "DAY_25") private Integer day25;
    @ApiModelProperty(value = "DAY_26", name = "day26") @TableField(value = "DAY_26") private Integer day26;
    @ApiModelProperty(value = "DAY_27", name = "day27") @TableField(value = "DAY_27") private Integer day27;
    @ApiModelProperty(value = "DAY_28", name = "day28") @TableField(value = "DAY_28") private Integer day28;
    @ApiModelProperty(value = "DAY_29", name = "day29") @TableField(value = "DAY_29") private Integer day29;
    @ApiModelProperty(value = "DAY_30", name = "day30") @TableField(value = "DAY_30") private Integer day30;
    @ApiModelProperty(value = "DAY_31", name = "day31") @TableField(value = "DAY_31") private Integer day31;

    @ApiModelProperty(value = "硫化总工时", name = "totalVulcanizationMinutes")
    @TableField(value = "TOTAL_VULCANIZATION_MINUTES")
    private BigDecimal totalVulcanizationMinutes;

    @ApiModelProperty(value = "显示顺序", name = "displaySeq")
    @TableField(value = "DISPLAY_SEQ")
    private Integer displaySeq;

    @ApiModelProperty(value = "发布状态", name = "isRelease")
    @TableField(value = "IS_RELEASE")
    private String isRelease;

    /**
     * 获取日硫化量（双模）
     */
    public Integer getDayLhQty() {
        return dayVulcanizationQty == null ? 0 : dayVulcanizationQty * 2;
    }

    /**
     * 获取月底计划剩余量key
     */
    public String getGroupKey() {
        return String.format("%s|*|%s", factoryCode, materialDesc);
    }
}
