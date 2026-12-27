package com.designpatterns.behavioral.mediator;

import java.util.ArrayList;
import java.util.List;

/**
 * Mediator coordinating communication between editor UI components without direct coupling.
 */
public final class EditorMediator {

    private final List<String> events = new ArrayList<>();
    private final List<String> classes = new ArrayList<>();
    private String status = "Ready";
    private String codePreview = "";

    public void notify(String sender, String event, String payload) {
        events.add(sender + ":" + event + "(" + payload + ")");
        switch (event) {
            case "ADD_CLASS" -> {
                classes.add(payload);
                codePreview = classes.stream()
                        .map(c -> "class " + c + " {}")
                        .reduce((a, b) -> a + "\n" + b)
                        .orElse("");
                status = "Added class " + payload;
            }
            case "CLEAR" -> {
                classes.clear();
                codePreview = "";
                status = "Cleared diagram";
            }
            default -> status = "Unhandled event: " + event;
        }
    }

    public String getStatus() {
        return status;
    }

    public String getCodePreview() {
        return codePreview;
    }

    public List<String> getEventLog() {
        return List.copyOf(events);
    }

    public static final class Toolbar {
        private final EditorMediator mediator;

        public Toolbar(EditorMediator mediator) {
            this.mediator = mediator;
        }

        public void clickClear() {
            mediator.notify("Toolbar", "CLEAR", "");
        }
    }

    public static final class Canvas {
        private final EditorMediator mediator;

        public Canvas(EditorMediator mediator) {
            this.mediator = mediator;
        }

        public void addClass(String className) {
            mediator.notify("Canvas", "ADD_CLASS", className);
        }
    }
}
