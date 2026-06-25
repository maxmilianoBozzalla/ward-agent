package com.maxi.wardagent.metric;

import lombok.*;

import java.math.BigDecimal;

@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
@Builder
public class MemoryMetric {
    private BigDecimal memoryUsage;
}
