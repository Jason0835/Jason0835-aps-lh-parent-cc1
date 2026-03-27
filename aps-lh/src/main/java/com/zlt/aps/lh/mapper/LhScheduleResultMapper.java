package com.zlt.aps.lh.mapper;

import com.baomidou.mybatisplus.core.mapper.BaseMapper;
import com.zlt.aps.lh.api.domain.entity.LhScheduleResult;
import org.apache.ibatis.annotations.Mapper;
import org.apache.ibatis.annotations.Param;

import java.util.Date;
import java.util.List;

/**
 * 硫化排程结果 Mapper 接口
 *
 * @author aps-lh
 * @date 2026-03-27
 */
@Mapper
public interface LhScheduleResultMapper extends BaseMapper<LhScheduleResult> {

    /**
     * 根据排程日期查询排程结果
     *
     * @param factoryCode   分厂编号
     * @param scheduleDate  排程日期
     * @return 排程结果列表
     */
    List<LhScheduleResult> selectByScheduleDate(@Param("factoryCode") String factoryCode,
                                                 @Param("scheduleDate") Date scheduleDate);

    /**
     * 根据批次号查询排程结果
     *
     * @param batchNo 批次号
     * @return 排程结果列表
     */
    List<LhScheduleResult> selectByBatchNo(@Param("batchNo") String batchNo);

    /**
     * 根据批次号删除排程结果（逻辑删除）
     *
     * @param batchNo 批次号
     * @return 删除数量
     */
    int deleteByBatchNo(@Param("batchNo") String batchNo);

    /**
     * 批量插入排程结果
     *
     * @param list 排程结果列表
     * @return 插入数量
     */
    int insertBatch(@Param("list") List<LhScheduleResult> list);
}
