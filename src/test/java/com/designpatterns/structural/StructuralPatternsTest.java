package com.designpatterns.structural;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertFalse;
import static org.junit.jupiter.api.Assertions.assertSame;
import static org.junit.jupiter.api.Assertions.assertTrue;

import com.designpatterns.structural.adapter.AttendanceProvider;
import com.designpatterns.structural.adapter.CsvAttendanceAdapter;
import com.designpatterns.structural.adapter.LegacyCsvAttendanceSource;
import com.designpatterns.structural.bridge.AsciiRenderer;
import com.designpatterns.structural.bridge.Shape;
import com.designpatterns.structural.bridge.SvgRenderer;
import com.designpatterns.structural.composite.ClassNode;
import com.designpatterns.structural.composite.PackageNode;
import com.designpatterns.structural.decorator.LinePlot;
import com.designpatterns.structural.decorator.Plot;
import com.designpatterns.structural.decorator.PlotDecorator;
import com.designpatterns.structural.facade.AttendanceReportFacade;
import com.designpatterns.structural.flyweight.MarkerStyle;
import com.designpatterns.structural.proxy.LazyDatasetProxy;
import com.designpatterns.structural.proxy.RemoteDataset;
import java.util.List;
import java.util.Map;
import org.junit.jupiter.api.Test;

class StructuralPatternsTest {

    @Test
    void adapterTranslatesCsvRows() {
        LegacyCsvAttendanceSource legacy = new LegacyCsvAttendanceSource("S1,P\n\nS2,A\nS3,true");
        List<AttendanceProvider.Entry> entries = new CsvAttendanceAdapter(legacy).loadEntries();
        assertEquals(3, entries.size());
        assertTrue(entries.get(0).present());
        assertFalse(entries.get(1).present());
        assertTrue(entries.get(2).present());
    }

    @Test
    void bridgeRendersShapesWithDifferentBackends() {
        assertEquals("<rect x=\"1\" y=\"2\" width=\"3\" height=\"4\"/>",
                new Shape.Rectangle(new SvgRenderer(), 1, 2, 3, 4).draw());
        assertEquals("CIRCLE[(5,6) r=7]",
                new Shape.Circle(new AsciiRenderer(), 5, 6, 7).draw());
    }

    @Test
    void compositeCountsNestedClasses() {
        PackageNode root = new PackageNode("root")
                .add(new PackageNode("sub")
                        .add(new ClassNode("A"))
                        .add(new ClassNode("B")))
                .add(new ClassNode("C"));
        assertEquals(3, root.countClasses());
        assertTrue(root.render("").contains("class B"));
        org.junit.jupiter.api.Assertions.assertThrows(
                IllegalArgumentException.class, () -> root.add(root));
    }

    @Test
    void decoratorComposesPlotFeatures() {
        Plot plot = new PlotDecorator.BorderDecorator(
                new PlotDecorator.GridDecorator(
                        new PlotDecorator.AverageLineDecorator(new LinePlot())));
        String output = plot.render(List.of(10.0, 20.0));
        assertEquals("[LinePlot[10.0, 20.0] + AvgLine(15.00) + Grid]", output);
    }

    @Test
    void facadeProducesUnifiedSummary() {
        String summary = new AttendanceReportFacade()
                .generateSummary("CSE 564", Map.of("Alice", true, "Bob", false));
        assertTrue(summary.contains("CSE 564"));
        assertTrue(summary.contains("50.0%"));
    }

    @Test
    void flyweightReusesMatchingStyles() {
        MarkerStyle.Factory factory = new MarkerStyle.Factory();
        MarkerStyle first = factory.getStyle("circle", "blue", 5);
        MarkerStyle second = factory.getStyle("circle", "blue", 5);
        MarkerStyle other = factory.getStyle("square", "red", 4);
        MarkerStyle pipeA = factory.getStyle("a|b", "c", 1);
        MarkerStyle pipeB = factory.getStyle("a", "b|c", 1);
        assertSame(first, second);
        assertFalse(pipeA.equals(pipeB));
        assertEquals(4, factory.cachedStyleCount());
        assertTrue(other.draw(1, 2).contains("square"));
    }

    @Test
    void proxyLoadsLazilyAndCachesResult() {
        RemoteDataset remote = new RemoteDataset("test");
        LazyDatasetProxy proxy = new LazyDatasetProxy(() -> remote);
        assertFalse(proxy.isLoaded());
        assertEquals(0, remote.getLoadCount());

        List<Double> first = proxy.load();
        List<Double> second = proxy.load();
        assertTrue(proxy.isLoaded());
        assertEquals(1, remote.getLoadCount());
        assertEquals(first, second);
    }
}
