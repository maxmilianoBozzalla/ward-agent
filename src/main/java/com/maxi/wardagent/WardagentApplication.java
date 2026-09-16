package com.maxi.wardagent;

import com.maxi.wardagent.collector.CpuCollector;
import com.maxi.wardagent.collector.DiskCollector;
import com.maxi.wardagent.collector.MemoryCollector;
import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;

import java.util.concurrent.TimeUnit;

@SpringBootApplication
public class WardagentApplication {

    public static void main(String[] args) {
        SpringApplication.run(WardagentApplication.class, args);

        DiskCollector diskCollector = new DiskCollector();
        System.out.println("Disk usage: " + diskCollector.collect().getDiskMetric());


        MemoryCollector memoryCollector = new MemoryCollector();
        System.out.println("Memory usage: " + memoryCollector.collect().getMemoryUsage());

        /*CpuCollector cpuCollector = new CpuCollector();

        System.out.println(cpuCollector.collect());
        int i = 0;
        while(i < 10) {
            try {
                // Pausa por 5 segundos
                TimeUnit.SECONDS.sleep(5);
            } catch (InterruptedException e) {
                e.printStackTrace();
            }
            System.out.println(cpuCollector.collect());
            i++;
        }
        System.out.println(cpuCollector.collect());
        i++;*/
    }

}
