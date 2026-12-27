package com.designpatterns.structural.proxy;

import java.util.List;

/**
 * Subject interface for loading a dataset of numeric values.
 */
public interface Dataset {
    List<Double> load();
}
