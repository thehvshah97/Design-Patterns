package com.designpatterns.structural.bridge;

import com.designpatterns.PatternCategory;
import com.designpatterns.PatternDemo;

public final class BridgeDemo implements PatternDemo {

    @Override
    public String name() {
        return "bridge";
    }

    @Override
    public PatternCategory category() {
        return PatternCategory.STRUCTURAL;
    }

    @Override
    public String summary() {
        return "Decouples shape abstractions from interchangeable rendering backends (SVG, ASCII).";
    }

    @Override
    public String run() {
        Shape svgRect = new Shape.Rectangle(new SvgRenderer(), 10, 20, 100, 50);
        Shape asciiCircle = new Shape.Circle(new AsciiRenderer(), 50, 50, 15);
        return "SVG:   " + svgRect.draw() + "\nASCII: " + asciiCircle.draw();
    }

    public static void main(String[] args) {
        System.out.println(new BridgeDemo().run());
    }
}
