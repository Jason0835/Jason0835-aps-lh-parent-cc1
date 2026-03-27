package com.zlt.aps.lh.factory;

import com.zlt.aps.lh.strategy.balance.IFirstInspectionBalanceStrategy;
import com.zlt.aps.lh.strategy.balance.IMoldChangeBalanceStrategy;
import com.zlt.aps.lh.strategy.capacity.ICapacityCalcStrategy;
import com.zlt.aps.lh.strategy.matching.IMachineMatchStrategy;
import com.zlt.aps.lh.strategy.priority.ISkuPriorityStrategy;
import com.zlt.aps.lh.strategy.production.IScheduleStrategy;
import lombok.extern.slf4j.Slf4j;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Component;

import javax.annotation.PostConstruct;
import java.util.List;
import java.util.Map;
import java.util.concurrent.ConcurrentHashMap;

/**
 * 排程策略工厂
 * 负责管理和创建各种策略对象
 *
 * 使用工厂模式统一管理策略对象的创建与获取，
 * 支持按策略代码获取策略实现，便于策略的扩展和替换。
 *
 * @author aps-lh
 * @date 2026-03-27
 */
@Slf4j
@Component
public class ScheduleStrategyFactory {

    @Autowired
    private List<IScheduleStrategy> scheduleStrategies;

    @Autowired
    private List<IMachineMatchStrategy> machineMatchStrategies;

    @Autowired
    private List<ISkuPriorityStrategy> skuPriorityStrategies;

    @Autowired
    private List<IFirstInspectionBalanceStrategy> firstInspectionBalanceStrategies;

    @Autowired
    private List<IMoldChangeBalanceStrategy> moldChangeBalanceStrategies;

    @Autowired
    private List<ICapacityCalcStrategy> capacityCalcStrategies;

    private final Map<String, IScheduleStrategy> scheduleStrategyMap = new ConcurrentHashMap<>();
    private final Map<String, IMachineMatchStrategy> machineMatchStrategyMap = new ConcurrentHashMap<>();
    private final Map<String, ISkuPriorityStrategy> skuPriorityStrategyMap = new ConcurrentHashMap<>();
    private final Map<String, IFirstInspectionBalanceStrategy> firstInspectionBalanceStrategyMap = new ConcurrentHashMap<>();
    private final Map<String, IMoldChangeBalanceStrategy> moldChangeBalanceStrategyMap = new ConcurrentHashMap<>();
    private final Map<String, ICapacityCalcStrategy> capacityCalcStrategyMap = new ConcurrentHashMap<>();

    /**
     * 初始化策略映射
     */
    @PostConstruct
    public void init() {
        initScheduleStrategies();
        initMachineMatchStrategies();
        initSkuPriorityStrategies();
        initFirstInspectionBalanceStrategies();
        initMoldChangeBalanceStrategies();
        initCapacityCalcStrategies();
        log.info("排程策略工厂初始化完成");
    }

    private void initScheduleStrategies() {
        if (scheduleStrategies != null) {
            for (IScheduleStrategy strategy : scheduleStrategies) {
                scheduleStrategyMap.put(strategy.getStrategyCode(), strategy);
                log.debug("注册排产策略: {} - {}", strategy.getStrategyCode(), strategy.getStrategyName());
            }
        }
    }

    private void initMachineMatchStrategies() {
        if (machineMatchStrategies != null) {
            for (IMachineMatchStrategy strategy : machineMatchStrategies) {
                machineMatchStrategyMap.put(strategy.getStrategyCode(), strategy);
                log.debug("注册机台匹配策略: {} - {}", strategy.getStrategyCode(), strategy.getStrategyName());
            }
        }
    }

    private void initSkuPriorityStrategies() {
        if (skuPriorityStrategies != null) {
            for (ISkuPriorityStrategy strategy : skuPriorityStrategies) {
                skuPriorityStrategyMap.put(strategy.getStrategyCode(), strategy);
                log.debug("注册SKU优先级策略: {} - {}", strategy.getStrategyCode(), strategy.getStrategyName());
            }
        }
    }

    private void initFirstInspectionBalanceStrategies() {
        if (firstInspectionBalanceStrategies != null) {
            for (IFirstInspectionBalanceStrategy strategy : firstInspectionBalanceStrategies) {
                firstInspectionBalanceStrategyMap.put(strategy.getStrategyCode(), strategy);
                log.debug("注册首检均衡策略: {} - {}", strategy.getStrategyCode(), strategy.getStrategyName());
            }
        }
    }

    private void initMoldChangeBalanceStrategies() {
        if (moldChangeBalanceStrategies != null) {
            for (IMoldChangeBalanceStrategy strategy : moldChangeBalanceStrategies) {
                moldChangeBalanceStrategyMap.put(strategy.getStrategyCode(), strategy);
                log.debug("注册换模均衡策略: {} - {}", strategy.getStrategyCode(), strategy.getStrategyName());
            }
        }
    }

    private void initCapacityCalcStrategies() {
        if (capacityCalcStrategies != null) {
            for (ICapacityCalcStrategy strategy : capacityCalcStrategies) {
                capacityCalcStrategyMap.put(strategy.getStrategyCode(), strategy);
                log.debug("注册产能计算策略: {} - {}", strategy.getStrategyCode(), strategy.getStrategyName());
            }
        }
    }

