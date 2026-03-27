package com.zlt.aps.lh.mapper;

import com.baomidou.mybatisplus.core.mapper.BaseMapper;
import com.zlt.aps.mdm.api.domain.entity.MdmLhMachineOnlineInfo;
import org.apache.ibatis.annotations.Mapper;
import org.apache.ibatis.annotations.Param;

import java.util.Date;
import java.util.List;

/**
 * MES硫化在机信息 Mapper 接口
 *
 * @author aps-lh
 * @date 2026-03-27
 */
@Mapper
public interface MdmLhMachineOnlineInfoMapper extends BaseMapper<MdmLhMachineOnlineInfo> {

    /**
     * 查询指定日期的在机信息
     *
     * @param factoryCode  分厂编号
     * @param onlineDate   在机日期
     * @return 在机信息列表
     */
    List<MdmLhMachineOnlineInfo> selectByOnlineDate(@Param("factoryCode") String factoryCode,
                                                     @Param("onlineDate") Date onlineDate);

    /**
     * 查询指定机台的在机信息
     *
     * @param machineCode 机台编号
     * @return 在机信息
     */
    MdmLhMachineOnlineInfo selectByMachineCode(@Param("machineCode") String machineCode);
}
