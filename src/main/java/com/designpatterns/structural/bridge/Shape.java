package com.designpatterns.structural.bridge;

import java.util.Objects;

/**
 * Abstraction holding a reference to a {@link Renderer} implementation.
 */
public abstract class Shape {

    protected final Renderer renderer;

    protected Shape(Renderer renderer) {
        this.renderer = Objects.requireNonNull(renderer, "renderer must not be null");
    }

    public abstract String draw();

    public static final class Rectangle extends Shape {
        private final int x;
        private final int y;
        private final int width;
        private final int height;

        public Rectangle(Renderer renderer, int x, int y, int width, int height) {
            super(renderer);
            this.x = x;
            this.y = y;
            this.width = width;
            this.height = height;
        }

        @Override
        public String draw() {
            return renderer.renderRect(x, y, width, height);
        }
    }

    public static final class Circle extends Shape {
        private final int cx;
        private final int cy;
        private final int radius;

        public Circle(Renderer renderer, int cx, int cy, int radius) {
            super(renderer);
            this.cx = cx;
            this.cy = cy;
            this.radius = radius;
        }

        @Override
        public String draw() {
            return renderer.renderCircle(cx, cy, radius);
        }
    }
}
