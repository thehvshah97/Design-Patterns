package com.designpatterns.behavioral.interpreter;

import com.designpatterns.PatternCategory;
import com.designpatterns.PatternDemo;
import java.util.List;

public final class InterpreterDemo implements PatternDemo {

    @Override
    public String name() {
        return "interpreter";
    }

    @Override
    public PatternCategory category() {
        return PatternCategory.BEHAVIORAL;
    }

    @Override
    public String summary() {
        return "Evaluates composable boolean filter expressions over StudentRecord instances.";
    }

    @Override
    public String run() {
        List<FilterExpression.StudentRecord> roster = List.of(
                new FilterExpression.StudentRecord("Alice", 95.0),
                new FilterExpression.StudentRecord("Bob", 68.0),
                new FilterExpression.StudentRecord("Alicia", 82.0),
                new FilterExpression.StudentRecord("Carol", 90.0)
        );

        FilterExpression query = FilterExpression.and(
                FilterExpression.nameContains("ali"),
                FilterExpression.attendanceAtLeast(85.0)
        );

        List<String> matches = roster.stream()
                .filter(query::interpret)
                .map(FilterExpression.StudentRecord::name)
                .toList();

        return "Query: nameContains('ali') AND attendance >= 85%\nMatches: " + matches;
    }

    public static void main(String[] args) {
        System.out.println(new InterpreterDemo().run());
    }
}
