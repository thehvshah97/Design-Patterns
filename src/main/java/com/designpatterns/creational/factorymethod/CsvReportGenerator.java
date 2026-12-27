package com.designpatterns.creational.factorymethod;

public final class CsvReportGenerator extends ReportGenerator {

    @Override
    protected ReportExporter createExporter() {
        return new ReportExporter() {
            @Override
            public String format() {
                return "CSV";
            }

            @Override
            public String export(String title, String content) {
                return "title,content\n\"" + title + "\",\"" + content + "\"";
            }
        };
    }
}
