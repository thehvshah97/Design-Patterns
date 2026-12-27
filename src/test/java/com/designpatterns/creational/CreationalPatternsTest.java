package com.designpatterns.creational;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertFalse;
import static org.junit.jupiter.api.Assertions.assertNotSame;
import static org.junit.jupiter.api.Assertions.assertSame;
import static org.junit.jupiter.api.Assertions.assertThrows;
import static org.junit.jupiter.api.Assertions.assertTrue;

import com.designpatterns.creational.abstractfactory.AbstractFactoryDemo;
import com.designpatterns.creational.abstractfactory.DarkThemeFactory;
import com.designpatterns.creational.abstractfactory.LightThemeFactory;
import com.designpatterns.creational.builder.DiagramDocument;
import com.designpatterns.creational.factorymethod.CsvReportGenerator;
import com.designpatterns.creational.factorymethod.MarkdownReportGenerator;
import com.designpatterns.creational.prototype.DiagramShape;
import com.designpatterns.creational.prototype.ShapeRegistry;
import com.designpatterns.creational.singleton.StatisticsEvaluator;
import java.util.List;
import org.junit.jupiter.api.Test;

class CreationalPatternsTest {

    @Test
    void singletonSharesStateAcrossCalls() {
        StatisticsEvaluator a = StatisticsEvaluator.getInstance();
        StatisticsEvaluator b = StatisticsEvaluator.getInstance();
        assertSame(a, b);
        a.reset();
        a.record(10);
        b.record(30);
        assertEquals(2, a.getCount());
        assertEquals(20.0, b.getAverage(), 1e-6);
    }

    @Test
    void factoryMethodProducesExpectedFormats() {
        String csv = new CsvReportGenerator().generate("Summary", "OK");
        String md = new MarkdownReportGenerator().generate("Summary", "OK");
        assertTrue(csv.startsWith("title,content\n"));
        assertTrue(md.startsWith("# Summary\n"));
    }

    @Test
    void abstractFactoryCreatesConsistentThemeFamilies() {
        AbstractFactoryDemo demo = new AbstractFactoryDemo();
        assertTrue(demo.renderToolbar(new LightThemeFactory()).contains("LightButton"));
        assertTrue(demo.renderToolbar(new LightThemeFactory()).contains("LightPanel"));
        assertTrue(demo.renderToolbar(new DarkThemeFactory()).contains("DarkButton"));
        assertTrue(demo.renderToolbar(new DarkThemeFactory()).contains("DarkPanel"));
    }

    @Test
    void builderCreatesImmutableDocumentAndValidatesTitle() {
        assertThrows(IllegalArgumentException.class, () -> DiagramDocument.builder(" "));

        DiagramDocument doc = DiagramDocument.builder("UML")
                .author("Team")
                .theme("Dark")
                .showGrid(false)
                .addClass("A")
                .addRelationship("A", "B", "Association")
                .build();

        assertEquals("UML", doc.getTitle());
        assertEquals("Team", doc.getAuthor());
        assertEquals("Dark", doc.getTheme());
        assertFalse(doc.isShowGrid());
        assertEquals(List.of("A"), doc.getClasses());
        assertThrows(UnsupportedOperationException.class, () -> doc.getClasses().add("C"));
    }

    @Test
    void prototypeDeepCopiesMutableFields() {
        ShapeRegistry registry = new ShapeRegistry();
        DiagramShape.ClassBox template = new DiagramShape.ClassBox("Base", 0, 0, List.of("id: long"));
        registry.register("base", template);

        DiagramShape.ClassBox copy = (DiagramShape.ClassBox) registry.create("base");
        assertNotSame(template, copy);
        copy.addField("name: String");
        copy.moveTo(40, 50);

        assertEquals(List.of("id: long"), template.getFields());
        assertEquals(0, template.getX());
        assertEquals(List.of("id: long", "name: String"), copy.getFields());
        assertThrows(IllegalArgumentException.class, () -> registry.create("missing"));
    }
}
