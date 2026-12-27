package com.designpatterns.creational.abstractfactory;

import com.designpatterns.PatternCategory;
import com.designpatterns.PatternDemo;

public final class AbstractFactoryDemo implements PatternDemo {

    @Override
    public String name() {
        return "abstract-factory";
    }

    @Override
    public PatternCategory category() {
        return PatternCategory.CREATIONAL;
    }

    @Override
    public String summary() {
        return "Produces families of related UI components (Light vs Dark theme) without concrete coupling.";
    }

    public String renderToolbar(UiThemeFactory factory) {
        Button runButton = factory.createButton();
        Panel panel = factory.createPanel();
        return panel.render(runButton.render("Run"));
    }

    @Override
    public String run() {
        return "Light: " + renderToolbar(new LightThemeFactory())
                + "\nDark:  " + renderToolbar(new DarkThemeFactory());
    }

    public static void main(String[] args) {
        System.out.println(new AbstractFactoryDemo().run());
    }
}
