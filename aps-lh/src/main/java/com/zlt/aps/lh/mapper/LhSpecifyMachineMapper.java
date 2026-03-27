package com.zlt.aps.lh.mapper;

import com.baomidou.mybatisplus.core.mapper.BaseMapper;
import com.zlt.aps.lh.api.domain.entity.LhSpecifyMachine;
import org.apache.ibatis.annotations.Mapper;
import org.apache.ibatis.annotations.Param;

import java.util.List;

/**
 * 硫化定点机台 Mapper 接口
 *
 * @author aps-lh
 * @date 2026-03-27
 */
@Mapper
public interface LhSpecifyMachineMapper extends BaseMapper<LhSpecifyMachine> {

    /**
     * 根据物料编码查询定点机台
     *
     * @param factoryCode  分厂编号
     * @param materialCode 物料编码
     * @return 定点机台列表
     */
    List<LhSpecifyMachine> selectByMaterialCode(@Param("factoryCode") String factoryCode,
                                                 @Param("materialCode") String materialCode);

    /**
     * 查询指定工厂的所有定点机台
     *
     * @param factoryCode 分厂编号
     * @return 定点机台列表
     */
    List<LhSpecifyMachine> selectByFactoryCode(@Param("factoryCode") String factoryCode);
}
