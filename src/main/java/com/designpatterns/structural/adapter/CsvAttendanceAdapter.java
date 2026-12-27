package com.designpatterns.structural.adapter;

import java.util.ArrayList;
import java.util.List;

/**
 * Adapter translating {@link LegacyCsvAttendanceSource} rows into {@link AttendanceProvider.Entry} items.
 */
public final class CsvAttendanceAdapter implements AttendanceProvider {

    private final LegacyCsvAttendanceSource legacySource;

    public CsvAttendanceAdapter(LegacyCsvAttendanceSource legacySource) {
        this.legacySource = legacySource;
    }

    @Override
    public List<Entry> loadEntries() {
        List<Entry> entries = new ArrayList<>();
        for (String row : legacySource.fetchRows()) {
            if (row.isBlank()) {
                continue;
            }
            String[] parts = row.split(",");
            if (parts.length == 2) {
                String id = parts[0].trim();
                boolean present = "P".equalsIgnoreCase(parts[1].trim())
                        || "true".equalsIgnoreCase(parts[1].trim());
                entries.add(new Entry(id, present));
            }
        }
        return entries;
    }
}
