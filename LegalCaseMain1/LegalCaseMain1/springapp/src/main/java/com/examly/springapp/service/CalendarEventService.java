package com.examly.springapp.service;

import com.examly.springapp.exception.ResourceNotFoundException;
import com.examly.springapp.model.CalendarEvent;
import com.examly.springapp.repository.CalendarEventRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class CalendarEventService {

    @Autowired
    private CalendarEventRepository calendarEventRepository;

    public CalendarEvent create(CalendarEvent event) {
        return calendarEventRepository.save(event);
    }

    public List<CalendarEvent> getAll() {
        return calendarEventRepository.findAll();
    }

    public CalendarEvent getById(Long id) {
        return calendarEventRepository.findById(id)
                .orElseThrow(() -> new ResourceNotFoundException("Event not found with ID " + id));
    }

    public CalendarEvent update(Long id, CalendarEvent updated) {
        CalendarEvent event = getById(id);
        event.setTitle(updated.getTitle());
        event.setDescription(updated.getDescription());
        event.setEventDateTime(updated.getEventDateTime());
        event.setCaseRef(updated.getCaseRef());
        return calendarEventRepository.save(event);
    }

    public void delete(Long id) {
        calendarEventRepository.delete(getById(id));
    }
}
