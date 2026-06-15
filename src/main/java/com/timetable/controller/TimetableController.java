package com.timetable.controller;

import com.timetable.model.Subject;
import com.timetable.model.TimetableEntry;
import com.timetable.service.TimetableService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.*;

import java.util.ArrayList;
import java.util.List;

@Controller
public class TimetableController {

    @Autowired
    private TimetableService timetableService;

    @GetMapping("/")
    public String index() {
        return "index";
    }

    @PostMapping("/generate")
    public String generate(
            @RequestParam List<String> subjectNames,
            @RequestParam List<String> teacherNames,
            @RequestParam List<Integer> hours,
            Model model) {

        List<Subject> subjects = new ArrayList<>();
        for (int i = 0; i < subjectNames.size(); i++) {
            if (!subjectNames.get(i).isEmpty()) {
                subjects.add(new Subject(subjectNames.get(i), teacherNames.get(i), hours.get(i)));
            }
        }

        List<TimetableEntry> timetable = timetableService.generate(subjects);
        model.addAttribute("timetable", timetable);
        model.addAttribute("days", new String[]{"Monday", "Tuesday", "Wednesday", "Thursday", "Friday"});
        model.addAttribute("times", new String[]{"9:00 AM", "10:00 AM", "11:00 AM", "12:00 PM", "2:00 PM", "3:00 PM"});
        return "result";
    }
}
