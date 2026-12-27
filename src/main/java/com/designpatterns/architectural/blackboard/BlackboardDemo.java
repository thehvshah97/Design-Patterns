package com.designpatterns.architectural.blackboard;

import com.designpatterns.PatternCategory;
import com.designpatterns.PatternDemo;
import java.util.List;

public final class BlackboardDemo implements PatternDemo {

    @Override
    public String name() {
        return "blackboard";
    }

    @Override
    public PatternCategory category() {
        return PatternCategory.ARCHITECTURAL;
    }

    @Override
    public String summary() {
        return "Coordinates independent knowledge sources reading and writing a shared Blackboard.";
    }

    @Override
    public String run() {
        Blackboard board = new Blackboard();
        board.addClass("Classroom");
        board.addClass("Student");
        board.addClass("UnusedHelper");
        board.addRelationship("Classroom -> Student");

        Blackboard.Controller controller = new Blackboard.Controller(board, List.of(
                new Blackboard.OrphanClassDetector(),
                new Blackboard.SummaryGenerator()
        ));
        controller.runAll();

        return "Insights: " + board.getInsights();
    }

    public static void main(String[] args) {
        System.out.println(new BlackboardDemo().run());
    }
}
