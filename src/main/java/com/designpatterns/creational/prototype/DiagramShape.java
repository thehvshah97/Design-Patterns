package com.designpatterns.creational.prototype;

import java.util.ArrayList;
import java.util.List;

/**
 * Prototype interface defining a deep-copy contract for diagram shapes.
 */
public interface DiagramShape {
    String getLabel();

    int getX();

    int getY();

    void moveTo(int x, int y);

    DiagramShape copy();

    final class ClassBox implements DiagramShape {
        private String label;
        private int x;
        private int y;
        private final List<String> fields;

        public ClassBox(String label, int x, int y, List<String> fields) {
            this.label = label;
            this.x = x;
            this.y = y;
            this.fields = new ArrayList<>(fields);
        }

        public void addField(String field) {
            fields.add(field);
        }

        public List<String> getFields() {
            return List.copyOf(fields);
        }

        @Override
        public String getLabel() {
            return label;
        }

        public void setLabel(String label) {
            this.label = label;
        }

        @Override
        public int getX() {
            return x;
        }

        @Override
        public int getY() {
            return y;
        }

        @Override
        public void moveTo(int x, int y) {
            this.x = x;
            this.y = y;
        }

        @Override
        public ClassBox copy() {
            return new ClassBox(label, x, y, new ArrayList<>(fields));
        }

        @Override
        public String toString() {
            return "ClassBox{label='" + label + "', pos=(" + x + "," + y + "), fields=" + fields + "}";
        }
    }
}
