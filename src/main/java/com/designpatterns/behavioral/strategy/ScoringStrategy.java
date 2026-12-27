package com.designpatterns.behavioral.strategy;

import java.util.List;

/**
 * Strategy interface defining interchangeable attendance scoring algorithms.
 */
public interface ScoringStrategy {
    double score(List<Boolean> sessions);

    final class AttendanceScorer {
        private ScoringStrategy strategy;

        public AttendanceScorer(ScoringStrategy strategy) {
            this.strategy = strategy;
        }

        public void setStrategy(ScoringStrategy strategy) {
            this.strategy = strategy;
        }

        public double evaluate(List<Boolean> sessions) {
            return strategy.score(sessions);
        }
    }

    final class SimplePercentageStrategy implements ScoringStrategy {
        @Override
        public double score(List<Boolean> sessions) {
            if (sessions.isEmpty()) {
                return 0.0;
            }
            long present = sessions.stream().filter(Boolean::booleanValue).count();
            return (present * 100.0) / sessions.size();
        }
    }

    final class WeightedRecentStrategy implements ScoringStrategy {
        @Override
        public double score(List<Boolean> sessions) {
            if (sessions.isEmpty()) {
                return 0.0;
            }
            double weightedSum = 0.0;
            double totalWeight = 0.0;
            for (int i = 0; i < sessions.size(); i++) {
                double weight = i + 1;
                totalWeight += weight;
                if (sessions.get(i)) {
                    weightedSum += weight;
                }
            }
            return (weightedSum * 100.0) / totalWeight;
        }
    }
}
