package com.designpatterns.behavioral.memento;

import java.util.ArrayDeque;
import java.util.ArrayList;
import java.util.Deque;
import java.util.List;

/**
 * Originator capturing and restoring immutable snapshots of a diagram document.
 */
public final class CanvasDocument {

    public static final class Snapshot {
        private final List<String> items;

        private Snapshot(List<String> items) {
            this.items = List.copyOf(items);
        }
    }

    public static final class History {
        private final Deque<Snapshot> snapshots = new ArrayDeque<>();

        public void push(Snapshot snapshot) {
            snapshots.push(snapshot);
        }

        public Snapshot pop() {
            if (snapshots.isEmpty()) {
                throw new IllegalStateException("No snapshots available");
            }
            return snapshots.pop();
        }

        public boolean isEmpty() {
            return snapshots.isEmpty();
        }
    }

    private final List<String> items = new ArrayList<>();

    public void add(String item) {
        items.add(item);
    }

    public List<String> getItems() {
        return List.copyOf(items);
    }

    public Snapshot save() {
        return new Snapshot(items);
    }

    public void restore(Snapshot snapshot) {
        items.clear();
        items.addAll(snapshot.items);
    }
}
