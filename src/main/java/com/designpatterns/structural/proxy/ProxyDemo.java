package com.designpatterns.structural.proxy;

import com.designpatterns.PatternCategory;
import com.designpatterns.PatternDemo;
import java.util.List;

public final class ProxyDemo implements PatternDemo {

    @Override
    public String name() {
        return "proxy";
    }

    @Override
    public PatternCategory category() {
        return PatternCategory.STRUCTURAL;
    }

    @Override
    public String summary() {
        return "Defers expensive dataset loading and caches results via LazyDatasetProxy.";
    }

    @Override
    public String run() {
        RemoteDataset remote = new RemoteDataset("semester-scores");
        LazyDatasetProxy proxy = new LazyDatasetProxy(() -> remote);
        boolean beforeFirstCall = proxy.isLoaded();
        List<Double> first = proxy.load();
        List<Double> second = proxy.load();
        return String.format(
                "Loaded before access: %s%nFirst call: %s%nSecond call cached: %s (remote loads: %d)",
                beforeFirstCall, first, first.equals(second), remote.getLoadCount()
        );
    }

    public static void main(String[] args) {
        System.out.println(new ProxyDemo().run());
    }
}
