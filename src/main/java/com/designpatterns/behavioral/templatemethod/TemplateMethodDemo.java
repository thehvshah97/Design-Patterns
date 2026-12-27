package com.designpatterns.behavioral.templatemethod;

import com.designpatterns.PatternCategory;
import com.designpatterns.PatternDemo;
import java.util.List;

public final class TemplateMethodDemo implements PatternDemo {

    @Override
    public String name() {
        return "template-method";
    }

    @Override
    public PatternCategory category() {
        return PatternCategory.BEHAVIORAL;
    }

    @Override
    public String summary() {
        return "Defines a fixed export algorithm skeleton while subclasses customize row formatting.";
    }

    @Override
    public String run() {
        List<DataExporter.Row> rows = List.of(
                new DataExporter.Row("S1", "Alice", 95.0),
                new DataExporter.Row("S2", "Bob", 82.5)
        );
        return "[CSV]\n" + new DataExporter.CsvExporter().export(rows)
                + "\n[Markdown]\n" + new DataExporter.MarkdownExporter().export(rows);
    }

    public static void main(String[] args) {
        System.out.println(new TemplateMethodDemo().run());
    }
}
