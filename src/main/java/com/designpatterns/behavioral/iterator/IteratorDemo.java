package com.designpatterns.behavioral.iterator;

import com.designpatterns.PatternCategory;
import com.designpatterns.PatternDemo;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;

public final class IteratorDemo implements PatternDemo {

    @Override
    public String name() {
        return "iterator";
    }

    @Override
    public PatternCategory category() {
        return PatternCategory.BEHAVIORAL;
    }

    @Override
    public String summary() {
        return "Traverses a StudentRoster sequentially, in reverse, or filtered by attendance threshold.";
    }

    private static List<String> names(Iterator<StudentRoster.Student> it) {
        List<String> result = new ArrayList<>();
        while (it.hasNext()) {
            result.add(it.next().name());
        }
        return result;
    }

    @Override
    public String run() {
        StudentRoster roster = new StudentRoster()
                .add("Alice", 95)
                .add("Bob", 60)
                .add("Carol", 88);

        return "Forward:  " + names(roster.iterator())
                + "\nReverse:  " + names(roster.reverseIterator())
                + "\n>= 80%:   " + names(roster.minAttendanceIterator(80));
    }

    public static void main(String[] args) {
        System.out.println(new IteratorDemo().run());
    }
}
