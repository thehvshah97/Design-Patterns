package com.designpatterns.behavioral.visitor;

import java.util.ArrayList;
import java.util.List;

/**
 * Element and Visitor hierarchy demonstrating double dispatch over UML elements.
 */
public interface UmlElement {
    void accept(UmlVisitor visitor);

    interface UmlVisitor {
        void visitClass(UmlClass umlClass);

        void visitRelationship(UmlRelationship relationship);
    }

    final class UmlClass implements UmlElement {
        private final String name;
        private final int fieldCount;

        public UmlClass(String name, int fieldCount) {
            this.name = name;
            this.fieldCount = fieldCount;
        }

        public String getName() {
            return name;
        }

        public int getFieldCount() {
            return fieldCount;
        }

        @Override
        public void accept(UmlVisitor visitor) {
            visitor.visitClass(this);
        }
    }

    final class UmlRelationship implements UmlElement {
        private final String from;
        private final String to;
        private final String kind;

        public UmlRelationship(String from, String to, String kind) {
            this.from = from;
            this.to = to;
            this.kind = kind;
        }

        public String getFrom() {
            return from;
        }

        public String getTo() {
            return to;
        }

        public String getKind() {
            return kind;
        }

        @Override
        public void accept(UmlVisitor visitor) {
            visitor.visitRelationship(this);
        }
    }

    final class MetricsVisitor implements UmlVisitor {
        private int classCount;
        private int relationshipCount;
        private int totalFields;

        @Override
        public void visitClass(UmlClass umlClass) {
            classCount++;
            totalFields += umlClass.getFieldCount();
        }

        @Override
        public void visitRelationship(UmlRelationship relationship) {
            relationshipCount++;
        }

        public int getClassCount() {
            return classCount;
        }

        public int getRelationshipCount() {
            return relationshipCount;
        }

        public int getTotalFields() {
            return totalFields;
        }
    }

    final class SummaryVisitor implements UmlVisitor {
        private final List<String> lines = new ArrayList<>();

        @Override
        public void visitClass(UmlClass umlClass) {
            lines.add("class " + umlClass.getName() + " (" + umlClass.getFieldCount() + " fields)");
        }

        @Override
        public void visitRelationship(UmlRelationship relationship) {
            lines.add(relationship.getFrom() + " --[" + relationship.getKind() + "]--> " + relationship.getTo());
        }

        public List<String> getLines() {
            return List.copyOf(lines);
        }
    }
}
