package com.designpatterns.structural.composite;

/**
 * Component interface representing either a UML class leaf or a package composite.
 */
public interface DiagramNode {
    String getName();

    int countClasses();

    String render(String indent);
}
