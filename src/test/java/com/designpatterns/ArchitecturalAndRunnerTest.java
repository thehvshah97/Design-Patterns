package com.designpatterns;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertFalse;
import static org.junit.jupiter.api.Assertions.assertTrue;

import com.designpatterns.architectural.blackboard.Blackboard;
import com.designpatterns.architectural.mvc.AttendanceMvc;
import java.util.List;
import org.junit.jupiter.api.Test;

class ArchitecturalAndRunnerTest {

    @Test
    void blackboardRunsKnowledgeSources() {
        Blackboard bb = new Blackboard();
        bb.addClass("A");
        bb.addClass("B");
        bb.addClass("App");
        bb.addClass("Lone");
        bb.addRelationship("App -> B");

        new Blackboard.Controller(bb, List.of(
                new Blackboard.OrphanClassDetector(),
                new Blackboard.SummaryGenerator()
        )).runAll();

        // "A" must NOT falsely match "App"
        assertEquals(List.of("Orphan class: A", "Orphan class: Lone", "Model has 4 classes and 1 relationships"),
                bb.getInsights());
    }

    @Test
    void mvcUpdatesModelAndRendersView() {
        AttendanceMvc.AttendanceModel model = new AttendanceMvc.AttendanceModel();
        AttendanceMvc.AttendanceView view = new AttendanceMvc.AttendanceView();
        AttendanceMvc.AttendanceController controller = new AttendanceMvc.AttendanceController(model, view);

        controller.mark("Alice", true);
        controller.mark("Bob", false);
        String rendered = controller.renderView();

        assertEquals(50.0, model.getPresentPercentage(), 1e-6);
        assertTrue(rendered.contains("Alice: Present"));
        assertTrue(rendered.contains("Bob: Absent"));
    }

    @Test
    void catalogIncludesAll23GofPlusArchitecturalPatterns() {
        List<PatternDemo> demos = Main.allDemos();
        assertEquals(25, demos.size());
        assertEquals(5, demos.stream().filter(d -> d.category() == PatternCategory.CREATIONAL).count());
        assertEquals(7, demos.stream().filter(d -> d.category() == PatternCategory.STRUCTURAL).count());
        assertEquals(11, demos.stream().filter(d -> d.category() == PatternCategory.BEHAVIORAL).count());
        assertEquals(2, demos.stream().filter(d -> d.category() == PatternCategory.ARCHITECTURAL).count());

        for (PatternDemo demo : demos) {
            String output = demo.run();
            assertFalse(output == null || output.isBlank(), "Demo output blank for " + demo.name());
            assertTrue(Main.findDemo(demo.name()).isPresent(), "Lookup failed for " + demo.name());
        }
    }
}
