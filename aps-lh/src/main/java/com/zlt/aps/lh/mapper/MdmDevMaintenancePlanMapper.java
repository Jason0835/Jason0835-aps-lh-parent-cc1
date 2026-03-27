package com.zlt.aps.lh.mapper;

import com.baomidou.mybatisplus.core.mapper.BaseMapper;
import com.zlt.aps.mdm.api.domain.entity.MdmDevMaintenancePlan;
import org.apache.ibatis.annotations.Mapper;
import org.apache.ibatis.annotations.Param;

import java.util.Date;
import java.util.List;

/**
 * 设备保养计划 Mapper 接口
 *
 * @author aps-lh
 * @date 2026-03-27
 */
@Mapper
public interface MdmDevMaintenancePlanMapper extends BaseMapper<MdmDevMaintenancePlan> {

    /**
     * 查询指定日期范围的保养计划
     *
     * @param factoryCode 分厂编号
     * @param startDate   开始日期
     * @param endDate     结束日期
     * @return 保养计划列表
     */
    List<MdmDevMaintenancePlan> selectByDateRange(@Param("factoryCode") String factoryCode,
                                                   @Param("startDate") Date startDate,
                                                   @Param("endDate") Date endDate);

    /**
     * 查询指定机台的保养计划
     *
     * @param factoryCode 分厂编号
     * @param machineCode 机台编号
     * @param startDate   开始日期
     * @param endDate     结束日期
     * @return 保养计划列表
     */
    List<MdmDevMaintenancePlan> selectByMachineCode(@Param("factoryCode") String factoryCode,
                                                     @Param("machineCode") String machineCode,
                                                     @Param("startDate") Date startDate,
                                                     @Param("endDate") Date endDate);
}
