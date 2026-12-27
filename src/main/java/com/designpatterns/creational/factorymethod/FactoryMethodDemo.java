package com.designpatterns.creational.factorymethod;

import com.designpatterns.PatternCategory;
import com.designpatterns.PatternDemo;

public final class FactoryMethodDemo implements PatternDemo {

    @Override
    public String name() {
        return "factory-method";
    }

    @Override
    public PatternCategory category() {
        return PatternCategory.CREATIONAL;
    }

    @Override
    public String summary() {
        return "Delegates exporter instantiation to subclasses without coupling callers to concrete types.";
    }

    @Override
    public String run() {
        ReportGenerator csv = new CsvReportGenerator();
        ReportGenerator md = new MarkdownReportGenerator();
        return "[CSV]\n" + csv.generate("Attendance", "92% present")
                + "\n[Markdown]\n" + md.generate("Attendance", "92% present");
    }

    public static void main(String[] args) {
        System.out.println(new FactoryMethodDemo().run());
    }
}
