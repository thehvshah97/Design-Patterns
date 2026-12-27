package com.designpatterns.structural.bridge;

public final class AsciiRenderer implements Renderer {

    @Override
    public String renderRect(int x, int y, int width, int height) {
        return String.format("RECT[(%d,%d) %dx%d]", x, y, width, height);
    }

    @Override
    public String renderCircle(int cx, int cy, int radius) {
        return String.format("CIRCLE[(%d,%d) r=%d]", cx, cy, radius);
    }
}
