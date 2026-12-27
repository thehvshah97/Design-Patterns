package com.designpatterns.structural.composite;

import com.designpatterns.PatternCategory;
import com.designpatterns.PatternDemo;

public final class CompositeDemo implements PatternDemo {

    @Override
    public String name() {
        return "composite";
    }

    @Override
    public PatternCategory category() {
        return PatternCategory.STRUCTURAL;
    }

    @Override
    public String summary() {
        return "Composes UML classes and nested packages into a uniform tree structure.";
    }

    @Override
    public String run() {
        PackageNode root = new PackageNode("app")
                .add(new PackageNode("model")
                        .add(new ClassNode("Student"))
                        .add(new ClassNode("Roster")))
                .add(new PackageNode("ui")
                        .add(new ClassNode("BarChart")));
        return root.render("") + "\nTotal classes: " + root.countClasses();
    }

    public static void main(String[] args) {
        System.out.println(new CompositeDemo().run());
    }
}
