package com.zlt.aps.lh.api.vo;

import io.swagger.annotations.ApiModel;
import io.swagger.annotations.ApiModelProperty;
import lombok.Data;

import java.io.Serializable;
import java.util.Date;

/**
 * 模具交替计划VO
 *
 * @author aps-lh
 * @date 2026-03-27
 */
@ApiModel(value = "模具交替计划VO", description = "模具交替计划展示对象")
@Data
public class MoldChangePlanVo implements Serializable {

    private static final long serialVersionUID = 1L;

    @ApiModelProperty(value = "计划日期")
    private Date planDate;

    @ApiModelProperty(value = "批次号")
    private String batchNo;

    @ApiModelProperty(value = "工单号")
    private String orderNo;

    @ApiModelProperty(value = "硫化机台")
    private String lhMachineCode;

    @ApiModelProperty(value = "计划顺位")
    private Integer planSeq;

    @ApiModelProperty(value = "左右模")
    private String leftRightMould;

    @ApiModelProperty(value = "前规格物料编码")
    private String beforeMaterialCode;

    @ApiModelProperty(value = "前规格物料描述")
    private String beforeMaterialDesc;

    @ApiModelProperty(value = "交替类型")
    private String changeType;

    @ApiModelProperty(value = "后规格物料编码")
    private String afterMaterialCode;

    @ApiModelProperty(value = "后规格物料描述")
    private String afterMaterialDesc;

    @ApiModelProperty(value = "模具号")
    private String mouldNo;

    @ApiModelProperty(value = "换模班次")
    private String shiftCode;

    @ApiModelProperty(value = "换模时间")
    private Date changeTime;

    @ApiModelProperty(value = "是否发布")
    private String isRelease;

    @ApiModelProperty(value = "完成状态")
    private String completeStatus;
}
