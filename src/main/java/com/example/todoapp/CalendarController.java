package com.example.todoapp;

import java.time.LocalDate;
import java.time.YearMonth;
import java.util.ArrayList;
import java.util.List;

import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestParam;

@Controller
public class CalendarController {

    @GetMapping("/calendar")
    public String calendar(
            @RequestParam(name = "year", required = false) Integer requestedYear,
            @RequestParam(name = "month", required = false) Integer requestedMonth,
            Model model) {
        YearMonth current = YearMonth.now();
        int year = requestedYear == null ? current.getYear() : requestedYear;
        int month = requestedMonth == null ? current.getMonthValue() : requestedMonth;
        YearMonth displayedMonth = YearMonth.of(year, month);
        LocalDate firstDay = displayedMonth.atDay(1);
        LocalDate lastDay = displayedMonth.atEndOfMonth();

        int leadingEmptyDays = firstDay.getDayOfWeek().getValue() % 7;
        int cellCount = ((leadingEmptyDays + displayedMonth.lengthOfMonth() + 6) / 7) * 7;
        List<List<LocalDate>> weeks = new ArrayList<>();
        List<LocalDate> week = new ArrayList<>();
        LocalDate date = firstDay.minusDays(leadingEmptyDays);
        for (int index = 0; index < cellCount; index++) {
            week.add(date.getMonth() == displayedMonth.getMonth() ? date : null);
            date = date.plusDays(1);
            if (week.size() == 7) {
                weeks.add(week);
                week = new ArrayList<>();
            }
        }

        YearMonth previousMonth = displayedMonth.minusMonths(1);
        YearMonth nextMonth = displayedMonth.plusMonths(1);
        model.addAttribute("year", displayedMonth.getYear());
        model.addAttribute("month", displayedMonth.getMonthValue());
        model.addAttribute("firstDay", firstDay);
        model.addAttribute("lastDay", lastDay);
        model.addAttribute("weeks", weeks);
        model.addAttribute("previousMonth", previousMonth);
        model.addAttribute("nextMonth", nextMonth);
        return "calendar";
    }
}
