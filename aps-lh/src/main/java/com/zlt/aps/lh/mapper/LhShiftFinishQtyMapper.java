package com.zlt.aps.lh.mapper;

import com.baomidou.mybatisplus.core.mapper.BaseMapper;
import com.zlt.aps.lh.api.domain.entity.LhShiftFinishQty;
import org.apache.ibatis.annotations.Mapper;
import org.apache.ibatis.annotations.Param;

import java.util.Date;
import java.util.List;

/**
 * 硫化排程各班次完成量 Mapper 接口
 *
 * @author aps-lh
 * @date 2026-03-27
 */
@Mapper
public interface LhShiftFinishQtyMapper extends BaseMapper<LhShiftFinishQty> {

    /**
     * 查询指定日期的班次完成量
     *
     * @param factoryCode  分厂编号
     * @param scheduleDate 排程日期
     * @return 班次完成量列表
     */
    List<LhShiftFinishQty> selectByScheduleDate(@Param("factoryCode") String factoryCode,
                                                 @Param("scheduleDate") Date scheduleDate);

    /**
     * 查询指定机台和日期的班次完成量
     *
     * @param machineCode  机台编号
     * @param scheduleDate 排程日期
     * @return 班次完成量
     */
    LhShiftFinishQty selectByMachineAndDate(@Param("machineCode") String machineCode,
                                             @Param("scheduleDate") Date scheduleDate);
}
