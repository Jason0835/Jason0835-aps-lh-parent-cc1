package com.zlt.aps.lh.mapper;

import com.baomidou.mybatisplus.core.mapper.BaseMapper;
import com.zlt.aps.mdm.api.domain.entity.MdmMaterialInfo;
import org.apache.ibatis.annotations.Mapper;
import org.apache.ibatis.annotations.Param;

import java.util.List;

/**
 * 物料信息 Mapper 接口
 *
 * @author aps-lh
 * @date 2026-03-27
 */
@Mapper
public interface MdmMaterialInfoMapper extends BaseMapper<MdmMaterialInfo> {

    /**
     * 根据物料编码查询物料信息
     *
     * @param factoryCode  分厂编号
     * @param materialCode 物料编码
     * @return 物料信息
     */
    MdmMaterialInfo selectByMaterialCode(@Param("factoryCode") String factoryCode,
                                          @Param("materialCode") String materialCode);

    /**
     * 查询指定工厂的所有物料信息
     *
     * @param factoryCode 分厂编号
     * @return 物料信息列表
     */
    List<MdmMaterialInfo> selectByFactoryCode(@Param("factoryCode") String factoryCode);

    /**
     * 批量查询物料信息
     *
     * @param factoryCode   分厂编号
     * @param materialCodes 物料编码列表
     * @return 物料信息列表
     */
    List<MdmMaterialInfo> selectByMaterialCodes(@Param("factoryCode") String factoryCode,
                                                 @Param("materialCodes") List<String> materialCodes);
}