    // ==================== 获取策略方法 ====================

    /**
     * 获取排产策略
     *
     * @param strategyCode 策略代码
     * @return 排产策略
     */
    public IScheduleStrategy getScheduleStrategy(String strategyCode) {
        IScheduleStrategy strategy = scheduleStrategyMap.get(strategyCode);
        if (strategy == null) {
            log.warn("未找到排产策略: {}, 使用默认策略", strategyCode);
            // 返回第一个注册的策略作为默认
            return scheduleStrategies != null && !scheduleStrategies.isEmpty() ? scheduleStrategies.get(0) : null;
        }
        return strategy;
    }

    /**
     * 获取机台匹配策略
     *
     * @param strategyCode 策略代码
     * @return 机台匹配策略
     */
    public IMachineMatchStrategy getMachineMatchStrategy(String strategyCode) {
        IMachineMatchStrategy strategy = machineMatchStrategyMap.get(strategyCode);
        if (strategy == null) {
            return machineMatchStrategies != null && !machineMatchStrategies.isEmpty() ?
                    machineMatchStrategies.get(0) : null;
        }
        return strategy;
    }

    /**
     * 获取SKU优先级策略
     *
     * @param strategyCode 策略代码
     * @return SKU优先级策略
     */
    public ISkuPriorityStrategy getSkuPriorityStrategy(String strategyCode) {
        ISkuPriorityStrategy strategy = skuPriorityStrategyMap.get(strategyCode);
        if (strategy == null) {
            return skuPriorityStrategies != null && !skuPriorityStrategies.isEmpty() ?
                    skuPriorityStrategies.get(0) : null;
        }
        return strategy;
    }

    /**
     * 获取首检均衡策略
     *
     * @param strategyCode 策略代码
     * @return 首检均衡策略
     */
    public IFirstInspectionBalanceStrategy getFirstInspectionBalanceStrategy(String strategyCode) {
        IFirstInspectionBalanceStrategy strategy = firstInspectionBalanceStrategyMap.get(strategyCode);
        if (strategy == null) {
            return firstInspectionBalanceStrategies != null && !firstInspectionBalanceStrategies.isEmpty() ?
                    firstInspectionBalanceStrategies.get(0) : null;
        }
        return strategy;
    }

    /**
     * 获取换模均衡策略
     *
     * @param strategyCode 策略代码
     * @return 换模均衡策略
     */
    public IMoldChangeBalanceStrategy getMoldChangeBalanceStrategy(String strategyCode) {
        IMoldChangeBalanceStrategy strategy = moldChangeBalanceStrategyMap.get(strategyCode);
        if (strategy == null) {
            return moldChangeBalanceStrategies != null && !moldChangeBalanceStrategies.isEmpty() ?
                    moldChangeBalanceStrategies.get(0) : null;
        }
        return strategy;
    }

    /**
     * 获取产能计算策略
     *
     * @param strategyCode 策略代码
     * @return 产能计算策略
     */
    public ICapacityCalcStrategy getCapacityCalcStrategy(String strategyCode) {
        ICapacityCalcStrategy strategy = capacityCalcStrategyMap.get(strategyCode);
        if (strategy == null) {
            return capacityCalcStrategies != null && !capacityCalcStrategies.isEmpty() ?
                    capacityCalcStrategies.get(0) : null;
        }
        return strategy;
    }

    // ==================== 获取默认策略方法 ====================

    /**
     * 获取默认机台匹配策略
     */
    public IMachineMatchStrategy getDefaultMachineMatchStrategy() {
        return getMachineMatchStrategy("DEFAULT_MACHINE_MATCH");
    }

    /**
     * 获取默认SKU优先级策略
     */
    public ISkuPriorityStrategy getDefaultSkuPriorityStrategy() {
        return getSkuPriorityStrategy("DEFAULT_SKU_PRIORITY");
    }

    /**
     * 获取默认首检均衡策略
     */
    public IFirstInspectionBalanceStrategy getDefaultFirstInspectionBalanceStrategy() {
        return getFirstInspectionBalanceStrategy("DEFAULT_FIRST_INSPECTION_BALANCE");
    }

    /**
     * 获取默认换模均衡策略
     */
    public IMoldChangeBalanceStrategy getDefaultMoldChangeBalanceStrategy() {
        return getMoldChangeBalanceStrategy("DEFAULT_MOLD_CHANGE_BALANCE");
    }

    /**
     * 获取默认产能计算策略
     */
    public ICapacityCalcStrategy getDefaultCapacityCalcStrategy() {
        return getCapacityCalcStrategy("DEFAULT_CAPACITY_CALC");
    }

    /**
     * 获取续作排产策略
     */
    public IScheduleStrategy getContinuousScheduleStrategy() {
        return getScheduleStrategy("CONTINUOUS_SCHEDULE");
    }

    /**
     * 获取新增排产策略
     */
    public IScheduleStrategy getNewScheduleStrategy() {
        return getScheduleStrategy("NEW_SCHEDULE");
    }
}
