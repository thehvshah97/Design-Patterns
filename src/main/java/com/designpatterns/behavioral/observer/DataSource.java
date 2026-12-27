package com.designpatterns.behavioral.observer;

import java.util.ArrayList;
import java.util.List;
import java.util.Objects;

/**
 * Subject emitting numeric values to registered observers.
 */
public final class DataSource {

    public interface Observer {
        void onValue(double value);
    }

    private final List<Observer> observers = new ArrayList<>();
    private double latestValue;

    public void addObserver(Observer observer) {
        observers.add(Objects.requireNonNull(observer, "observer must not be null"));
    }

    public void removeObserver(Observer observer) {
        observers.remove(observer);
    }

    public void publish(double value) {
        this.latestValue = value;
        for (Observer observer : List.copyOf(observers)) {
            observer.onValue(value);
        }
    }

    public double getLatestValue() {
        return latestValue;
    }

    public static final class RunningAverageObserver implements Observer {
        private double sum;
        private int count;

        @Override
        public void onValue(double value) {
            sum += value;
            count++;
        }

        public double getAverage() {
            return count == 0 ? 0.0 : sum / count;
        }
    }

    public static final class ThresholdAlertObserver implements Observer {
        private final double threshold;
        private final List<Double> alerts = new ArrayList<>();

        public ThresholdAlertObserver(double threshold) {
            this.threshold = threshold;
        }

        @Override
        public void onValue(double value) {
            if (value > threshold) {
                alerts.add(value);
            }
        }

        public List<Double> getAlerts() {
            return List.copyOf(alerts);
        }
    }
}
