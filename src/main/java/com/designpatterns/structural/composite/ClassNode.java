package com.designpatterns.structural.composite;

public final class ClassNode implements DiagramNode {

    private final String name;

    public ClassNode(String name) {
        this.name = name;
    }

    @Override
    public String getName() {
        return name;
    }

    @Override
    public int countClasses() {
        return 1;
    }

    @Override
    public String render(String indent) {
        return indent + "- class " + name;
    }
}
