package repository;

import model.Event;

import java.util.ArrayList;

public class EventRepository {

    private ArrayList<Event> events = new ArrayList<>();

    public void addEvent(Event event) {
        try {
            if (event == null) {
                throw new IllegalArgumentException("Событие не может быть пустым");
            }

            events.add(event);

        } catch (IllegalArgumentException e) {
            System.out.println("Ошибка при добавлении события: " + e.getMessage());
        }
    }

    public void removeEvent(Event event) {
        try {
            if (event == null) {
                throw new IllegalArgumentException("Событие не может быть пустым");
            }

            if (!events.remove(event)) {
                throw new IllegalArgumentException("Такое событие не найдено");
            }

        } catch (IllegalArgumentException e) {
            System.out.println("Ошибка при удалении события: " + e.getMessage());
        }
    }

    public Event findEvent(String eventName) {
        try {
            if (eventName == null || eventName.isBlank()) {
                throw new IllegalArgumentException("Название события не может быть пустым");
            }

            for (Event event : events) {
                if (event.getEventName().equalsIgnoreCase(eventName)) {
                    return event;
                }
            }

            throw new IllegalArgumentException("Событие не найдено: " + eventName);

        } catch (IllegalArgumentException e) {
            System.out.println("Ошибка при поиске события: " + e.getMessage());
            return null;
        }
    }

    public ArrayList<Event> getAllEvents() {
        return new ArrayList<>(events);
    }
}
