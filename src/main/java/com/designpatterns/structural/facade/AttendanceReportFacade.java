package com.designpatterns.structural.facade;

import java.util.List;
import java.util.Map;

/**
 * Facade providing a simple unified API over roster loading, statistics, and formatting.
 */
public final class AttendanceReportFacade {

    static final class RosterSubsystem {
        List<String> loadStudents() {
            return List.of("Alice", "Bob", "Carol");
        }
    }

    static final class StatisticsSubsystem {
        double computeAttendanceRate(Map<String, Boolean> records) {
            if (records.isEmpty()) {
                return 0.0;
            }
            long present = records.values().stream().filter(Boolean::booleanValue).count();
            return (present * 100.0) / records.size();
        }
    }

    static final class FormatterSubsystem {
        String format(String course, List<String> students, double rate) {
            return String.format("%s Report | Students: %d | Attendance: %.1f%%",
                    course, students.size(), rate);
        }
    }

    private final RosterSubsystem roster = new RosterSubsystem();
    private final StatisticsSubsystem stats = new StatisticsSubsystem();
    private final FormatterSubsystem formatter = new FormatterSubsystem();

    public String generateSummary(String course, Map<String, Boolean> attendanceByStudent) {
        List<String> students = roster.loadStudents();
        double rate = stats.computeAttendanceRate(attendanceByStudent);
        return formatter.format(course, students, rate);
    }
}
