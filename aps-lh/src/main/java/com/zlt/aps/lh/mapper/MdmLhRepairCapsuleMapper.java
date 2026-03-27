package com.zlt.aps.lh.mapper;

import com.baomidou.mybatisplus.core.mapper.BaseMapper;
import com.zlt.aps.mdm.api.domain.entity.MdmLhRepairCapsule;
import org.apache.ibatis.annotations.Mapper;
import org.apache.ibatis.annotations.Param;

import java.util.List;

/**
 * 硫化机胶囊已使用次数 Mapper 接口
 *
 * @author aps-lh
 * @date 2026-03-27
 */
@Mapper
public interface MdmLhRepairCapsuleMapper extends BaseMapper<MdmLhRepairCapsule> {

    /**
     * 查询指定机台的胶囊使用次数
     *
     * @param machineCode 机台编号
     * @return 胶囊使用次数信息
     */
    MdmLhRepairCapsule selectByMachineCode(@Param("machineCode") String machineCode);

    /**
     * 查询所有机台的胶囊使用次数
     *
     * @param factoryCode 分厂编号
     * @return 胶囊使用次数列表
     */
    List<MdmLhRepairCapsule> selectByFactoryCode(@Param("factoryCode") String factoryCode);

    /**
     * 查询需要预警的胶囊（使用次数接近上限）
     *
     * @param factoryCode   分厂编号
     * @param warningTimes  预警次数阈值
     * @return 胶囊使用次数列表
     */
    List<MdmLhRepairCapsule> selectWarningList(@Param("factoryCode") String factoryCode,
                                                @Param("warningTimes") Integer warningTimes);
}
