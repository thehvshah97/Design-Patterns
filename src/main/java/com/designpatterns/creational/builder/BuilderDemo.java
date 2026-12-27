package com.designpatterns.creational.builder;

import com.designpatterns.PatternCategory;
import com.designpatterns.PatternDemo;

public final class BuilderDemo implements PatternDemo {

    @Override
    public String name() {
        return "builder";
    }

    @Override
    public PatternCategory category() {
        return PatternCategory.CREATIONAL;
    }

    @Override
    public String summary() {
        return "Constructs complex immutable DiagramDocument objects fluently step by step.";
    }

    @Override
    public String run() {
        DiagramDocument doc = DiagramDocument.builder("Attendance System")
                .author("CSE 564")
                .theme("Dark")
                .showGrid(false)
                .addClass("Classroom")
                .addClass("Student")
                .addRelationship("Classroom", "Student", "Composition")
                .build();
        return doc.toString();
    }

    public static void main(String[] args) {
        System.out.println(new BuilderDemo().run());
    }
}
