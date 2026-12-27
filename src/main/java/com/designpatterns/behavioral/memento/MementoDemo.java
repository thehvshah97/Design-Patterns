package com.designpatterns.behavioral.memento;

import com.designpatterns.PatternCategory;
import com.designpatterns.PatternDemo;

public final class MementoDemo implements PatternDemo {

    @Override
    public String name() {
        return "memento";
    }

    @Override
    public PatternCategory category() {
        return PatternCategory.BEHAVIORAL;
    }

    @Override
    public String summary() {
        return "Saves and restores opaque document snapshots without exposing internal state.";
    }

    @Override
    public String run() {
        CanvasDocument doc = new CanvasDocument();
        CanvasDocument.History history = new CanvasDocument.History();

        doc.add("ClassA");
        history.push(doc.save());

        doc.add("ClassB");
        doc.add("ClassC");
        String edited = doc.getItems().toString();

        doc.restore(history.pop());
        return "Edited state:   " + edited + "\nRestored state: " + doc.getItems();
    }

    public static void main(String[] args) {
        System.out.println(new MementoDemo().run());
    }
}
