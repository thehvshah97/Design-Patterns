package com.designpatterns.creational.builder;

import java.util.ArrayList;
import java.util.List;
import java.util.Objects;

/**
 * Immutable UML diagram document constructed step-by-step via a fluent Builder.
 */
public final class DiagramDocument {

    private final String title;
    private final String author;
    private final String theme;
    private final List<String> classes;
    private final List<String> relationships;
    private final boolean showGrid;

    private DiagramDocument(Builder builder) {
        this.title = builder.title;
        this.author = builder.author;
        this.theme = builder.theme;
        this.classes = List.copyOf(builder.classes);
        this.relationships = List.copyOf(builder.relationships);
        this.showGrid = builder.showGrid;
    }

    public String getTitle() {
        return title;
    }

    public String getAuthor() {
        return author;
    }

    public String getTheme() {
        return theme;
    }

    public List<String> getClasses() {
        return classes;
    }

    public List<String> getRelationships() {
        return relationships;
    }

    public boolean isShowGrid() {
        return showGrid;
    }

    public static Builder builder(String title) {
        return new Builder(title);
    }

    @Override
    public String toString() {
        return "DiagramDocument{title='" + title + "', author='" + author + "', theme='" + theme
                + "', showGrid=" + showGrid + ", classes=" + classes
                + ", relationships=" + relationships + "}";
    }

    public static final class Builder {
        private final String title;
        private String author = "Unknown";
        private String theme = "Light";
        private final List<String> classes = new ArrayList<>();
        private final List<String> relationships = new ArrayList<>();
        private boolean showGrid = true;

        private Builder(String title) {
            if (title == null || title.isBlank()) {
                throw new IllegalArgumentException("Diagram title must not be blank");
            }
            this.title = title;
        }

        public Builder author(String author) {
            this.author = Objects.requireNonNull(author, "author must not be null");
            return this;
        }

        public Builder theme(String theme) {
            this.theme = Objects.requireNonNull(theme, "theme must not be null");
            return this;
        }

        public Builder addClass(String className) {
            this.classes.add(Objects.requireNonNull(className, "className must not be null"));
            return this;
        }

        public Builder addRelationship(String from, String to, String type) {
            this.relationships.add(from + " --(" + type + ")--> " + to);
            return this;
        }

        public Builder showGrid(boolean showGrid) {
            this.showGrid = showGrid;
            return this;
        }

        public DiagramDocument build() {
            return new DiagramDocument(this);
        }
    }
}
