package com.maxi.wardagent.collector;

public interface MetricCollector<T> {

    T collect() throws InterruptedException;
}
