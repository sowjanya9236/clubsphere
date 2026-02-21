package com.example.clubsphere.service;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import java.util.List;
import com.example.clubsphere.entity.Event;
import com.example.clubsphere.repository.EventRepository;

@Service
public class EventService {

    @Autowired
    private EventRepository repository;

    // CREATE
    public Event saveEvent(Event event) {
        return repository.save(event);
    }

    // READ ALL
    public List<Event> getAllEvents() {
        return repository.findAll();
    }

    // READ BY ID
    public Event getEventById(Long id) {
        return repository.findById(id)
                .orElseThrow(() -> new RuntimeException("Event not found"));
    }

    // UPDATE
    public Event updateEvent(Long id, Event updatedEvent) {
        Event event = getEventById(id);

        event.setEventName(updatedEvent.getEventName());
        event.setDescription(updatedEvent.getDescription());
        event.setEventDate(updatedEvent.getEventDate());
        event.setVenue(updatedEvent.getVenue());
        event.setTargetParticipants(updatedEvent.getTargetParticipants());
        event.setContactInfo(updatedEvent.getContactInfo());

        return repository.save(event);
    }

    // DELETE
    public void deleteEvent(Long id) {
        repository.deleteById(id);
    }
}