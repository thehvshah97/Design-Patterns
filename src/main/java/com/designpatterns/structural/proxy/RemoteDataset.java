package com.designpatterns.structural.proxy;

import java.util.List;
import java.util.concurrent.atomic.AtomicInteger;

/**
 * RealSubject simulating an expensive remote or disk dataset load.
 */
public final class RemoteDataset implements Dataset {

    private final String name;
    private final AtomicInteger loadCount = new AtomicInteger(0);

    public RemoteDataset(String name) {
        this.name = name;
    }

    @Override
    public List<Double> load() {
        loadCount.incrementAndGet();
        return List.of(12.5, 18.0, 24.5, 31.0);
    }

    public String getName() {
        return name;
    }

    public int getLoadCount() {
        return loadCount.get();
    }
}
