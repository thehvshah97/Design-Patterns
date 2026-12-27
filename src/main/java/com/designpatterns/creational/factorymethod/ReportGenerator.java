package com.designpatterns.creational.factorymethod;

/**
 * Creator declaring the factory method {@link #createExporter()}.
 */
public abstract class ReportGenerator {

    protected abstract ReportExporter createExporter();

    public String generate(String title, String content) {
        ReportExporter exporter = createExporter();
        return exporter.export(title, content);
    }
}
