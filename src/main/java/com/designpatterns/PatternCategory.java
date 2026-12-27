package com.designpatterns;

/**
 * Classification of design patterns included in this catalog.
 */
public enum PatternCategory {
    CREATIONAL("Creational"),
    STRUCTURAL("Structural"),
    BEHAVIORAL("Behavioral"),
    ARCHITECTURAL("Architectural");

    private final String displayName;

    PatternCategory(String displayName) {
        this.displayName = displayName;
    }

    public String getDisplayName() {
        return displayName;
    }
}
