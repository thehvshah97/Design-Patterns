package com.designpatterns.structural.proxy;

import java.util.List;
import java.util.Objects;
import java.util.function.Supplier;

/**
 * Thread-safe virtual and caching Proxy deferring creation and repeated loading of a {@link Dataset}.
 */
public final class LazyDatasetProxy implements Dataset {

    private final Supplier<Dataset> factory;
    private volatile List<Double> cachedValues;

    public LazyDatasetProxy(Supplier<Dataset> factory) {
        this.factory = Objects.requireNonNull(factory, "factory must not be null");
    }

    @Override
    public List<Double> load() {
        List<Double> result = cachedValues;
        if (result == null) {
            synchronized (this) {
                result = cachedValues;
                if (result == null) {
                    Dataset delegate = Objects.requireNonNull(factory.get(), "factory returned null dataset");
                    result = List.copyOf(delegate.load());
                    cachedValues = result;
                }
            }
        }
        return result;
    }

    public boolean isLoaded() {
        return cachedValues != null;
    }
}
