package com.designpatterns.behavioral.iterator;

import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.NoSuchElementException;

/**
 * Custom aggregate exposing forward, reverse, and threshold-filtered iterators.
 */
public final class StudentRoster implements Iterable<StudentRoster.Student> {

    public record Student(String name, double attendancePercent) {
    }

    private final List<Student> students = new ArrayList<>();

    public StudentRoster add(String name, double attendancePercent) {
        students.add(new Student(name, attendancePercent));
        return this;
    }

    @Override
    public Iterator<Student> iterator() {
        return List.copyOf(students).iterator();
    }

    public Iterator<Student> reverseIterator() {
        List<Student> snapshot = List.copyOf(students);
        return new Iterator<>() {
            private int index = snapshot.size() - 1;

            @Override
            public boolean hasNext() {
                return index >= 0;
            }

            @Override
            public Student next() {
                if (!hasNext()) {
                    throw new NoSuchElementException();
                }
                return snapshot.get(index--);
            }
        };
    }

    public Iterator<Student> minAttendanceIterator(double threshold) {
        List<Student> snapshot = List.copyOf(students);
        return new Iterator<>() {
            private int cursor = 0;
            private Student nextMatch;

            private void advance() {
                nextMatch = null;
                while (cursor < snapshot.size()) {
                    Student candidate = snapshot.get(cursor++);
                    if (candidate.attendancePercent() >= threshold) {
                        nextMatch = candidate;
                        break;
                    }
                }
            }

            {
                advance();
            }

            @Override
            public boolean hasNext() {
                return nextMatch != null;
            }

            @Override
            public Student next() {
                if (nextMatch == null) {
                    throw new NoSuchElementException();
                }
                Student result = nextMatch;
                advance();
                return result;
            }
        };
    }
}
