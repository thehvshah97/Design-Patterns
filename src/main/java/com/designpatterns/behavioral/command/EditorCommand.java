package com.designpatterns.behavioral.command;

import java.util.ArrayDeque;
import java.util.Deque;
import java.util.LinkedHashMap;
import java.util.Map;

/**
 * Command interface supporting execute and undo operations on a diagram canvas.
 */
public interface EditorCommand {
    void execute();

    void undo();

    record Point(int x, int y) {
    }

    final class CanvasModel {
        private final Map<String, Point> elements = new LinkedHashMap<>();

        public void put(String name, Point position) {
            elements.put(name, position);
        }

        public void remove(String name) {
            elements.remove(name);
        }

        public Point get(String name) {
            return elements.get(name);
        }

        public Map<String, Point> snapshot() {
            return Map.copyOf(elements);
        }
    }

    final class AddElementCommand implements EditorCommand {
        private final CanvasModel canvas;
        private final String name;
        private final Point position;

        public AddElementCommand(CanvasModel canvas, String name, Point position) {
            this.canvas = canvas;
            this.name = name;
            this.position = position;
        }

        @Override
        public void execute() {
            canvas.put(name, position);
        }

        @Override
        public void undo() {
            canvas.remove(name);
        }
    }

    final class MoveElementCommand implements EditorCommand {
        private final CanvasModel canvas;
        private final String name;
        private final Point target;
        private Point previous;

        public MoveElementCommand(CanvasModel canvas, String name, Point target) {
            this.canvas = canvas;
            this.name = name;
            this.target = target;
        }

        @Override
        public void execute() {
            previous = canvas.get(name);
            if (previous == null) {
                throw new IllegalStateException("Element not found: " + name);
            }
            canvas.put(name, target);
        }

        @Override
        public void undo() {
            if (previous == null) {
                throw new IllegalStateException("Cannot undo before execute() has been called");
            }
            canvas.put(name, previous);
        }
    }

    final class CommandManager {
        private final Deque<EditorCommand> undoStack = new ArrayDeque<>();
        private final Deque<EditorCommand> redoStack = new ArrayDeque<>();

        public void execute(EditorCommand command) {
            command.execute();
            undoStack.push(command);
            redoStack.clear();
        }

        public boolean undo() {
            if (undoStack.isEmpty()) {
                return false;
            }
            EditorCommand command = undoStack.pop();
            command.undo();
            redoStack.push(command);
            return true;
        }

        public boolean redo() {
            if (redoStack.isEmpty()) {
                return false;
            }
            EditorCommand command = redoStack.pop();
            command.execute();
            undoStack.push(command);
            return true;
        }
    }
}
