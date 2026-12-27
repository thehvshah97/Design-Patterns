package com.designpatterns.structural.adapter;

/**
 * Adaptee simulating a legacy CSV attendance feed with an incompatible API.
 */
public final class LegacyCsvAttendanceSource {

    private final String rawCsv;

    public LegacyCsvAttendanceSource(String rawCsv) {
        this.rawCsv = rawCsv;
    }

    public String[] fetchRows() {
        return rawCsv.strip().split("\\R");
    }
}
