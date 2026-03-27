package com.zlt.aps.lh.mapper;

import com.baomidou.mybatisplus.core.mapper.BaseMapper;
import com.zlt.aps.lh.api.domain.entity.LhMachineInfo;
import org.apache.ibatis.annotations.Mapper;
import org.apache.ibatis.annotations.Param;

import java.util.Date;
import java.util.List;

/**
 * 硫化机台信息 Mapper 接口
 *
 * @author aps-lh
 * @date 2026-03-27
 */
@Mapper
public interface LhMachineInfoMapper extends BaseMapper<LhMachineInfo> {

    /**
     * 查询可用硫化机台列表
     * 条件：启用状态、在计划日期可用
     *
     * @param factoryCode   分厂编号
     * @param scheduleDate  排程日期
     * @return 机台列表
     */
    List<LhMachineInfo> selectAvailableMachines(@Param("factoryCode") String factoryCode,
                                                 @Param("scheduleDate") Date scheduleDate);

    /**
     * 根据机台编号查询
     *
     * @param machineCode 机台编号
     * @return 机台信息
     */
    LhMachineInfo selectByMachineCode(@Param("machineCode") String machineCode);
}
