package com.zlt.aps.lh.observer;

/**
 * 排程事件监听器接口
 * 观察者模式 - 定义事件监听器标准
 *
 * @author aps-lh
 * @date 2026-03-27
 */
public interface ScheduleEventListener {

    /**
     * 获取监听器名称
     *
     * @return 监听器名称
     */
    String getName();

    /**
     * 处理事件
     *
     * @param event 排程事件
     */
    void onEvent(ScheduleEvent event);

    /**
     * 判断是否支持处理该类型事件
     *
     * @param eventType 事件类型
     * @return true-支持
     */
    boolean supports(ScheduleEvent.ScheduleEventType eventType);

    /**
     * 获取监听器优先级（数字越小优先级越高）
     *
     * @return 优先级
     */
    default int getPriority() {
        return 100;
    }
}
