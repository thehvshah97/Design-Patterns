package com.designpatterns.creational.abstractfactory;

public final class DarkThemeFactory implements UiThemeFactory {

    @Override
    public String themeName() {
        return "Dark";
    }

    @Override
    public Button createButton() {
        return label -> "[DarkButton: " + label + " (bg=#1E1E1E, fg=#F0F0F0)]";
    }

    @Override
    public Panel createPanel() {
        return body -> "<DarkPanel bg=\"#121212\">" + body + "</DarkPanel>";
    }
}
