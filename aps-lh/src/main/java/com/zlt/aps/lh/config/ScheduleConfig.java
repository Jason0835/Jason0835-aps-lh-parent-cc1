package com.zlt.aps.lh.config;

import org.springframework.context.annotation.ComponentScan;
import org.springframework.context.annotation.Configuration;

/**
 * 硫化排程配置类
 *
 * @author aps-lh
 * @date 2026-03-27
 */
@Configuration
@ComponentScan(basePackages = {
        "com.zlt.aps.lh.service",
        "com.zlt.aps.lh.engine",
        "com.zlt.aps.lh.strategy",
        "com.zlt.aps.lh.factory",
        "com.zlt.aps.lh.chain",
        "com.zlt.aps.lh.observer",
        "com.zlt.aps.lh.decorator",
        "com.zlt.aps.lh.handler"
})
public class ScheduleConfig {

}
