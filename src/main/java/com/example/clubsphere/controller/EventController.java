package com.example.clubsphere.controller;
import com.example.clubsphere.entity.Event;
import com.example.clubsphere.service.EventService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/club-events")
public class EventController {

    @Autowired
    private EventService eventService;

    // CREATE
    @PostMapping
    public Event createClubEvent(@RequestBody Event clubEvent) {
        return eventService.saveEvent(clubEvent);
    }

    // READ
    @GetMapping
    public List<Event> getAllEvents() {
        return eventService.getAllEvents();
    }

    // UPDATE
    @PutMapping("/{id}")
    public Event updateClubEvent(@PathVariable Long id,
                                 @RequestBody Event updatedEvent) {
        return eventService.updateEvent(id, updatedEvent);
    }

    // DELETE
    @DeleteMapping("/{id}")
    public String deleteClubEvent(@PathVariable Long id) {
        eventService.deleteEvent(id);
        return "Event deleted successfully!";
    }
}