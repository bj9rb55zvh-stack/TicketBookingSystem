/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package ticketbookingsystem;

import java.util.ArrayList;

public class EventManager {
    private ArrayList<Event> events;

    public EventManager() {
        events = new ArrayList<>();
    }

    public void addEvent(Event event) {
        events.add(event);
    }

    public ArrayList<Event> getAllEvents() {
        return events;
    }

    public Event findEventById(String eventId) {
        for (Event event : events) {
            if (event.getEventId().equalsIgnoreCase(eventId)) {
                return event;
            }
        }
        return null;
    }

    public boolean removeEvent(String eventId) {
        Event event = findEventById(eventId);
        if (event != null) {
            events.remove(event);
            return true;
        }
        return false;
    }

    public boolean updateEventPrice(String eventId, double newPrice) {
        Event event = findEventById(eventId);
        if (event != null) {
            event.setPrice(newPrice);
            return true;
        }
        return false;
    }

    public void showAllEvents() {
        if (events.isEmpty()) {
            System.out.println("No events available.");
            return;
        }

        for (Event event : events) {
            System.out.println(event);
        }
    }
}
