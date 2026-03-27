package com.zlt.aps.lh.observer;

import lombok.extern.slf4j.Slf4j;
import org.springframework.stereotype.Component;

/**
 * 日志记录事件监听器
 * 监听所有排程事件并记录日志
 *
 * @author aps-lh
 * @date 2026-03-27
 */
@Slf4j
@Component
public class LoggingEventListener implements ScheduleEventListener {

    @Override
    public String getName() {
        return "日志记录监听器";
    }

    @Override
    public void onEvent(ScheduleEvent event) {
        log.info("[排程事件] 类型:{}, 批次号:{}, 消息:{}",
                event.getEventType().getDesc(),
                event.getBatchNo(),
                event.getMessage());
    }

    @Override
    public boolean supports(ScheduleEvent.ScheduleEventType eventType) {
        // 支持所有事件类型
        return true;
    }

    @Override
    public int getPriority() {
        // 日志监听器优先级最低，最后执行
        return Integer.MAX_VALUE;
    }
}
