package com.timetable.model;

public class Subject {
    private String name;
    private String teacherName;
    private int hoursPerWeek;

    public Subject(String name, String teacherName, int hoursPerWeek) {
        this.name = name;
        this.teacherName = teacherName;
        this.hoursPerWeek = hoursPerWeek;
    }

    public String getName() { return name; }
    public String getTeacherName() { return teacherName; }
    public int getHoursPerWeek() { return hoursPerWeek; }
}
