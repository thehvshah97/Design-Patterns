package com.designpatterns.architectural.blackboard;

import java.util.ArrayList;
import java.util.List;
import java.util.regex.Pattern;

/**
 * Shared Blackboard storing diagram facts inspected and enriched by independent knowledge sources.
 */
public final class Blackboard {

    public interface KnowledgeSource {
        void analyze(Blackboard blackboard);
    }

    private final List<String> classes = new ArrayList<>();
    private final List<String> relationships = new ArrayList<>();
    private final List<String> insights = new ArrayList<>();

    public void addClass(String className) {
        classes.add(className);
    }

    public void addRelationship(String description) {
        relationships.add(description);
    }

    public void addInsight(String insight) {
        insights.add(insight);
    }

    public List<String> getClasses() {
        return List.copyOf(classes);
    }

    public List<String> getRelationships() {
        return List.copyOf(relationships);
    }

    public List<String> getInsights() {
        return List.copyOf(insights);
    }

    public static final class OrphanClassDetector implements KnowledgeSource {
        @Override
        public void analyze(Blackboard bb) {
            for (String cls : bb.getClasses()) {
                Pattern tokenPattern = Pattern.compile("\\b" + Pattern.quote(cls) + "\\b");
                boolean referenced = bb.getRelationships().stream()
                        .anyMatch(r -> tokenPattern.matcher(r).find());
                if (!referenced) {
                    bb.addInsight("Orphan class: " + cls);
                }
            }
        }
    }

    public static final class SummaryGenerator implements KnowledgeSource {
        @Override
        public void analyze(Blackboard bb) {
            bb.addInsight(String.format("Model has %d classes and %d relationships",
                    bb.getClasses().size(), bb.getRelationships().size()));
        }
    }

    public static final class Controller {
        private final Blackboard blackboard;
        private final List<KnowledgeSource> sources;

        public Controller(Blackboard blackboard, List<KnowledgeSource> sources) {
            this.blackboard = blackboard;
            this.sources = List.copyOf(sources);
        }

        public void runAll() {
            for (KnowledgeSource source : sources) {
                source.analyze(blackboard);
            }
        }
    }
}
