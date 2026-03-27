package com.zlt.aps.lh.mapper;

import com.baomidou.mybatisplus.core.mapper.BaseMapper;
import com.zlt.aps.mp.api.domain.entity.FactoryMonthPlanProductionFinalResult;
import org.apache.ibatis.annotations.Mapper;
import org.apache.ibatis.annotations.Param;

import java.util.List;

/**
 * 月生产计划 Mapper 接口
 *
 * @author aps-lh
 * @date 2026-03-27
 */
@Mapper
public interface FactoryMonthPlanProductionFinalResultMapper extends BaseMapper<FactoryMonthPlanProductionFinalResult> {

    /**
     * 查询月生产计划（按版本和工厂）
     *
     * @param factoryCode        分厂编号
     * @param monthPlanVersion   月计划需求版本
     * @param productionVersion  月计划排产版本
     * @return 月生产计划列表
     */
    List<FactoryMonthPlanProductionFinalResult> selectByVersion(@Param("factoryCode") String factoryCode,
                                                                 @Param("monthPlanVersion") String monthPlanVersion,
                                                                 @Param("productionVersion") String productionVersion);

    /**
     * 查询指定年月的月生产计划
     *
     * @param factoryCode 分厂编号
     * @param yearMonth   年月（YYYYMM）
     * @return 月生产计划列表
     */
    List<FactoryMonthPlanProductionFinalResult> selectByYearMonth(@Param("factoryCode") String factoryCode,
                                                                   @Param("yearMonth") Integer yearMonth);
}
