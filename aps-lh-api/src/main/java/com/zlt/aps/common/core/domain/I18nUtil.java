package com.zlt.aps.common.core.domain;


import org.springframework.context.MessageSource;
import org.springframework.context.i18n.LocaleContextHolder;
import org.springframework.stereotype.Component;

/**
 * 国际化工具类
 *
 * @author ruoyi
 */
@Component
public class I18nUtil {

    private static MessageSource messageSource;

    /**
     * 注入 MessageSource
     */
    public I18nUtil(MessageSource messageSource) {
        I18nUtil.messageSource = messageSource;
    }

    /**
     * 获取国际化消息
     *
     * @param key 消息key
     * @return 国际化消息内容
     */
    public static String getMessage(String key) {
        return messageSource.getMessage(key, null, LocaleContextHolder.getLocale());
    }

    /**
     * 获取国际化消息（带参数）
     *
     * @param key 消息key
     * @param args 参数
     * @return 国际化消息内容
     */
    public static String getMessage(String key, Object... args) {
        return messageSource.getMessage(key, args, LocaleContextHolder.getLocale());
    }

    /**
     * 获取国际化消息（带默认值）
     */
    public static String getMessage(String key, String defaultMessage) {
        return messageSource.getMessage(key, null, defaultMessage, LocaleContextHolder.getLocale());
    }
}