package com.designpatterns.architectural.mvc;

import java.util.Collections;
import java.util.LinkedHashMap;
import java.util.Map;

/**
 * Model-View-Controller implementation for classroom attendance tracking.
 */
public final class AttendanceMvc {

    public static final class AttendanceModel {
        private final Map<String, Boolean> records = new LinkedHashMap<>();

        public void setAttendance(String student, boolean present) {
            records.put(student, present);
        }

        public Map<String, Boolean> getRecords() {
            return Collections.unmodifiableMap(new LinkedHashMap<>(records));
        }

        public double getPresentPercentage() {
            if (records.isEmpty()) {
                return 0.0;
            }
            long present = records.values().stream().filter(Boolean::booleanValue).count();
            return (present * 100.0) / records.size();
        }
    }

    public static final class AttendanceView {
        public String render(Map<String, Boolean> records, double presentPercentage) {
            StringBuilder sb = new StringBuilder();
            records.forEach((student, present) ->
                    sb.append(student).append(": ").append(present ? "Present" : "Absent").append('\n'));
            sb.append(String.format("Attendance Rate: %.1f%%", presentPercentage));
            return sb.toString();
        }
    }

    public static final class AttendanceController {
        private final AttendanceModel model;
        private final AttendanceView view;

        public AttendanceController(AttendanceModel model, AttendanceView view) {
            this.model = model;
            this.view = view;
        }

        public void mark(String student, boolean present) {
            model.setAttendance(student, present);
        }

        public String renderView() {
            return view.render(model.getRecords(), model.getPresentPercentage());
        }
    }
}
