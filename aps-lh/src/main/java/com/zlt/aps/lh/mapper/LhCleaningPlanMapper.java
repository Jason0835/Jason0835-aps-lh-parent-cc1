package com.zlt.aps.lh.mapper;

import com.baomidou.mybatisplus.core.mapper.BaseMapper;
import com.zlt.aps.lh.api.domain.entity.LhCleaningPlan;
import org.apache.ibatis.annotations.Mapper;
import org.apache.ibatis.annotations.Param;

import java.util.Date;
import java.util.List;

/**
 * 模具清洗计划 Mapper 接口
 *
 * @author aps-lh
 * @date 2026-03-27
 */
@Mapper
public interface LhCleaningPlanMapper extends BaseMapper<LhCleaningPlan> {

    /**
     * 查询指定日期范围的清洗计划
     *
     * @param factoryCode 分厂编号
     * @param startDate   开始日期
     * @param endDate     结束日期
     * @return 清洗计划列表
     */
    List<LhCleaningPlan> selectByDateRange(@Param("factoryCode") String factoryCode,
                                            @Param("startDate") Date startDate,
                                            @Param("endDate") Date endDate);

    /**
     * 查询需要清洗预警的模具
     *
     * @param factoryCode 分厂编号
     * @param warningDays 预警天数
     * @return 清洗计划列表
     */
    List<LhCleaningPlan> selectWarningList(@Param("factoryCode") String factoryCode,
                                            @Param("warningDays") Integer warningDays);
}
