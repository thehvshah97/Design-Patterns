package com.designpatterns.creational.prototype;

import java.util.HashMap;
import java.util.Map;

/**
 * Prototype registry storing reusable diagram shape templates.
 */
public final class ShapeRegistry {

    private final Map<String, DiagramShape> templates = new HashMap<>();

    public void register(String key, DiagramShape prototype) {
        templates.put(key, prototype.copy());
    }

    public DiagramShape create(String key) {
        DiagramShape prototype = templates.get(key);
        if (prototype == null) {
            throw new IllegalArgumentException("Unknown shape template: " + key);
        }
        return prototype.copy();
    }
}
