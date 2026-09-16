package com.maxi.wardagent.collector;

import java.io.IOException;
import java.math.BigDecimal;
import java.math.RoundingMode;
import java.nio.file.FileStore;
import java.nio.file.Files;
import java.nio.file.Path;


import com.maxi.wardagent.metric.DiskMetric;

public class DiskCollector implements MetricCollector<DiskMetric> {
    @Override
    public DiskMetric collect() {

      Path path = Path.of("/");
      try {
          FileStore fileStore = Files.getFileStore(path);
          double totalSpace = fileStore.getTotalSpace();
          double usableSpace = fileStore.getUsableSpace();
          double usedSpace = totalSpace - usableSpace;
          BigDecimal diskUsage =
                  BigDecimal.valueOf(usedSpace / totalSpace * 100).setScale(2,RoundingMode.HALF_UP);


          return DiskMetric.builder()
                  .DiskMetric(diskUsage)
                  .build();

      } catch (IOException e) {
          throw new RuntimeException(e);
      }

    }
}
