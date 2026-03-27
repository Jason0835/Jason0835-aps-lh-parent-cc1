package com.zlt.aps.lh.api.domain.entity;

import com.baomidou.mybatisplus.annotation.FieldStrategy;
import com.baomidou.mybatisplus.annotation.TableField;
import com.baomidou.mybatisplus.annotation.TableName;

import com.zlt.aps.common.core.domain.BaseEntity;
import io.swagger.annotations.ApiModel;
import io.swagger.annotations.ApiModelProperty;
import lombok.Data;

import java.io.Serializable;
import java.math.BigDecimal;

/**
 * 硫化机台信息实体类
 * 对应表：T_LH_MACHINE_INFO
 *
 * @author 自动生成
 * @date 2026-03-23
 */
@ApiModel(value = "硫化机台信息对象", description = "硫化机台信息对象")
@Data
@TableName(value = "T_LH_MACHINE_INFO")
public class LhMachineInfo extends BaseEntity implements Serializable {

    private static final long serialVersionUID = 6804706470628270367L;

    /**
     * 分厂编号
     */
    @ApiModelProperty(value = "分厂编号", name = "factoryCode")
    @TableField(value = "FACTORY_CODE")
    private String factoryCode;

    /**
     * 机台编号
     */
    @ApiModelProperty(value = "机台编号", name = "machineCode")
    @TableField(value = "MACHINE_CODE")
    private String machineCode;

    /**
     * 机台名称
     */
    @ApiModelProperty(value = "机台名称", name = "machineName")
    @TableField(value = "MACHINE_NAME")
    private String machineName;

    /**
     * 寸口信息
     */
    @ApiModelProperty(value = "寸口信息", name = "dimension")
    @TableField(value = "DIMENSION")
    private BigDecimal dimension;

    /**
     * 向心机构，数据字典取值（如：0-无，1-有）
     */
    @ApiModelProperty(value = "向心机构，数据字典IS_HAVE取值", name = "centripetalMechanism")
    @TableField(value = "CENTRIPETAL_MECHANISM")
    private String centripetalMechanism;

    /**
     * 生产寸口范围下限，单位：英寸
     */
    @ApiModelProperty(value = "生产寸口范围下限，单位：英寸", name = "dimensionMinimum")
    @TableField(value = "DIMENSION_MINIMUM")
    private BigDecimal dimensionMinimum;

    /**
     * 生产寸口范围上限，单位：英寸
     */
    @ApiModelProperty(value = "生产寸口范围上限，单位：英寸", name = "dimensionMaximum")
    @TableField(value = "DIMENSION_MAXIMUM")
    private BigDecimal dimensionMaximum;

    /**
     * 班制，如：三班制、两班制，对应数据字典 CLASS_SHIFT
     */
    @ApiModelProperty(value = "班制，如：三班制、两班制，对应数据字典 CLASS_SHIFT", name = "classShift")
    @TableField(value = "CLASS_SHIFT")
    private String classShift;

    /**
     * 最大使用模具数量，范围 0-255
     */
    @ApiModelProperty(value = "模台数", name = "maxMoldNum")
    @TableField(value = "MAX_MOLD_NUM")
    private Integer maxMoldNum;

    /**
     * 生产定额，单班一次生产量，单位：条
     */
    @ApiModelProperty(value = "生产定额，单班一次生产量，单位：条", name = "quota")
    @TableField(value = "QUOTA")
    private Integer quota;

    /**
     * 开机班次，如：中班、夜班，对应数据字典 CLASS_NUM
     */
    @ApiModelProperty(value = "开机班次，如：中班、夜班，对应数据字典 CLASS_NUM", name = "openMachineClass")
    @TableField(value = "OPEN_MACHINE_CLASS")
    private String openMachineClass;

    /**
     * 是否启用
     */
    @ApiModelProperty(value = "是否启用，字典：sys_enable_disable", name = "status")
    @TableField(value = "STATUS")
    private String status;

    /**
     * 机台类型
     */
    @ApiModelProperty(value = "机台类型，字典：LH_MACHINE_TYPE", name = "machineType")
    @TableField(value = "MACHINE_TYPE")
    private String machineType;

    /**
     * 模具关系
     */
    @ApiModelProperty(value = "模具关系", name = "moldRelationList")
    @TableField(value = "MOLD_RELATION_LIST")
    private String moldRelationList;

    /**
     * 机台顺序
     */
    @ApiModelProperty(value = "机台顺序", name = "machineOrder")
    @TableField(value = "MACHINE_ORDER", updateStrategy = FieldStrategy.IGNORED, jdbcType = org.apache.ibatis.type.JdbcType.INTEGER)
    private Integer machineOrder;

    /**
     * 备注
     */
    @ApiModelProperty(value = "备注", name = "remark")
    @TableField("REMARK")
    private String remark;

    /**
     * 厂家
     */
    @ApiModelProperty(value = "厂家", name = "manufacturer")
    @TableField("MANUFACTURER")
    private String manufacturer;

    /**
     * 尺寸
     */
    @ApiModelProperty(value = "尺寸", name = "dimensionSize")
    @TableField("DIMENSION_SIZE")
    private String dimensionSize;

    /**
     * 热板直径，单位：mm
     */
    @ApiModelProperty(value = "热板直径，单位：mm", name = "hotPlateDiameter")
    @TableField("HOT_PLATE_DIAMETER")
    private String hotPlateDiameter;

    /**
     * 模套型号，默认值：通用
     */
    @ApiModelProperty(value = "模套型号", name = "mouldSetCode")
    @TableField("MOULD_SET_CODE")
    private String mouldSetCode;

    // ========== 补充字段 ==========

    /**
     * 所在硫化线
     */
    @ApiModelProperty(value = "所在硫化线", name = "productionLine")
    @TableField("PRODUCTION_LINE")
    private String productionLine;

    /**
     * 左模胶囊已使用次数
     */
    @ApiModelProperty(value = "左模胶囊已使用次数", name = "leftCapsuleUsedCount")
    @TableField("LEFT_CAPSULE_USED_COUNT")
    private Integer leftCapsuleUsedCount;

    /**
     * 右模胶囊已使用次数
     */
    @ApiModelProperty(value = "右模胶囊已使用次数", name = "rightCapsuleUsedCount")
    @TableField("RIGHT_CAPSULE_USED_COUNT")
    private Integer rightCapsuleUsedCount;

    /**
     * 胶囊预警阈值（默认430次）
     */
    @ApiModelProperty(value = "胶囊预警阈值", name = "capsuleWarnThreshold")
    @TableField("CAPSULE_WARN_THRESHOLD")
    private Integer capsuleWarnThreshold;

    /**
     * 胶囊强制下机阈值（默认450次）
     */
    @ApiModelProperty(value = "胶囊强制下机阈值", name = "capsuleForceThreshold")
    @TableField("CAPSULE_FORCE_THRESHOLD")
    private Integer capsuleForceThreshold;

    /**
     * 地沟编号（用于维保安排）
     */
    @ApiModelProperty(value = "地沟编号", name = "trenchCode")
    @TableField("TRENCH_CODE")
    private String trenchCode;
}
