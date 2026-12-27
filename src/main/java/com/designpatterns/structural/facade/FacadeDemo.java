package com.designpatterns.structural.facade;

import com.designpatterns.PatternCategory;
import com.designpatterns.PatternDemo;
import java.util.Map;

public final class FacadeDemo implements PatternDemo {

    @Override
    public String name() {
        return "facade";
    }

    @Override
    public PatternCategory category() {
        return PatternCategory.STRUCTURAL;
    }

    @Override
    public String summary() {
        return "Hides multi-step roster, statistics, and formatting subsystems behind one call.";
    }

    @Override
    public String run() {
        AttendanceReportFacade facade = new AttendanceReportFacade();
        return facade.generateSummary("CSE 564", Map.of(
                "Alice", true,
                "Bob", true,
                "Carol", false
        ));
    }

    public static void main(String[] args) {
        System.out.println(new FacadeDemo().run());
    }
}
