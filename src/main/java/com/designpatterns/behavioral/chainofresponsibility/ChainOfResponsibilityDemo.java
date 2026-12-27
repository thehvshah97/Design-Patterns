package com.designpatterns.behavioral.chainofresponsibility;

import com.designpatterns.PatternCategory;
import com.designpatterns.PatternDemo;
import java.util.List;

public final class ChainOfResponsibilityDemo implements PatternDemo {

    @Override
    public String name() {
        return "chain-of-responsibility";
    }

    @Override
    public PatternCategory category() {
        return PatternCategory.BEHAVIORAL;
    }

    @Override
    public String summary() {
        return "Passes UML relationship code-generation requests along a chain of handlers.";
    }

    @Override
    public String run() {
        RelationshipHandler chain = new RelationshipHandler.AssociationHandler();
        chain.linkNext(new RelationshipHandler.CompositionHandler())
                .linkNext(new RelationshipHandler.InheritanceHandler());

        List<RelationshipHandler.Relationship> items = List.of(
                new RelationshipHandler.Relationship("Association", "Controller", "Storage"),
                new RelationshipHandler.Relationship("Composition", "Classroom", "Student"),
                new RelationshipHandler.Relationship("Inheritance", "LinePlot", "Drawable")
        );

        StringBuilder out = new StringBuilder();
        for (RelationshipHandler.Relationship r : items) {
            if (!out.isEmpty()) {
                out.append('\n');
            }
            out.append(r.type()).append(": ").append(chain.handle(r));
        }
        return out.toString();
    }

    public static void main(String[] args) {
        System.out.println(new ChainOfResponsibilityDemo().run());
    }
}
