package com.designpatterns.behavioral.chainofresponsibility;

/**
 * Handler interface in a Chain of Responsibility translating UML relationships to Java code.
 */
public abstract class RelationshipHandler {

    public record Relationship(String type, String source, String target) {
    }

    private RelationshipHandler next;

    public RelationshipHandler linkNext(RelationshipHandler next) {
        this.next = next;
        return next;
    }

    public String handle(Relationship relationship) {
        if (canHandle(relationship)) {
            return generateCode(relationship);
        }
        if (next != null) {
            return next.handle(relationship);
        }
        throw new IllegalArgumentException("Unsupported relationship type: " + relationship.type());
    }

    protected abstract boolean canHandle(Relationship relationship);

    protected abstract String generateCode(Relationship relationship);

    public static final class AssociationHandler extends RelationshipHandler {
        @Override
        protected boolean canHandle(Relationship relationship) {
            return "Association".equalsIgnoreCase(relationship.type());
        }

        @Override
        protected String generateCode(Relationship r) {
            return String.format("class %s { public void uses(%s target) {} }", r.source(), r.target());
        }
    }

    public static final class CompositionHandler extends RelationshipHandler {
        @Override
        protected boolean canHandle(Relationship relationship) {
            return "Composition".equalsIgnoreCase(relationship.type());
        }

        @Override
        protected String generateCode(Relationship r) {
            return String.format("class %s { private final %s part = new %s(); }",
                    r.source(), r.target(), r.target());
        }
    }

    public static final class InheritanceHandler extends RelationshipHandler {
        @Override
        protected boolean canHandle(Relationship relationship) {
            return "Inheritance".equalsIgnoreCase(relationship.type());
        }

        @Override
        protected String generateCode(Relationship r) {
            return String.format("class %s extends %s {}", r.source(), r.target());
        }
    }
}
