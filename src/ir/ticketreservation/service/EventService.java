//When creating or updating an event:
//• Title must not be empty.
//• Capacity cannot be negative.
//• Ticket price cannot be negative.
//Cancel Event
//When cancelling an event:
//• Change the event status to CANCELLED.
//• Existing reservations must remain unchanged.
//• No new reservations can be created for a cancelled event.
package ir.ticketreservation.service;


import ir.ticketreservation.enums.EventStatus;
import ir.ticketreservation.exception.EventCancelledException;
import ir.ticketreservation.exception.EventNotFoundException;
import ir.ticketreservation.exception.InvalidDataException;
import ir.ticketreservation.model.EventModel;
import ir.ticketreservation.repository.Event;
import ir.ticketreservation.repository.EventRepository;

import java.util.List;

public class EventService {
    private final EventRepository eventRepository = new Event();


    public void createEvent(EventModel eventmodel) {
        if (eventmodel.getTitle() == null) {
            throw new EventNotFoundException("Title is null");
        }
        if (eventmodel.getCapacity() < 0) {
            throw new InvalidDataException();
        }
        if (eventmodel.getTicketPrice() < 0) {
            throw new InvalidDataException();
        }
    }

    public void updateEvent(EventModel eventmodel) {
        if (eventRepository.findById(eventmodel.getId()) == null) {
            throw new EventNotFoundException("Event not found");
        }
        if (eventmodel.getTitle() == null) {
            throw new EventNotFoundException("Title is null");
        }
        if (eventmodel.getCapacity() < 0) {
            throw new InvalidDataException();
        }
        if (eventmodel.getTicketPrice() < 0) {
            throw new InvalidDataException();
        }
        eventRepository.update(eventmodel);
    }


    public void cancelEvent(EventModel eventmodel) {
        eventRepository.findById(eventmodel.getId());
        if (eventmodel.getId() < 0) {
            throw new EventNotFoundException("Event id is negative");
        } else {
            eventmodel.setStatus(EventStatus.CANCELLED);
            eventRepository.update(eventmodel);
            throw new EventCancelledException();
        }
    }

    public EventModel findById(int id) {
        return eventRepository.findById(id);
    }

    public List<EventModel> findAll() {
        return eventRepository.findAll();
    }
}


