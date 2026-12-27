package com.designpatterns;

/**
 * Common contract implemented by every runnable design pattern demonstration.
 */
public interface PatternDemo {

    /** Short canonical name used in CLI lookup (e.g., "singleton"). */
    String name();

    /** Category of the design pattern. */
    PatternCategory category();

    /** One-sentence description of the pattern's intent. */
    String summary();

    /** Runs the working example and returns a readable output summary. */
    String run();
}
