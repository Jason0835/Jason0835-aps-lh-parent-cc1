package com.zlt.aps.mdm.api.domain.entity;

import com.baomidou.mybatisplus.annotation.TableField;
import com.baomidou.mybatisplus.annotation.TableName;
import com.zlt.aps.common.core.domain.BaseEntity;
import io.swagger.annotations.ApiModel;
import io.swagger.annotations.ApiModelProperty;
import lombok.Data;

import java.io.Serializable;

/**
 * APS设备保养计划实体类
 * 对应表：T_MDM_DEV_MAINTENANCE_PLAN
 *
 * @author zlt
 * @since 2025/12/25
 */
@ApiModel(value = "APS设备保养计划", description = "APS设备保养计划")
@Data
@TableName("T_MDM_DEV_MAINTENANCE_PLAN")
public class MdmDevMaintenancePlan extends BaseEntity implements Serializable {

    private static final long serialVersionUID = 1L;

    /**
     * 设备机台
     */
    @ApiModelProperty(value = "设备机台", name = "devCode")
    @TableField(value = "DEV_CODE")
    private String devCode;

    /**
     * 精度类型
     */
    @ApiModelProperty(value = "精度类型", name = "precisionType")
    @TableField(value = "PRECISION_TYPE")
    private String precisionType;

    /**
     * 计划时间
     */
    @ApiModelProperty(value = "计划时间", name = "operTime")
    @TableField(value = "OPER_TIME")
    private String operTime;

    /**
     * 实际时间
     */
    @ApiModelProperty(value = "实际时间", name = "firstWashTime")
    @TableField(value = "FIRST_WASH_TIME")
    private String firstWashTime;

    /**
     * 删除标识：0-正常，1-已删除
     */
    @ApiModelProperty(value = "删除标识：0-正常，1-已删除", name = "delFlag")
    @TableField(value = "DEL_FLAG")
    private Integer delFlag;

    /**
     * 版本号
     */
    @ApiModelProperty(value = "版本号", name = "dataVersion")
    @TableField(value = "DATA_VERSION")
    private String dataVersion;

    /**
     * 分公司编码
     */
    @ApiModelProperty(value = "分公司编码", name = "companyCode")
    @TableField(value = "COMPANY_CODE")
    private String companyCode;

    /**
     * 厂别
     */
    @ApiModelProperty(value = "厂别", name = "factoryCode")
    @TableField(value = "FACTORY_CODE")
    private String factoryCode;
}
