package com.designpatterns.structural.composite;

import java.util.ArrayList;
import java.util.List;
import java.util.Objects;

public final class PackageNode implements DiagramNode {

    private final String name;
    private final List<DiagramNode> children = new ArrayList<>();

    public PackageNode(String name) {
        this.name = Objects.requireNonNull(name, "name must not be null");
    }

    public PackageNode add(DiagramNode node) {
        Objects.requireNonNull(node, "node must not be null");
        if (node == this) {
            throw new IllegalArgumentException("PackageNode cannot contain itself");
        }
        children.add(node);
        return this;
    }

    public List<DiagramNode> getChildren() {
        return List.copyOf(children);
    }

    @Override
    public String getName() {
        return name;
    }

    @Override
    public int countClasses() {
        return children.stream().mapToInt(DiagramNode::countClasses).sum();
    }

    @Override
    public String render(String indent) {
        StringBuilder sb = new StringBuilder(indent).append("+ package ").append(name);
        for (DiagramNode child : children) {
            sb.append('\n').append(child.render(indent + "  "));
        }
        return sb.toString();
    }
}
