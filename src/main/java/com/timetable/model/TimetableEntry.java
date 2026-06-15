package com.timetable.model;

public class TimetableEntry {
    private TimeSlot timeSlot;
    private Subject subject;

    public TimetableEntry(TimeSlot timeSlot, Subject subject) {
        this.timeSlot = timeSlot;
        this.subject = subject;
    }

    public TimeSlot getTimeSlot() { return timeSlot; }
    public Subject getSubject() { return subject; }
}
