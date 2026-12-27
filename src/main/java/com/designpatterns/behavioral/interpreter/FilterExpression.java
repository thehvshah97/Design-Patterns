package com.designpatterns.behavioral.interpreter;

/**
 * Expression AST interface for interpreting student attendance filter queries.
 */
public interface FilterExpression {

    record StudentRecord(String name, double attendancePercent) {
    }

    boolean interpret(StudentRecord student);

    static FilterExpression nameContains(String substring) {
        String lower = substring.toLowerCase();
        return student -> student.name().toLowerCase().contains(lower);
    }

    static FilterExpression attendanceAtLeast(double minPercent) {
        return student -> student.attendancePercent() >= minPercent;
    }

    static FilterExpression and(FilterExpression left, FilterExpression right) {
        return student -> left.interpret(student) && right.interpret(student);
    }

    static FilterExpression or(FilterExpression left, FilterExpression right) {
        return student -> left.interpret(student) || right.interpret(student);
    }

    static FilterExpression not(FilterExpression expression) {
        return student -> !expression.interpret(student);
    }
}
