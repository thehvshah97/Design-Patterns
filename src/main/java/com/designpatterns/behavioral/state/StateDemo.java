package com.designpatterns.behavioral.state;

import com.designpatterns.PatternCategory;
import com.designpatterns.PatternDemo;

public final class StateDemo implements PatternDemo {

    @Override
    public String name() {
        return "state";
    }

    @Override
    public PatternCategory category() {
        return PatternCategory.BEHAVIORAL;
    }

    @Override
    public String summary() {
        return "Alters editor click behavior dynamically based on active ToolState.";
    }

    @Override
    public String run() {
        ToolState.EditorContext editor = new ToolState.EditorContext(new ToolState.DrawClassState());
        String step1 = editor.click("Student");
        editor.setState(new ToolState.ConnectState());
        String step2 = editor.click("Classroom");
        String step3 = editor.click("Student");
        return step1 + "\n" + step2 + "\n" + step3;
    }

    public static void main(String[] args) {
        System.out.println(new StateDemo().run());
    }
}
