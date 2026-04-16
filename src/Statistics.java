import java.util.HashMap;
import java.util.Map;

public class Statistics {
    private int totalEvents;
    private int criticalEvents;
    private Map<String, Integer> eventsBySource;
    private Map<EventType, Integer> eventsByType;

    public Statistics() {
        this.totalEvents = 0;
        this.criticalEvents = 0;
        this.eventsBySource = new HashMap<>();
        this.eventsByType = new HashMap<>();
    }

    public void record(BuildingEvent event) {
        totalEvents++;

        if (event.isCritical()) {
            criticalEvents++;
        }

        eventsBySource.put(event.getSource(), eventsBySource.getOrDefault(event.getSource(), 0) + 1);
        eventsByType.put(event.getType(), eventsByType.getOrDefault(event.getType(), 0) + 1);
    }

    public void printReport() {
        String printSources = "";
        String printTypes = "";

        for (Map.Entry<String, Integer> entry : eventsBySource.entrySet()) {
            printSources += String.format("%s: %d\n", entry.getKey(), entry.getValue());
        }

        for (Map.Entry<EventType, Integer> entry : eventsByType.entrySet()) {
            printTypes += String.format("%s: %d\n", entry.getKey(), entry.getValue());
        }

        System.out.printf("""
                ==================== STATISTIC ====================
                Amount of all events: %d
                Critical events: %d
                
                Events per source:
                %s
                
                Events per type:
                %s
                ===================================================
                """
        ,       totalEvents,
                criticalEvents,
                printSources,
                printTypes);
    }
}
