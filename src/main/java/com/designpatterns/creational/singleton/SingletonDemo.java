package com.designpatterns.creational.singleton;

import com.designpatterns.PatternCategory;
import com.designpatterns.PatternDemo;

public final class SingletonDemo implements PatternDemo {

    @Override
    public String name() {
        return "singleton";
    }

    @Override
    public PatternCategory category() {
        return PatternCategory.CREATIONAL;
    }

    @Override
    public String summary() {
        return "Ensures a class has a single thread-safe global instance (StatisticsEvaluator).";
    }

    @Override
    public String run() {
        StatisticsEvaluator first = StatisticsEvaluator.getInstance();
        StatisticsEvaluator second = StatisticsEvaluator.getInstance();
        first.reset();
        first.record(10.0);
        second.record(20.0);
        first.record(30.0);

        return String.format(
                "Same instance: %s%nSamples recorded: %d, Average: %.2f",
                first == second, second.getCount(), second.getAverage()
        );
    }

    public static void main(String[] args) {
        System.out.println(new SingletonDemo().run());
    }
}
