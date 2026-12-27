package com.designpatterns.behavioral.mediator;

import com.designpatterns.PatternCategory;
import com.designpatterns.PatternDemo;

public final class MediatorDemo implements PatternDemo {

    @Override
    public String name() {
        return "mediator";
    }

    @Override
    public PatternCategory category() {
        return PatternCategory.BEHAVIORAL;
    }

    @Override
    public String summary() {
        return "Centralizes interactions between Canvas, Toolbar, status bar, and code preview.";
    }

    @Override
    public String run() {
        EditorMediator mediator = new EditorMediator();
        EditorMediator.Canvas canvas = new EditorMediator.Canvas(mediator);
        EditorMediator.Toolbar toolbar = new EditorMediator.Toolbar(mediator);

        canvas.addClass("Order");
        canvas.addClass("Invoice");
        String statusBeforeClear = mediator.getStatus();
        String codeBeforeClear = mediator.getCodePreview().replace('\n', ' ');
        toolbar.clickClear();

        return "Before clear: status='" + statusBeforeClear + "', code='" + codeBeforeClear + "'"
                + "\nAfter clear:  status='" + mediator.getStatus() + "', events=" + mediator.getEventLog();
    }

    public static void main(String[] args) {
        System.out.println(new MediatorDemo().run());
    }
}
