package com.zlt.aps.lh.observer;

import lombok.Getter;

import java.util.Date;

/**
 * 排程事件
 * 用于观察者模式中的事件传递
 *
 * @author aps-lh
 * @date 2026-03-27
 */
@Getter
public class ScheduleEvent {

    /**
     * 事件类型
     */
    private final ScheduleEventType eventType;

    /**
     * 批次号
     */
    private final String batchNo;

    /**
     * 事件时间
     */
    private final Date eventTime;

    /**
     * 事件数据
     */
    private final Object data;

    /**
     * 事件消息
     */
    private final String message;

    public ScheduleEvent(ScheduleEventType eventType, String batchNo, Object data, String message) {
        this.eventType = eventType;
        this.batchNo = batchNo;
        this.data = data;
        this.message = message;
        this.eventTime = new Date();
    }

    /**
     * 排程事件类型枚举
     */
    public enum ScheduleEventType {
        /**
         * 排程开始
         */
        SCHEDULE_START("SCHEDULE_START", "排程开始"),

        /**
         * 步骤开始
         */
        STEP_START("STEP_START", "步骤开始"),

        /**
         * 步骤完成
         */
        STEP_COMPLETE("STEP_COMPLETE", "步骤完成"),

        /**
         * 排程完成
         */
        SCHEDULE_COMPLETE("SCHEDULE_COMPLETE", "排程完成"),

        /**
         * 排程失败
         */
        SCHEDULE_FAILED("SCHEDULE_FAILED", "排程失败"),

        /**
         * 排程发布
         */
        SCHEDULE_RELEASED("SCHEDULE_RELEASED", "排程发布"),

        /**
         * 计划调整
         */
        PLAN_ADJUSTED("PLAN_ADJUSTED", "计划调整");

        private final String code;
        private final String desc;

        ScheduleEventType(String code, String desc) {
            this.code = code;
            this.desc = desc;
        }

        public String getCode() {
            return code;
        }

        public String getDesc() {
            return desc;
        }
    }
}
