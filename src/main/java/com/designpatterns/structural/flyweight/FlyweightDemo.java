package com.designpatterns.structural.flyweight;

import com.designpatterns.PatternCategory;
import com.designpatterns.PatternDemo;
import java.util.ArrayList;
import java.util.List;

public final class FlyweightDemo implements PatternDemo {

    record DataPoint(double x, double y, MarkerStyle style) {
        String render() {
            return style.draw(x, y);
        }
    }

    @Override
    public String name() {
        return "flyweight";
    }

    @Override
    public PatternCategory category() {
        return PatternCategory.STRUCTURAL;
    }

    @Override
    public String summary() {
        return "Shares immutable MarkerStyle instances to avoid duplicating state across plot points.";
    }

    @Override
    public String run() {
        MarkerStyle.Factory factory = new MarkerStyle.Factory();
        List<DataPoint> points = new ArrayList<>();
        for (int i = 0; i < 6; i++) {
            MarkerStyle style = (i % 2 == 0)
                    ? factory.getStyle("circle", "blue", 5)
                    : factory.getStyle("square", "red", 4);
            points.add(new DataPoint(i, i * 2.0, style));
        }
        return "Points rendered: " + points.size()
                + ", Unique styles allocated: " + factory.cachedStyleCount()
                + "\nSample: " + points.get(0).render() + ", " + points.get(1).render();
    }

    public static void main(String[] args) {
        System.out.println(new FlyweightDemo().run());
    }
}
