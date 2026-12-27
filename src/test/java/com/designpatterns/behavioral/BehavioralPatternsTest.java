package com.designpatterns.behavioral;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertFalse;
import static org.junit.jupiter.api.Assertions.assertThrows;
import static org.junit.jupiter.api.Assertions.assertTrue;

import com.designpatterns.behavioral.chainofresponsibility.RelationshipHandler;
import com.designpatterns.behavioral.command.EditorCommand;
import com.designpatterns.behavioral.interpreter.FilterExpression;
import com.designpatterns.behavioral.iterator.StudentRoster;
import com.designpatterns.behavioral.mediator.EditorMediator;
import com.designpatterns.behavioral.memento.CanvasDocument;
import com.designpatterns.behavioral.observer.DataSource;
import com.designpatterns.behavioral.state.ToolState;
import com.designpatterns.behavioral.strategy.ScoringStrategy;
import com.designpatterns.behavioral.templatemethod.DataExporter;
import com.designpatterns.behavioral.visitor.UmlElement;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import org.junit.jupiter.api.Test;

class BehavioralPatternsTest {

    @Test
    void chainOfResponsibilityRoutesAndRejectsUnknown() {
        RelationshipHandler chain = new RelationshipHandler.AssociationHandler();
        chain.linkNext(new RelationshipHandler.CompositionHandler())
                .linkNext(new RelationshipHandler.InheritanceHandler());

        assertTrue(chain.handle(new RelationshipHandler.Relationship("Inheritance", "B", "A"))
                .contains("extends A"));
        assertThrows(IllegalArgumentException.class,
                () -> chain.handle(new RelationshipHandler.Relationship("Dependency", "X", "Y")));
    }

    @Test
    void commandSupportsUndoAndRedo() {
        EditorCommand.CanvasModel canvas = new EditorCommand.CanvasModel();
        EditorCommand.CommandManager manager = new EditorCommand.CommandManager();

        manager.execute(new EditorCommand.AddElementCommand(canvas, "Node", new EditorCommand.Point(1, 2)));
        manager.execute(new EditorCommand.MoveElementCommand(canvas, "Node", new EditorCommand.Point(9, 10)));
        assertEquals(new EditorCommand.Point(9, 10), canvas.get("Node"));

        assertTrue(manager.undo());
        assertEquals(new EditorCommand.Point(1, 2), canvas.get("Node"));

        assertTrue(manager.redo());
        assertEquals(new EditorCommand.Point(9, 10), canvas.get("Node"));

        assertTrue(manager.undo());
        assertTrue(manager.undo());
        assertFalse(manager.undo());

        EditorCommand.MoveElementCommand unexecuted =
                new EditorCommand.MoveElementCommand(canvas, "Node", new EditorCommand.Point(3, 4));
        assertThrows(IllegalStateException.class, unexecuted::undo);
    }

    @Test
    void interpreterEvaluatesCompositeQueries() {
        FilterExpression expr = FilterExpression.and(
                FilterExpression.nameContains("a"),
                FilterExpression.not(FilterExpression.attendanceAtLeast(90))
        );
        assertTrue(expr.interpret(new FilterExpression.StudentRecord("Alice", 85)));
        assertFalse(expr.interpret(new FilterExpression.StudentRecord("Alice", 95)));
        assertFalse(expr.interpret(new FilterExpression.StudentRecord("Bob", 70)));
    }

    @Test
    void iteratorTraversesReverseAndFiltered() {
        StudentRoster roster = new StudentRoster()
                .add("Alice", 95)
                .add("Bob", 60)
                .add("Carol", 88);

        List<String> reverse = new ArrayList<>();
        Iterator<StudentRoster.Student> rev = roster.reverseIterator();
        while (rev.hasNext()) {
            reverse.add(rev.next().name());
        }
        assertEquals(List.of("Carol", "Bob", "Alice"), reverse);

        List<String> filtered = new ArrayList<>();
        Iterator<StudentRoster.Student> high = roster.minAttendanceIterator(85);
        roster.add("LateJoiner", 99);
        while (high.hasNext()) {
            filtered.add(high.next().name());
        }
        assertEquals(List.of("Alice", "Carol"), filtered);
    }

    @Test
    void mediatorCoordinatesComponents() {
        EditorMediator mediator = new EditorMediator();
        new EditorMediator.Canvas(mediator).addClass("Student");
        assertEquals("class Student {}", mediator.getCodePreview());
        new EditorMediator.Toolbar(mediator).clickClear();
        assertEquals("", mediator.getCodePreview());
        assertEquals(2, mediator.getEventLog().size());
    }

    @Test
    void mementoRestoresPreviousSnapshot() {
        CanvasDocument doc = new CanvasDocument();
        CanvasDocument.History history = new CanvasDocument.History();
        doc.add("A");
        history.push(doc.save());
        doc.add("B");
        doc.restore(history.pop());
        assertEquals(List.of("A"), doc.getItems());
        assertTrue(history.isEmpty());
    }

    @Test
    void observerBroadcastsAndSupportsRemoval() {
        DataSource source = new DataSource();
        DataSource.RunningAverageObserver avg = new DataSource.RunningAverageObserver();
        DataSource.ThresholdAlertObserver alert = new DataSource.ThresholdAlertObserver(50);
        source.addObserver(avg);
        source.addObserver(alert);

        source.publish(20);
        source.publish(80);
        source.removeObserver(alert);
        source.publish(100);

        assertEquals(200.0 / 3.0, avg.getAverage(), 1e-6);
        assertEquals(List.of(80.0), alert.getAlerts());
    }

    @Test
    void stateTransitionsThroughEditorTools() {
        ToolState.EditorContext ctx = new ToolState.EditorContext(new ToolState.ConnectState());
        assertTrue(ctx.click("A").contains("awaiting target"));
        assertTrue(ctx.click("B").contains("Connected A -> B"));
        assertEquals("Select", ctx.getState().name());
    }

    @Test
    void strategySwapsScoringAlgorithms() {
        List<Boolean> sessions = List.of(false, false, true, true);
        ScoringStrategy.AttendanceScorer scorer =
                new ScoringStrategy.AttendanceScorer(new ScoringStrategy.SimplePercentageStrategy());
        assertEquals(50.0, scorer.evaluate(sessions), 1e-6);

        scorer.setStrategy(new ScoringStrategy.WeightedRecentStrategy());
        assertEquals(70.0, scorer.evaluate(sessions), 1e-6);
    }

    @Test
    void templateMethodExportsMultipleFormats() {
        List<DataExporter.Row> rows = List.of(new DataExporter.Row("S1", "Alice", 90.0));
        String csv = new DataExporter.CsvExporter().export(rows);
        String md = new DataExporter.MarkdownExporter().export(rows);
        assertTrue(csv.contains("S1,Alice,90.0"));
        assertTrue(md.contains("| S1 | Alice | 90.0% |"));
    }

    @Test
    void visitorCollectsMetricsAcrossElements() {
        UmlElement.MetricsVisitor visitor = new UmlElement.MetricsVisitor();
        new UmlElement.UmlClass("A", 2).accept(visitor);
        new UmlElement.UmlClass("B", 3).accept(visitor);
        new UmlElement.UmlRelationship("A", "B", "Association").accept(visitor);

        assertEquals(2, visitor.getClassCount());
        assertEquals(1, visitor.getRelationshipCount());
        assertEquals(5, visitor.getTotalFields());
    }
}
