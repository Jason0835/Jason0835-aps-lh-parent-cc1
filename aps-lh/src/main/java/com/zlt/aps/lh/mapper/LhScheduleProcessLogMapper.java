package com.zlt.aps.lh.mapper;

import com.baomidou.mybatisplus.core.mapper.BaseMapper;
import com.zlt.aps.lh.api.domain.entity.LhScheduleProcessLog;
import org.apache.ibatis.annotations.Mapper;
import org.apache.ibatis.annotations.Param;

import java.util.List;

/**
 * 硫化排程日志 Mapper 接口
 *
 * @author aps-lh
 * @date 2026-03-27
 */
@Mapper
public interface LhScheduleProcessLogMapper extends BaseMapper<LhScheduleProcessLog> {

    /**
     * 根据批次号查询日志
     *
     * @param batchNo 批次号
     * @return 日志列表
     */
    List<LhScheduleProcessLog> selectByBatchNo(@Param("batchNo") String batchNo);

    /**
     * 根据批次号删除日志
     *
     * @param batchNo 批次号
     * @return 删除数量
     */
    int deleteByBatchNo(@Param("batchNo") String batchNo);

    /**
     * 批量插入日志
     *
     * @param list 日志列表
     * @return 插入数量
     */
    int insertBatch(@Param("list") List<LhScheduleProcessLog> list);
}
