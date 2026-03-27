package com.zlt.aps.lh.mapper;

import com.baomidou.mybatisplus.core.mapper.BaseMapper;
import com.zlt.aps.mdm.api.domain.entity.MdmSkuMouldRel;
import org.apache.ibatis.annotations.Mapper;
import org.apache.ibatis.annotations.Param;

import java.util.List;

/**
 * SKU与模具关系 Mapper 接口
 *
 * @author aps-lh
 * @date 2026-03-27
 */
@Mapper
public interface MdmSkuMouldRelMapper extends BaseMapper<MdmSkuMouldRel> {

    /**
     * 根据物料编码查询模具关系
     *
     * @param factoryCode  分厂编号
     * @param materialCode 物料编码
     * @return 模具关系列表
     */
    List<MdmSkuMouldRel> selectByMaterialCode(@Param("factoryCode") String factoryCode,
                                               @Param("materialCode") String materialCode);

    /**
     * 查询指定工厂的所有SKU模具关系
     *
     * @param factoryCode 分厂编号
     * @return SKU模具关系列表
     */
    List<MdmSkuMouldRel> selectByFactoryCode(@Param("factoryCode") String factoryCode);

    /**
     * 根据模具号查询关联的SKU
     *
     * @param factoryCode 分厂编号
     * @param mouldCode   模具号
     * @return SKU模具关系列表
     */
    List<MdmSkuMouldRel> selectByMouldCode(@Param("factoryCode") String factoryCode,
                                            @Param("mouldCode") String mouldCode);
}
