package com.designpatterns.creational.singleton;

/**
 * Thread-safe Singleton implemented via the Initialization-on-demand holder idiom.
 */
public final class StatisticsEvaluator {

    private double sum;
    private int count;

    private StatisticsEvaluator() {
    }

    private static final class Holder {
        private static final StatisticsEvaluator INSTANCE = new StatisticsEvaluator();
    }

    public static StatisticsEvaluator getInstance() {
        return Holder.INSTANCE;
    }

    public synchronized void record(double value) {
        sum += value;
        count++;
    }

    public synchronized int getCount() {
        return count;
    }

    public synchronized double getSum() {
        return sum;
    }

    public synchronized double getAverage() {
        return count == 0 ? 0.0 : sum / count;
    }

    public synchronized void reset() {
        sum = 0.0;
        count = 0;
    }
}
