package com.designpatterns.creational.abstractfactory;

public final class LightThemeFactory implements UiThemeFactory {

    @Override
    public String themeName() {
        return "Light";
    }

    @Override
    public Button createButton() {
        return label -> "[LightButton: " + label + " (bg=#FFFFFF, fg=#111111)]";
    }

    @Override
    public Panel createPanel() {
        return body -> "<LightPanel bg=\"#F5F5F5\">" + body + "</LightPanel>";
    }
}
