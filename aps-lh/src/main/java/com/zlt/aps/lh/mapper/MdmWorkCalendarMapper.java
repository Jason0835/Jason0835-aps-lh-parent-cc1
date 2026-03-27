package com.zlt.aps.lh.mapper;

import com.baomidou.mybatisplus.core.mapper.BaseMapper;
import com.zlt.aps.mdm.api.domain.entity.MdmWorkCalendar;
import org.apache.ibatis.annotations.Mapper;
import org.apache.ibatis.annotations.Param;

import java.util.Date;
import java.util.List;

/**
 * 工作日历 Mapper 接口
 *
 * @author aps-lh
 * @date 2026-03-27
 */
@Mapper
public interface MdmWorkCalendarMapper extends BaseMapper<MdmWorkCalendar> {

    /**
     * 查询指定日期范围的工作日历
     *
     * @param factoryCode 分厂编号
     * @param startDate   开始日期
     * @param endDate     结束日期
     * @return 工作日历列表
     */
    List<MdmWorkCalendar> selectByDateRange(@Param("factoryCode") String factoryCode,
                                             @Param("startDate") Date startDate,
                                             @Param("endDate") Date endDate);

    /**
     * 查询指定日期的工作日历
     *
     * @param factoryCode 分厂编号
     * @param workDate    工作日期
     * @return 工作日历信息
     */
    MdmWorkCalendar selectByWorkDate(@Param("factoryCode") String factoryCode,
                                      @Param("workDate") Date workDate);
}
