package com.designpatterns.structural.bridge;

/**
 * Implementor interface decoupling rendering backends from shape abstractions.
 */
public interface Renderer {
    String renderRect(int x, int y, int width, int height);

    String renderCircle(int cx, int cy, int radius);
}
