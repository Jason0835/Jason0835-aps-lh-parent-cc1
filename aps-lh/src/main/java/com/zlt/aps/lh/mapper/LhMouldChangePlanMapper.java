package com.zlt.aps.lh.mapper;

import com.baomidou.mybatisplus.core.mapper.BaseMapper;
import com.zlt.aps.lh.api.domain.entity.LhMouldChangePlan;
import org.apache.ibatis.annotations.Mapper;
import org.apache.ibatis.annotations.Param;

import java.util.Date;
import java.util.List;

/**
 * 模具交替计划 Mapper 接口
 *
 * @author aps-lh
 * @date 2026-03-27
 */
@Mapper
public interface LhMouldChangePlanMapper extends BaseMapper<LhMouldChangePlan> {

    /**
     * 根据计划日期查询模具交替计划
     *
     * @param factoryCode 分厂编号
     * @param planDate    计划日期
     * @return 模具交替计划列表
     */
    List<LhMouldChangePlan> selectByPlanDate(@Param("factoryCode") String factoryCode,
                                              @Param("planDate") Date planDate);

    /**
     * 根据批次号查询模具交替计划
     *
     * @param batchNo 批次号
     * @return 模具交替计划列表
     */
    List<LhMouldChangePlan> selectByBatchNo(@Param("batchNo") String batchNo);

    /**
     * 批量插入模具交替计划
     *
     * @param list 模具交替计划列表
     * @return 插入数量
     */
    int insertBatch(@Param("list") List<LhMouldChangePlan> list);
}
