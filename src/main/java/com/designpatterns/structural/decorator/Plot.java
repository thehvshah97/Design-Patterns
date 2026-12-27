package com.designpatterns.structural.decorator;

import java.util.List;

/**
 * Component interface for renderable plots.
 */
public interface Plot {
    String render(List<Double> values);
}
