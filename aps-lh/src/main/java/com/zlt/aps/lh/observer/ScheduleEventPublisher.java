package com.zlt.aps.lh.observer;

import lombok.extern.slf4j.Slf4j;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Component;

import javax.annotation.PostConstruct;
import java.util.Comparator;
import java.util.List;
import java.util.stream.Collectors;

/**
 * 排程事件发布器
 * 观察者模式 - 管理监听器并发布事件
 *
 * @author aps-lh
 * @date 2026-03-27
 */
@Slf4j
@Component
public class ScheduleEventPublisher {

    @Autowired
    private List<ScheduleEventListener> listeners;

    private List<ScheduleEventListener> sortedListeners;

    @PostConstruct
    public void init() {
        // 按优先级排序
        sortedListeners = listeners.stream()
                .sorted(Comparator.comparingInt(ScheduleEventListener::getPriority))
                .collect(Collectors.toList());

        log.info("排程事件发布器初始化完成，注册监听器数量: {}", sortedListeners.size());
        for (ScheduleEventListener listener : sortedListeners) {
            log.debug("注册监听器: {}, 优先级: {}", listener.getName(), listener.getPriority());
        }
    }

    /**
     * 发布事件
     *
     * @param event 排程事件
     */
    public void publishEvent(ScheduleEvent event) {
        log.debug("发布事件: {}", event.getEventType().getDesc());

        for (ScheduleEventListener listener : sortedListeners) {
            if (listener.supports(event.getEventType())) {
                try {
                    listener.onEvent(event);
                } catch (Exception e) {
                    log.error("监听器[{}]处理事件异常", listener.getName(), e);
                }
            }
        }
    }

    /**
     * 发布排程开始事件
     *
     * @param batchNo 批次号
     * @param message  消息
     */
    public void publishScheduleStart(String batchNo, String message) {
        ScheduleEvent event = new ScheduleEvent(
                ScheduleEvent.ScheduleEventType.SCHEDULE_START,
                batchNo,
                null,
                message
        );
        publishEvent(event);
    }

    /**
     * 发布步骤开始事件
     *
     * @param batchNo   批次号
     * @param stepCode  步骤代码
     * @param stepName  步骤名称
     */
    public void publishStepStart(String batchNo, String stepCode, String stepName) {
        ScheduleEvent event = new ScheduleEvent(
                ScheduleEvent.ScheduleEventType.STEP_START,
                batchNo,
                stepCode,
                "开始执行步骤: " + stepName
        );
        publishEvent(event);
    }

    /**
     * 发布步骤完成事件
     *
     * @param batchNo   批次号
     * @param stepCode  步骤代码
     * @param stepName  步骤名称
     * @param success   是否成功
     */
    public void publishStepComplete(String batchNo, String stepCode, String stepName, boolean success) {
        ScheduleEvent event = new ScheduleEvent(
                ScheduleEvent.ScheduleEventType.STEP_COMPLETE,
                batchNo,
                stepCode,
                "步骤执行完成: " + stepName + ", 结果: " + (success ? "成功" : "失败")
        );
        publishEvent(event);
    }

    /**
     * 发布排程完成事件
     *
     * @param batchNo 批次号
     * @param message 消息
     */
    public void publishScheduleComplete(String batchNo, String message) {
        ScheduleEvent event = new ScheduleEvent(
                ScheduleEvent.ScheduleEventType.SCHEDULE_COMPLETE,
                batchNo,
                null,
                message
        );
        publishEvent(event);
    }

    /**
     * 发布排程失败事件
     *
     * @param batchNo 批次号
     * @param message 消息
     */
    public void publishScheduleFailed(String batchNo, String message) {
        ScheduleEvent event = new ScheduleEvent(
                ScheduleEvent.ScheduleEventType.SCHEDULE_FAILED,
                batchNo,
                null,
                message
        );
        publishEvent(event);
    }
}
