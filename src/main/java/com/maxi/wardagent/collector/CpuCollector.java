package com.maxi.wardagent.collector;

import com.maxi.wardagent.metric.CpuMetric;
import oshi.SystemInfo;
import oshi.hardware.CentralProcessor;
import oshi.hardware.HardwareAbstractionLayer;

import java.math.BigDecimal;
import java.math.RoundingMode;


public class CpuCollector implements MetricCollector<CpuMetric> {

    private long[] previousTicks;

    @Override
    public CpuMetric collect() {

        SystemInfo systemInfo = new SystemInfo();
        HardwareAbstractionLayer hardware = systemInfo.getHardware();
        CentralProcessor processor = hardware.getProcessor();

        long[] currentTicks = processor.getSystemCpuLoadTicks();

        if (previousTicks == null) {
            previousTicks = currentTicks;

            return CpuMetric.builder()
                    .cpuUsage(BigDecimal.ZERO)
                    .build();
        }

        long totalTicks = 0;

        for (int i = 0; i < currentTicks.length; i++) {
            totalTicks += currentTicks[i] - previousTicks[i];
        }

        long idleTicks = currentTicks[CentralProcessor.TickType.IDLE.getIndex()]
                - previousTicks[CentralProcessor.TickType.IDLE.getIndex()];

        double cpuUsage = (double) (totalTicks - idleTicks) / totalTicks * 100;

        previousTicks = currentTicks;

        return CpuMetric.builder()
                .cpuUsage(BigDecimal.valueOf(cpuUsage)
                        .setScale(2, RoundingMode.HALF_UP))
                .build();
    }
}
