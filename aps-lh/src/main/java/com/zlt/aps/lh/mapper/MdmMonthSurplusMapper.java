package com.zlt.aps.lh.mapper;

import com.baomidou.mybatisplus.core.mapper.BaseMapper;
import com.zlt.aps.mdm.api.domain.entity.MdmMonthSurplus;
import org.apache.ibatis.annotations.Mapper;
import org.apache.ibatis.annotations.Param;

import java.util.List;

/**
 * 月底计划余量 Mapper 接口
 *
 * @author aps-lh
 * @date 2026-03-27
 */
@Mapper
public interface MdmMonthSurplusMapper extends BaseMapper<MdmMonthSurplus> {

    /**
     * 查询指定年月的月底计划余量
     *
     * @param factoryCode 分厂编号
     * @param year        年份
     * @param month       月份
     * @return 月底计划余量列表
     */
    List<MdmMonthSurplus> selectByYearMonth(@Param("factoryCode") String factoryCode,
                                             @Param("year") Integer year,
                                             @Param("month") Integer month);

    /**
     * 根据需求版本查询月底计划余量
     *
     * @param factoryCode     分厂编号
     * @param requireVersion  需求版本号
     * @return 月底计划余量列表
     */
    List<MdmMonthSurplus> selectByRequireVersion(@Param("factoryCode") String factoryCode,
                                                  @Param("requireVersion") String requireVersion);
}
