package com.designpatterns.behavioral.visitor;

import com.designpatterns.PatternCategory;
import com.designpatterns.PatternDemo;
import java.util.List;

public final class VisitorDemo implements PatternDemo {

    @Override
    public String name() {
        return "visitor";
    }

    @Override
    public PatternCategory category() {
        return PatternCategory.BEHAVIORAL;
    }

    @Override
    public String summary() {
        return "Adds new operations (metrics, summaries) to UML elements via double dispatch.";
    }

    @Override
    public String run() {
        List<UmlElement> model = List.of(
                new UmlElement.UmlClass("Classroom", 3),
                new UmlElement.UmlClass("Student", 4),
                new UmlElement.UmlRelationship("Classroom", "Student", "Composition")
        );

        UmlElement.MetricsVisitor metrics = new UmlElement.MetricsVisitor();
        UmlElement.SummaryVisitor summary = new UmlElement.SummaryVisitor();
        for (UmlElement element : model) {
            element.accept(metrics);
            element.accept(summary);
        }

        return String.format("Metrics: %d classes, %d relationships, %d fields%nSummary: %s",
                metrics.getClassCount(), metrics.getRelationshipCount(),
                metrics.getTotalFields(), summary.getLines());
    }

    public static void main(String[] args) {
        System.out.println(new VisitorDemo().run());
    }
}
