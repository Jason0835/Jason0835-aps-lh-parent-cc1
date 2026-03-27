package com.zlt.aps.lh.mapper;

import com.baomidou.mybatisplus.core.mapper.BaseMapper;
import com.zlt.aps.lh.api.domain.entity.LhParams;
import org.apache.ibatis.annotations.Mapper;
import org.apache.ibatis.annotations.Param;

import java.util.List;

/**
 * 硫化参数 Mapper 接口
 *
 * @author aps-lh
 * @date 2026-03-27
 */
@Mapper
public interface LhParamsMapper extends BaseMapper<LhParams> {

    /**
     * 根据分厂编号查询参数列表
     *
     * @param factoryCode 分厂编号
     * @return 参数列表
     */
    List<LhParams> selectByFactoryCode(@Param("factoryCode") String factoryCode);
}
