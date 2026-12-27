package com.designpatterns.structural.flyweight;

import java.util.HashMap;
import java.util.Map;

/**
 * Flyweight holding immutable intrinsic marker style shared across many data points.
 */
public record MarkerStyle(String shape, String color, int size) {

    public String draw(double x, double y) {
        return String.format("%s(%s,%d)@(%.1f,%.1f)", shape, color, size, x, y);
    }

    public static final class Factory {
        private final Map<MarkerStyle, MarkerStyle> cache = new HashMap<>();

        public MarkerStyle getStyle(String shape, String color, int size) {
            MarkerStyle key = new MarkerStyle(shape, color, size);
            return cache.computeIfAbsent(key, style -> style);
        }

        public int cachedStyleCount() {
            return cache.size();
        }
    }
}
