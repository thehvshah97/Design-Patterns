package com.designpatterns.creational.prototype;

import com.designpatterns.PatternCategory;
import com.designpatterns.PatternDemo;
import java.util.List;

public final class PrototypeDemo implements PatternDemo {

    @Override
    public String name() {
        return "prototype";
    }

    @Override
    public PatternCategory category() {
        return PatternCategory.CREATIONAL;
    }

    @Override
    public String summary() {
        return "Creates new objects by deep-cloning registered prototype templates.";
    }

    @Override
    public String run() {
        ShapeRegistry registry = new ShapeRegistry();
        DiagramShape.ClassBox template = new DiagramShape.ClassBox("Entity", 0, 0, List.of("id: String"));
        registry.register("entity", template);

        DiagramShape.ClassBox cloned = (DiagramShape.ClassBox) registry.create("entity");
        cloned.setLabel("Student");
        cloned.moveTo(120, 80);
        cloned.addField("name: String");

        return "Template: " + template + "\nCloned:   " + cloned;
    }

    public static void main(String[] args) {
        System.out.println(new PrototypeDemo().run());
    }
}
