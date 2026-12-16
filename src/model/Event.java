package model;

public class Event {
        private String eventName;
        private String eventDescription;


        public Event(String eventName, String eventDescription) {
            this.eventDescription =   eventDescription;
            this.eventName = eventName;

        }

    public String getEventDescription() {
        return eventDescription;
    }

    public String getEventName() {
        return eventName;

    }

    public void setEventDescription(String eventDescription) {
        this.eventDescription = eventDescription;
    }

    public void setEventName(String eventName) {
        this.eventName = eventName;
    }

    @Override
    public String toString() {
        return "Event{" +
                "eventName='" + eventName + '\'' +
                ", eventDescription='" + eventDescription + '\'' +
                '}';
    }
}
