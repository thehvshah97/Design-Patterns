package com.designpatterns.creational.abstractfactory;

/**
 * Abstract Factory producing families of matching UI widgets for a theme.
 */
public interface UiThemeFactory {
    String themeName();

    Button createButton();

    Panel createPanel();
}
