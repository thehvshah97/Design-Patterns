package com.designpatterns;

import com.designpatterns.architectural.blackboard.BlackboardDemo;
import com.designpatterns.architectural.mvc.MvcDemo;
import com.designpatterns.behavioral.chainofresponsibility.ChainOfResponsibilityDemo;
import com.designpatterns.behavioral.command.CommandDemo;
import com.designpatterns.behavioral.interpreter.InterpreterDemo;
import com.designpatterns.behavioral.iterator.IteratorDemo;
import com.designpatterns.behavioral.mediator.MediatorDemo;
import com.designpatterns.behavioral.memento.MementoDemo;
import com.designpatterns.behavioral.observer.ObserverDemo;
import com.designpatterns.behavioral.state.StateDemo;
import com.designpatterns.behavioral.strategy.StrategyDemo;
import com.designpatterns.behavioral.templatemethod.TemplateMethodDemo;
import com.designpatterns.behavioral.visitor.VisitorDemo;
import com.designpatterns.creational.abstractfactory.AbstractFactoryDemo;
import com.designpatterns.creational.builder.BuilderDemo;
import com.designpatterns.creational.factorymethod.FactoryMethodDemo;
import com.designpatterns.creational.prototype.PrototypeDemo;
import com.designpatterns.creational.singleton.SingletonDemo;
import com.designpatterns.structural.adapter.AdapterDemo;
import com.designpatterns.structural.bridge.BridgeDemo;
import com.designpatterns.structural.composite.CompositeDemo;
import com.designpatterns.structural.decorator.DecoratorDemo;
import com.designpatterns.structural.facade.FacadeDemo;
import com.designpatterns.structural.flyweight.FlyweightDemo;
import com.designpatterns.structural.proxy.ProxyDemo;
import java.util.List;
import java.util.Locale;
import java.util.Optional;

/**
 * CLI entry point to list or run any of the 25 design pattern demonstrations.
 */
public final class Main {

    private static final List<PatternDemo> DEMOS = List.of(
            // Creational (5)
            new SingletonDemo(),
            new FactoryMethodDemo(),
            new AbstractFactoryDemo(),
            new BuilderDemo(),
            new PrototypeDemo(),
            // Structural (7)
            new AdapterDemo(),
            new BridgeDemo(),
            new CompositeDemo(),
            new DecoratorDemo(),
            new FacadeDemo(),
            new FlyweightDemo(),
            new ProxyDemo(),
            // Behavioral (11)
            new ChainOfResponsibilityDemo(),
            new CommandDemo(),
            new InterpreterDemo(),
            new IteratorDemo(),
            new MediatorDemo(),
            new MementoDemo(),
            new ObserverDemo(),
            new StateDemo(),
            new StrategyDemo(),
            new TemplateMethodDemo(),
            new VisitorDemo(),
            // Architectural (2)
            new BlackboardDemo(),
            new MvcDemo()
    );

    private Main() {
    }

    public static List<PatternDemo> allDemos() {
        return DEMOS;
    }

    public static Optional<PatternDemo> findDemo(String name) {
        String normalized = name.toLowerCase(Locale.ROOT).trim();
        return DEMOS.stream().filter(d -> d.name().equals(normalized)).findFirst();
    }

    public static String formatList() {
        StringBuilder sb = new StringBuilder();
        PatternCategory current = null;
        for (PatternDemo demo : DEMOS) {
            if (demo.category() != current) {
                current = demo.category();
                if (!sb.isEmpty()) {
                    sb.append('\n');
                }
                sb.append(current.getDisplayName()).append(":\n");
            }
            sb.append(String.format("  - %-25s %s%n", demo.name(), demo.summary()));
        }
        return sb.toString();
    }

    public static String runDemo(PatternDemo demo) {
        return String.format("=== %s [%s] ===%n%s%n%s%n",
                demo.name(), demo.category().getDisplayName(), demo.summary(), demo.run());
    }

    public static void main(String[] args) {
        if (args.length == 0 || "--all".equals(args[0])) {
            for (PatternDemo demo : DEMOS) {
                System.out.println(runDemo(demo));
            }
            return;
        }

        if ("--list".equals(args[0])) {
            System.out.print(formatList());
            return;
        }

        if ("--category".equals(args[0])) {
            if (args.length < 2) {
                System.err.println("Missing category name.");
                System.err.println("Valid categories: creational, structural, behavioral, architectural");
                System.exit(1);
            }
            String target = args[1].toUpperCase(Locale.ROOT);
            List<PatternDemo> filtered = DEMOS.stream()
                    .filter(d -> d.category().name().equals(target))
                    .toList();
            if (filtered.isEmpty()) {
                System.err.println("Unknown category: " + args[1]);
                System.err.println("Valid categories: creational, structural, behavioral, architectural");
                System.exit(1);
            }
            for (PatternDemo demo : filtered) {
                System.out.println(runDemo(demo));
            }
            return;
        }

        Optional<PatternDemo> match = findDemo(args[0]);
        if (match.isPresent()) {
            System.out.print(runDemo(match.get()));
        } else {
            System.err.println("Unknown pattern: " + args[0]);
            System.err.println("Run with --list to see available patterns.");
            System.exit(1);
        }
    }
}
