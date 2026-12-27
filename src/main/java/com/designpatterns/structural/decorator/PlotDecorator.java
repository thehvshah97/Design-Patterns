package com.designpatterns.structural.decorator;

import java.util.List;
import java.util.Objects;

/**
 * Base Decorator forwarding rendering to the wrapped {@link Plot}.
 */
public abstract class PlotDecorator implements Plot {

    protected final Plot wrapped;

    protected PlotDecorator(Plot wrapped) {
        this.wrapped = Objects.requireNonNull(wrapped, "wrapped plot must not be null");
    }

    @Override
    public String render(List<Double> values) {
        return wrapped.render(values);
    }

    public static final class AverageLineDecorator extends PlotDecorator {
        public AverageLineDecorator(Plot wrapped) {
            super(wrapped);
        }

        @Override
        public String render(List<Double> values) {
            double avg = values.stream().mapToDouble(Double::doubleValue).average().orElse(0.0);
            return super.render(values) + String.format(" + AvgLine(%.2f)", avg);
        }
    }

    public static final class GridDecorator extends PlotDecorator {
        public GridDecorator(Plot wrapped) {
            super(wrapped);
        }

        @Override
        public String render(List<Double> values) {
            return super.render(values) + " + Grid";
        }
    }

    public static final class BorderDecorator extends PlotDecorator {
        public BorderDecorator(Plot wrapped) {
            super(wrapped);
        }

        @Override
        public String render(List<Double> values) {
            return "[" + super.render(values) + "]";
        }
    }
}
