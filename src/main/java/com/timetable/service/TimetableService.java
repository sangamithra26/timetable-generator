package com.timetable.service;

import com.timetable.model.Subject;
import com.timetable.model.TimeSlot;
import com.timetable.model.TimetableEntry;
import org.springframework.stereotype.Service;

import java.util.*;

@Service
public class TimetableService {

    private final String[] DAYS = {"Monday", "Tuesday", "Wednesday", "Thursday", "Friday"};
    private final String[] TIMES = {"9:00 AM", "10:00 AM", "11:00 AM", "12:00 PM", "2:00 PM", "3:00 PM"};

    public List<TimetableEntry> generate(List<Subject> subjects) {
        List<TimeSlot> allSlots = new ArrayList<>();
        for (String day : DAYS) {
            for (String time : TIMES) {
                allSlots.add(new TimeSlot(day, time));
            }
        }

        List<TimetableEntry> result = new ArrayList<>();
        Set<String> usedSlots = new HashSet<>();
        Set<String> usedTeacherSlots = new HashSet<>();

        for (Subject subject : subjects) {
            int assigned = 0;
            for (TimeSlot slot : allSlots) {
                if (assigned >= subject.getHoursPerWeek()) break;

                String slotKey = slot.toString();
                String teacherKey = subject.getTeacherName() + "_" + slotKey;

                if (!usedSlots.contains(slotKey) && !usedTeacherSlots.contains(teacherKey)) {
                    result.add(new TimetableEntry(slot, subject));
                    usedSlots.add(slotKey);
                    usedTeacherSlots.add(teacherKey);
                    assigned++;
                }
            }
        }
        return result;
    }
}
