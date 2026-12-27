package com.designpatterns.behavioral.command;

import com.designpatterns.PatternCategory;
import com.designpatterns.PatternDemo;

public final class CommandDemo implements PatternDemo {

    @Override
    public String name() {
        return "command";
    }

    @Override
    public PatternCategory category() {
        return PatternCategory.BEHAVIORAL;
    }

    @Override
    public String summary() {
        return "Encapsulates diagram edits as undoable/redoable command objects.";
    }

    @Override
    public String run() {
        EditorCommand.CanvasModel canvas = new EditorCommand.CanvasModel();
        EditorCommand.CommandManager manager = new EditorCommand.CommandManager();

        manager.execute(new EditorCommand.AddElementCommand(canvas, "Student", new EditorCommand.Point(10, 20)));
        manager.execute(new EditorCommand.MoveElementCommand(canvas, "Student", new EditorCommand.Point(50, 80)));
        String afterMove = canvas.snapshot().toString();

        manager.undo();
        String afterUndo = canvas.snapshot().toString();

        manager.redo();
        String afterRedo = canvas.snapshot().toString();

        return "After move: " + afterMove + "\nAfter undo: " + afterUndo + "\nAfter redo: " + afterRedo;
    }

    public static void main(String[] args) {
        System.out.println(new CommandDemo().run());
    }
}
