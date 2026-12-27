package com.designpatterns.structural.decorator;

import java.util.List;

public final class LinePlot implements Plot {

    @Override
    public String render(List<Double> values) {
        return "LinePlot" + values;
    }
}
