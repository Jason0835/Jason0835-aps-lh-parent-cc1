package com.zlt.aps.mdm.api.domain.entity;

import com.baomidou.mybatisplus.annotation.TableField;
import com.baomidou.mybatisplus.annotation.TableName;
import com.zlt.aps.common.core.domain.BaseEntity;
import io.swagger.annotations.ApiModel;
import io.swagger.annotations.ApiModelProperty;
import lombok.Data;

import java.io.Serializable;

/**
 * APS胶囊已使用次数实体类
 * 对应表：T_MDM_LH_REPAIR_CAPSULE
 *
 * @author zlt
 * @since 2025/12/25
 */
@ApiModel(value = "APS胶囊已使用次数", description = "APS胶囊已使用次数")
@Data
@TableName("T_MDM_LH_REPAIR_CAPSULE")
public class MdmLhRepairCapsule extends BaseEntity implements Serializable {

    private static final long serialVersionUID = 1L;

    /**
     * 获取日期
     */
    @ApiModelProperty(value = "获取日期", name = "obtainTime")
    @TableField(value = "OBTAIN_TIME")
    private String obtainTime;

    /**
     * 硫化机台
     */
    @ApiModelProperty(value = "硫化机台", name = "lhCode")
    @TableField(value = "LH_CODE")
    private String lhCode;

    /**
     * 当前生产的物料编码
     */
    @ApiModelProperty(value = "当前生产的物料编码", name = "materialCode")
    @TableField(value = "MATERIAL_CODE")
    private String materialCode;

    /**
     * 已使用次数
     */
    @ApiModelProperty(value = "已使用次数", name = "replaceCapsuleCount")
    @TableField(value = "REPLACE_CAPSULE_COUNT")
    private Integer replaceCapsuleCount;

    /**
     * 已使用次数2
     */
    @ApiModelProperty(value = "已使用次数2", name = "replaceCapsuleCount2")
    @TableField(value = "REPLACE_CAPSULE_COUNT2")
    private Integer replaceCapsuleCount2;

    /**
     * 品牌
     */
    @ApiModelProperty(value = "品牌", name = "brand")
    @TableField(value = "BRAND")
    private String brand;

    /**
     * 备注
     */
    @ApiModelProperty(value = "备注", name = "remark")
    @TableField(value = "REMARK")
    private String remark;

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
     * 分厂
     */
    @ApiModelProperty(value = "分厂", name = "factoryCode")
    @TableField(value = "FACTORY_CODE")
    private String factoryCode;
}
