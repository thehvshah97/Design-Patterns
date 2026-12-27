package com.designpatterns.behavioral.strategy;

import com.designpatterns.PatternCategory;
import com.designpatterns.PatternDemo;
import java.util.List;

public final class StrategyDemo implements PatternDemo {

    @Override
    public String name() {
        return "strategy";
    }

    @Override
    public PatternCategory category() {
        return PatternCategory.BEHAVIORAL;
    }

    @Override
    public String summary() {
        return "Swaps attendance scoring algorithms at runtime through a common ScoringStrategy.";
    }

    @Override
    public String run() {
        List<Boolean> sessions = List.of(false, false, true, true);
        ScoringStrategy.AttendanceScorer scorer =
                new ScoringStrategy.AttendanceScorer(new ScoringStrategy.SimplePercentageStrategy());
        double simple = scorer.evaluate(sessions);

        scorer.setStrategy(new ScoringStrategy.WeightedRecentStrategy());
        double weighted = scorer.evaluate(sessions);

        return String.format("Sessions: %s%nSimple: %.1f%%%nWeighted recent: %.1f%%",
                sessions, simple, weighted);
    }

    public static void main(String[] args) {
        System.out.println(new StrategyDemo().run());
    }
}
