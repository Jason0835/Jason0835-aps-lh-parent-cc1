package com.zlt.aps.lh.observer;

import lombok.extern.slf4j.Slf4j;
import org.springframework.stereotype.Component;

/**
 * MES通知事件监听器
 * 排程完成后通知MES系统
 *
 * @author aps-lh
 * @date 2026-03-27
 */
@Slf4j
@Component
public class MesNotifyListener implements ScheduleEventListener {

    @Override
    public String getName() {
        return "MES通知监听器";
    }

    @Override
    public void onEvent(ScheduleEvent event) {
        if (event.getEventType() == ScheduleEvent.ScheduleEventType.SCHEDULE_COMPLETE) {
            log.info("[MES通知] 排程完成，准备下发到MES, 批次号: {}", event.getBatchNo());
            // TODO: 调用MES接口下发排程结果
        } else if (event.getEventType() == ScheduleEvent.ScheduleEventType.SCHEDULE_RELEASED) {
            log.info("[MES通知] 排程发布完成, 批次号: {}", event.getBatchNo());
        }
    }

    @Override
    public boolean supports(ScheduleEvent.ScheduleEventType eventType) {
        return eventType == ScheduleEvent.ScheduleEventType.SCHEDULE_COMPLETE
                || eventType == ScheduleEvent.ScheduleEventType.SCHEDULE_RELEASED;
    }

    @Override
    public int getPriority() {
        return 10;
    }
}
