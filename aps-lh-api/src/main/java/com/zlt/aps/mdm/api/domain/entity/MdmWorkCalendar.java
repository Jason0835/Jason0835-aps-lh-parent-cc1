package com.zlt.aps.mdm.api.domain.entity;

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
 * 工作日历实体类
 * 对应表：T_MDM_WORK_CALENDAR
 *
 * @author aps-lh
 * @date 2026-03-27
 */
@ApiModel(value = "工作日历对象", description = "工作日历表实体对象")
@Data
@EqualsAndHashCode(callSuper = true)
@TableName(value = "T_MDM_WORK_CALENDAR")
public class MdmWorkCalendar extends BaseEntity implements Serializable {

    private static final long serialVersionUID = 1L;

    @ApiModelProperty(value = "分厂编码", name = "factoryCode")
    @TableField(value = "FACTORY_CODE")
    private String factoryCode;

    @ApiModelProperty(value = "日期", name = "workDate")
    @JsonFormat(pattern = "yyyy-MM-dd")
    @TableField(value = "WORK_DATE")
    private Date workDate;

    @ApiModelProperty(value = "是否工作日，0-否，1-是", name = "isWorkDay")
    @TableField(value = "IS_WORK_DAY")
    private String isWorkDay;

    @ApiModelProperty(value = "班次类型", name = "shiftType")
    @TableField(value = "SHIFT_TYPE")
    private String shiftType;

    @ApiModelProperty(value = "备注", name = "remark")
    @TableField(value = "REMARK")
    private String remark;
}
