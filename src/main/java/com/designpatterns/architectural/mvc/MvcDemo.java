package com.designpatterns.architectural.mvc;

import com.designpatterns.PatternCategory;
import com.designpatterns.PatternDemo;

public final class MvcDemo implements PatternDemo {

    @Override
    public String name() {
        return "mvc";
    }

    @Override
    public PatternCategory category() {
        return PatternCategory.ARCHITECTURAL;
    }

    @Override
    public String summary() {
        return "Separates attendance data (Model), rendering (View), and input handling (Controller).";
    }

    @Override
    public String run() {
        AttendanceMvc.AttendanceModel model = new AttendanceMvc.AttendanceModel();
        AttendanceMvc.AttendanceView view = new AttendanceMvc.AttendanceView();
        AttendanceMvc.AttendanceController controller = new AttendanceMvc.AttendanceController(model, view);

        controller.mark("Alice", true);
        controller.mark("Bob", false);
        controller.mark("Carol", true);
        controller.mark("Dan", true);

        return controller.renderView();
    }

    public static void main(String[] args) {
        System.out.println(new MvcDemo().run());
    }
}
