package com.examly.springapp.controller;

import com.examly.springapp.model.CalendarEvent;
import com.examly.springapp.service.CalendarEventService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.*;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/calendar")
@CrossOrigin
public class CalendarController {

    @Autowired
    private CalendarEventService calendarService;

    @PostMapping
    public ResponseEntity<CalendarEvent> create(@RequestBody CalendarEvent event) {
        return new ResponseEntity<>(calendarService.create(event), HttpStatus.CREATED);
    }

    @GetMapping
    public ResponseEntity<List<CalendarEvent>> getAll() {
        return ResponseEntity.ok(calendarService.getAll());
    }

    @GetMapping("/{id}")
    public ResponseEntity<CalendarEvent> getById(@PathVariable Long id) {
        return ResponseEntity.ok(calendarService.getById(id));
    }

    @PutMapping("/{id}")
    public ResponseEntity<CalendarEvent> update(@PathVariable Long id, @RequestBody CalendarEvent updated) {
        return ResponseEntity.ok(calendarService.update(id, updated));
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<Void> delete(@PathVariable Long id) {
        calendarService.delete(id);
        return ResponseEntity.noContent().build();
    }
}
