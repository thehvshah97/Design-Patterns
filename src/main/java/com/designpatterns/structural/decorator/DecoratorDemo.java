package com.designpatterns.structural.decorator;

import com.designpatterns.PatternCategory;
import com.designpatterns.PatternDemo;
import java.util.List;

public final class DecoratorDemo implements PatternDemo {

    @Override
    public String name() {
        return "decorator";
    }

    @Override
    public PatternCategory category() {
        return PatternCategory.STRUCTURAL;
    }

    @Override
    public String summary() {
        return "Dynamically layers plot overlays (average line, grid, border) via composition.";
    }

    @Override
    public String run() {
        Plot plot = new PlotDecorator.BorderDecorator(
                new PlotDecorator.GridDecorator(
                        new PlotDecorator.AverageLineDecorator(new LinePlot())));
        return plot.render(List.of(10.0, 20.0, 30.0, 40.0));
    }

    public static void main(String[] args) {
        System.out.println(new DecoratorDemo().run());
    }
}
