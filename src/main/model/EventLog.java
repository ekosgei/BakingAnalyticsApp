package model;

import java.util.ArrayList;
import java.util.Collection;
import java.util.Iterator;

// Represents a collection of events occured while the Baking Analytics App was running
// Utilizes the Singelton Design Pattern

public class EventLog implements Iterable<Event> {

    
    private static EventLog theLog;
    private Collection<Event> events;

    /**
     * EFFECTS: Creates an Event Log with no Events added to it. 
     *          Is private to prevent external construction.
     *         (Singleton Design Pattern).
     */
    private EventLog() {
        events = new ArrayList<Event>();
    }

    /**
     *EFFECTS:  Gets an instance of EventLog - creates it
     * if it doesn't already exist.
     * (Singleton Design Pattern)
     * 
     * @return instance of EventLog
     */
    public static EventLog getInstance() {
        if (theLog == null) {
            theLog = new EventLog();
        }
        return theLog;
    }

    /**
     * EFFECTS: Adds an event to the event log.
     * 
     */
    public void logEvent(Event e) {
        events.add(e);
    }

    /**
     * EFFECTS: Clears the event log and logs the event.
     */
    public void clear() {
        events.clear();
        logEvent(new Event("Event log cleared."));
    }

    
    @Override
    public Iterator<Event> iterator() {
        return events.iterator();
    }

}
