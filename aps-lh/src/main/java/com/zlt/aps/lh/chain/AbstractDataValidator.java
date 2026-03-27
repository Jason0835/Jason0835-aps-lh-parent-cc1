package com.zlt.aps.lh.chain;

import com.zlt.aps.lh.api.dto.ScheduleContext;
import lombok.extern.slf4j.Slf4j;

/**
 * 数据校验器抽象类
 * 责任链模式 - 用于构建数据校验链
 *
 * @author aps-lh
 * @date 2026-03-27
 */
@Slf4j
public abstract class AbstractDataValidator {

    /**
     * 下一个校验器
     */
    protected AbstractDataValidator next;

    /**
     * 获取校验器名称
     *
     * @return 校验器名称
     */
    public abstract String getName();

    /**
     * 执行校验逻辑
     *
     * @param context 排程上下文
     * @return true-校验通过
     */
    protected abstract boolean doValidate(ScheduleContext context);

    /**
     * 设置下一个校验器
     *
     * @param next 下一个校验器
     * @return 下一个校验器
     */
    public AbstractDataValidator setNext(AbstractDataValidator next) {
        this.next = next;
        return next;
    }

    /**
     * 执行校验（责任链入口）
     *
     * @param context 排程上下文
     * @return true-校验通过
     */
    public boolean validate(ScheduleContext context) {
        log.debug("执行校验器: {}", getName());

        boolean passed = doValidate(context);
        if (!passed) {
            log.warn("校验器 {} 校验失败", getName());
            return false;
        }

        // 传递给下一个校验器
        if (next != null) {
            return next.validate(context);
        }

        return true;
    }

    /**
     * 记录校验错误
     *
     * @param context   排程上下文
     * @param errorMsg  错误信息
     */
    protected void recordError(ScheduleContext context, String errorMsg) {
        log.error("[校验器-{}] {}", getName(), errorMsg);
        context.addError("[" + getName() + "] " + errorMsg);
    }

    /**
     * 记录校验警告
     *
     * @param context   排程上下文
     * @param warnMsg   警告信息
     */
    protected void recordWarning(ScheduleContext context, String warnMsg) {
        log.warn("[校验器-{}] {}", getName(), warnMsg);
        context.addWarning("[" + getName() + "] " + warnMsg);
    }
}
