package com.designpatterns.creational.factorymethod;

public final class MarkdownReportGenerator extends ReportGenerator {

    @Override
    protected ReportExporter createExporter() {
        return new ReportExporter() {
            @Override
            public String format() {
                return "Markdown";
            }

            @Override
            public String export(String title, String content) {
                return "# " + title + "\n\n" + content;
            }
        };
    }
}
