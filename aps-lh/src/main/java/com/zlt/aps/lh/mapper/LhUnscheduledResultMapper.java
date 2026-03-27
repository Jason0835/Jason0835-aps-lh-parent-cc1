package com.zlt.aps.lh.mapper;

import com.baomidou.mybatisplus.core.mapper.BaseMapper;
import com.zlt.aps.lh.api.domain.entity.LhUnscheduledResult;
import org.apache.ibatis.annotations.Mapper;
import org.apache.ibatis.annotations.Param;

import java.util.List;

/**
 * 硫化未排结果 Mapper 接口
 *
 * @author aps-lh
 * @date 2026-03-27
 */
@Mapper
public interface LhUnscheduledResultMapper extends BaseMapper<LhUnscheduledResult> {

    /**
     * 根据批次号查询未排产结果
     *
     * @param batchNo 批次号
     * @return 未排产结果列表
     */
    List<LhUnscheduledResult> selectByBatchNo(@Param("batchNo") String batchNo);

    /**
     * 根据批次号删除未排产结果（逻辑删除）
     *
     * @param batchNo 批次号
     * @return 删除数量
     */
    int deleteByBatchNo(@Param("batchNo") String batchNo);

    /**
     * 批量插入未排产结果
     *
     * @param list 未排产结果列表
     * @return 插入数量
     */
    int insertBatch(@Param("list") List<LhUnscheduledResult> list);
}
