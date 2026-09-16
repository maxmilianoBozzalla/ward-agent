package com.maxi.wardagent.collector;

import com.maxi.wardagent.metric.MemoryMetric;
import oshi.SystemInfo;
import oshi.hardware.GlobalMemory;
import oshi.hardware.HardwareAbstractionLayer;

import java.math.BigDecimal;
import java.math.RoundingMode;


public class MemoryCollector implements MetricCollector<MemoryMetric>{
    @Override
    public MemoryMetric collect() {

        SystemInfo systemInfo = new SystemInfo();
        HardwareAbstractionLayer hardware = systemInfo.getHardware();
        GlobalMemory globalMemory = hardware.getMemory();

        double totalMemoryBytes = globalMemory.getTotal();
        double availableMemoryBytes = globalMemory.getAvailable();
        double usedMemoryBytes = totalMemoryBytes - availableMemoryBytes;
        BigDecimal memoryUsagePercentage =
                BigDecimal.valueOf(usedMemoryBytes / totalMemoryBytes * 100).setScale(2, RoundingMode.HALF_UP);

        return MemoryMetric.builder()
                .memoryUsage(memoryUsagePercentage).build();
    }
}
