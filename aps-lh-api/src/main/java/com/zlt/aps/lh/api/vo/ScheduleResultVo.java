package com.zlt.aps.lh.api.vo;

import io.swagger.annotations.ApiModel;
import io.swagger.annotations.ApiModelProperty;
import lombok.Data;

import java.io.Serializable;
import java.util.Date;

/**
 * 硫化排程结果VO
 *
 * @author aps-lh
 * @date 2026-03-27
 */
@ApiModel(value = "硫化排程结果VO", description = "硫化排程结果展示对象")
@Data
public class ScheduleResultVo implements Serializable {

    private static final long serialVersionUID = 1L;

    @ApiModelProperty(value = "批次号")
    private String batchNo;

    @ApiModelProperty(value = "排程日期")
    private Date scheduleDate;

    @ApiModelProperty(value = "硫化机台编号")
    private String lhMachineCode;

    @ApiModelProperty(value = "硫化机台名称")
    private String lhMachineName;

    @ApiModelProperty(value = "物料编码")
    private String materialCode;

    @ApiModelProperty(value = "物料描述")
    private String materialDesc;

    @ApiModelProperty(value = "规格代码")
    private String specCode;

    @ApiModelProperty(value = "产品结构")
    private String structureName;

    @ApiModelProperty(value = "排产类型")
    private String scheduleType;

    @ApiModelProperty(value = "SKU状态")
    private String skuStatus;

    @ApiModelProperty(value = "硫化时间(秒)")
    private Integer lhTime;

    @ApiModelProperty(value = "计划量")
    private Integer planQty;

    @ApiModelProperty(value = "完成量")
    private Integer finishQty;

    @ApiModelProperty(value = "生产状态")
    private String productionStatus;

    @ApiModelProperty(value = "是否发布")
    private String isRelease;
}
