package com.designpatterns.behavioral.templatemethod;

import java.util.List;

/**
 * Abstract class defining the fixed export workflow skeleton via a Template Method.
 */
public abstract class DataExporter {

    public record Row(String id, String name, double attendance) {
    }

    /** Template method fixing the export steps while deferring formatting to subclasses. */
    public final String export(List<Row> rows) {
        StringBuilder out = new StringBuilder();
        out.append(formatHeader()).append('\n');
        for (Row row : rows) {
            out.append(formatRow(row)).append('\n');
        }
        out.append(formatFooter(rows.size()));
        return out.toString();
    }

    protected abstract String formatHeader();

    protected abstract String formatRow(Row row);

    protected String formatFooter(int count) {
        return "Total rows: " + count;
    }

    public static final class CsvExporter extends DataExporter {
        @Override
        protected String formatHeader() {
            return "id,name,attendance";
        }

        @Override
        protected String formatRow(Row row) {
            return String.format("%s,%s,%.1f", row.id(), row.name(), row.attendance());
        }
    }

    public static final class MarkdownExporter extends DataExporter {
        @Override
        protected String formatHeader() {
            return "| ID | Name | Attendance |\n| --- | --- | --- |";
        }

        @Override
        protected String formatRow(Row row) {
            return String.format("| %s | %s | %.1f%% |", row.id(), row.name(), row.attendance());
        }

        @Override
        protected String formatFooter(int count) {
            return "_Rows exported: " + count + "_";
        }
    }
}
