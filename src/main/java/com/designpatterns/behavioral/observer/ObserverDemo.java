package com.designpatterns.behavioral.observer;

import com.designpatterns.PatternCategory;
import com.designpatterns.PatternDemo;

public final class ObserverDemo implements PatternDemo {

    @Override
    public String name() {
        return "observer";
    }

    @Override
    public PatternCategory category() {
        return PatternCategory.BEHAVIORAL;
    }

    @Override
    public String summary() {
        return "Broadcasts new DataSource values to decoupled statistics and alert observers.";
    }

    @Override
    public String run() {
        DataSource source = new DataSource();
        DataSource.RunningAverageObserver avg = new DataSource.RunningAverageObserver();
        DataSource.ThresholdAlertObserver alert = new DataSource.ThresholdAlertObserver(50.0);

        source.addObserver(avg);
        source.addObserver(alert);

        source.publish(20.0);
        source.publish(60.0);
        source.publish(40.0);
        source.publish(80.0);

        return String.format("Average: %.2f%nAlerts (>50): %s", avg.getAverage(), alert.getAlerts());
    }

    public static void main(String[] args) {
        System.out.println(new ObserverDemo().run());
    }
}
