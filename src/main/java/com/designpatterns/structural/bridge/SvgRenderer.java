package com.designpatterns.structural.bridge;

public final class SvgRenderer implements Renderer {

    @Override
    public String renderRect(int x, int y, int width, int height) {
        return String.format("<rect x=\"%d\" y=\"%d\" width=\"%d\" height=\"%d\"/>", x, y, width, height);
    }

    @Override
    public String renderCircle(int cx, int cy, int radius) {
        return String.format("<circle cx=\"%d\" cy=\"%d\" r=\"%d\"/>", cx, cy, radius);
    }
}
