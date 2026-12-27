package com.designpatterns.creational.factorymethod;

/**
 * Product interface for exporting a classroom or diagram report.
 */
public interface ReportExporter {
    String format();

    String export(String title, String content);
}
