package com.designpatterns.structural.adapter;

import com.designpatterns.PatternCategory;
import com.designpatterns.PatternDemo;
import java.util.List;

public final class AdapterDemo implements PatternDemo {

    @Override
    public String name() {
        return "adapter";
    }

    @Override
    public PatternCategory category() {
        return PatternCategory.STRUCTURAL;
    }

    @Override
    public String summary() {
        return "Adapts a legacy CSV string source to the modern AttendanceProvider interface.";
    }

    @Override
    public String run() {
        LegacyCsvAttendanceSource legacy = new LegacyCsvAttendanceSource("S101,P\nS102,A\nS103,P");
        AttendanceProvider provider = new CsvAttendanceAdapter(legacy);
        List<AttendanceProvider.Entry> entries = provider.loadEntries();
        long presentCount = entries.stream().filter(AttendanceProvider.Entry::present).count();
        return "Loaded entries: " + entries + "\nPresent: " + presentCount + "/" + entries.size();
    }

    public static void main(String[] args) {
        System.out.println(new AdapterDemo().run());
    }
}
