package com.designpatterns.structural.adapter;

import java.util.List;

/**
 * Target interface expected by modern attendance analytics code.
 */
public interface AttendanceProvider {
    record Entry(String studentId, boolean present) {
    }

    List<Entry> loadEntries();
}
