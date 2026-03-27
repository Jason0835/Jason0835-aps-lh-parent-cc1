package com.zlt.aps.lh.strategy.matching;

import com.zlt.aps.lh.api.dto.ScheduleContext;
import lombok.extern.slf4j.Slf4j;
import org.springframework.stereotype.Component;

import java.util.ArrayList;
import java.util.List;

/**
 * 默认机台匹配策略实现
 *
 * 匹配规则优先级：
 * 1. 收尾时间±20分钟
 * 2. 相同规格优先
 * 3. 相同英寸优先
 * 4. 相近英寸优先
 * 5. 胶囊共用性好的优先
 * 6. 胎胚共用多的优先
 *
 * @author aps-lh
 * @date 2026-03-27
 */
@Slf4j
@Component
public class DefaultMachineMatchStrategy implements IMachineMatchStrategy {

    @Override
    public String getStrategyCode() {
        return "DEFAULT_MACHINE_MATCH";
    }

    @Override
    public String getStrategyName() {
        return "默认机台匹配策略";
    }

    @Override
    public List<String> matchAvailableMachines(String skuCode, ScheduleContext context) {
        List<String> candidates = new ArrayList<>();

        // TODO: 实现匹配逻辑
        // 1. 获取SKU对应的模具信息
        // 2. 获取模具对应的可用机台列表
        // 3. 按照优先级规则排序：
        //    - 收尾时间±20分钟
        //    - 相同规格优先
        //    - 相同英寸优先
        //    - 相近英寸优先
        //    - 胶囊共用性好的优先
        //    - 胎胚共用多的优先

        return candidates;
    }

    @Override
    public String selectBestMachine(List<String> candidateMachines, ScheduleContext context) {
        if (candidateMachines == null || candidateMachines.isEmpty()) {
            return null;
        }

        // 按优先级排序后返回第一个
        // TODO: 实现排序逻辑
        return candidateMachines.get(0);
    }

    @Override
    public boolean isMachineAvailable(String machineCode, ScheduleContext context) {
        // TODO: 检查机台状态
        // 1. 机台是否在启用列表中
        // 2. 机台是否处于非维修/非保养状态
        // 3. 机台是否有设备停机计划冲突
        return true;
    }
}
