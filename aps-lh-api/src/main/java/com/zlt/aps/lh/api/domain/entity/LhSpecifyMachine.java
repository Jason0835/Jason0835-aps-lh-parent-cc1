package com.zlt.aps.lh.api.domain.entity;

import com.baomidou.mybatisplus.annotation.TableField;
import com.baomidou.mybatisplus.annotation.TableName;

import com.zlt.aps.common.core.domain.BaseEntity;
import io.swagger.annotations.ApiModel;
import io.swagger.annotations.ApiModelProperty;
import lombok.Data;

import java.io.Serializable;

/**
 * 硫化定点机台信息实体类
 * 对应表：T_LH_SPECIFY_MACHINE
 *
 * @author 自动生成
 * @date 2026-03-23
 */
@ApiModel(value = "硫化定点机台信息对象", description = "硫化定点机台信息对象")
@Data
@TableName(value = "T_LH_SPECIFY_MACHINE")
public class LhSpecifyMachine extends BaseEntity implements Serializable {

    private static final long serialVersionUID = 1149060431772573064L;

    /**
     * 分厂编号
     */
    @ApiModelProperty(value = "分厂编号", name = "factoryCode")
    @TableField(value = "FACTORY_CODE")
    private String factoryCode;

    /**
     * 规格代码
     */
    @ApiModelProperty(value = "规格代码", name = "specCode")
    @TableField(value = "SPEC_CODE")
    private String specCode;

    /**
     * 机台编号
     */
    @ApiModelProperty(value = "机台编号", name = "machineCode")
    @TableField(value = "MACHINE_CODE")
    private String machineCode;

    /**
     * 线路，数据维护在数据字典：0-生产线、1-备用线
     */
    @ApiModelProperty(value = "线路，数据维护在数据字典：0-生产线、1-备用线", name = "lineType")
    @TableField(value = "LINE_TYPE")
    private String lineType;

    /**
     * 作业类型，数据维护在数据字典：0-限制作业；1-不可作业
     */
    @ApiModelProperty(value = "作业类型，数据维护在数据字典：0-限制作业；1-不可作业", name = "jobType")
    @TableField(value = "JOB_TYPE")
    private String jobType;

    // ========== 补充字段 ==========

    /**
     * 物料编码
     */
    @ApiModelProperty(value = "物料编码", name = "materialCode")
    @TableField(value = "MATERIAL_CODE")
    private String materialCode;

    /**
     * 结构
     */
    @ApiModelProperty(value = "结构", name = "structureName")
    @TableField(value = "STRUCTURE_NAME")
    private String structureName;

    /**
     * 模壳编号
     */
    @ApiModelProperty(value = "模壳编号", name = "mouldShellCode")
    @TableField(value = "MOULD_SHELL_CODE")
    private String mouldShellCode;

    /**
     * 备注
     */
    @ApiModelProperty(value = "备注", name = "remark")
    @TableField(value = "REMARK")
    private String remark;
}
