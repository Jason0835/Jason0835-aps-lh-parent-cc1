package com.zlt.aps.lh.mapper;

import com.baomidou.mybatisplus.core.mapper.BaseMapper;
import com.zlt.aps.mdm.api.domain.entity.MdmSkuLhCapacity;
import org.apache.ibatis.annotations.Mapper;
import org.apache.ibatis.annotations.Param;

import java.util.List;

/**
 * SKU日硫化产能 Mapper 接口
 *
 * @author aps-lh
 * @date 2026-03-27
 */
@Mapper
public interface MdmSkuLhCapacityMapper extends BaseMapper<MdmSkuLhCapacity> {

    /**
     * 根据工厂和物料编码查询产能
     *
     * @param factoryCode  分厂编号
     * @param materialCode 物料编码
     * @return 产能信息
     */
    MdmSkuLhCapacity selectByMaterialCode(@Param("factoryCode") String factoryCode,
                                           @Param("materialCode") String materialCode);

    /**
     * 查询指定工厂的所有SKU产能
     *
     * @param factoryCode 分厂编号
     * @return SKU产能列表
     */
    List<MdmSkuLhCapacity> selectByFactoryCode(@Param("factoryCode") String factoryCode);

    /**
     * 批量查询SKU产能
     *
     * @param factoryCode   分厂编号
     * @param materialCodes 物料编码列表
     * @return SKU产能列表
     */
    List<MdmSkuLhCapacity> selectByMaterialCodes(@Param("factoryCode") String factoryCode,
                                                  @Param("materialCodes") List<String> materialCodes);
}
