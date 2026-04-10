import java.time.LocalDateTime;
import java.util.Random;

public class SensorProducer implements Runnable{

    private static int nextId = 1;
    private String source;
    private int numberOfEvents;
    private Random random = new Random();
    private EventType[] possibleTypes;
    private final EventBuffer buffer;

    public SensorProducer(int numberOfEvents, EventBuffer buffer, String source) {
        this.numberOfEvents = numberOfEvents;
        this.buffer = buffer;
        this.source = source;

        switch (source.toLowerCase()) {
            case "sensor-1": possibleTypes = new EventType[]{EventType.MOTION};
            break;
            case "sensor-2": possibleTypes = new EventType[]{EventType.DOOR_OPEN};
            break;
            case "sensor-3": possibleTypes = new EventType[]{EventType.TEMPERATURE_WARNING, EventType.SMOKE_ALERT};
            break;
            case "sensor-4": possibleTypes = new EventType[]{EventType.WATER_LEAK, EventType.TEMPERATURE_WARNING};
            break;
            default: possibleTypes = new EventType[]{EventType.MOTION, EventType.DOOR_OPEN, EventType.TEMPERATURE_WARNING, EventType.SMOKE_ALERT, EventType.WATER_LEAK};
        }
    }

    private int getNextId() {
        return nextId++;
    }

    private int determinePriority(EventType type) {
        return switch (type) {
            case MOTION -> 4;
            case DOOR_OPEN -> 5;
            case TEMPERATURE_WARNING -> 6;
            case SMOKE_ALERT -> 10;
            case WATER_LEAK -> 9;
        };
    }

    private String createMessage(EventType type) {
        return switch (type) {
            case MOTION -> "Motion recognized";
            case DOOR_OPEN -> "Door opened";
            case TEMPERATURE_WARNING -> "Temperature not in range";
            case WATER_LEAK -> "Water leak detected";
            case SMOKE_ALERT -> "Smoke detected";
        };
    }

    @Override
    public void run() {
        for(int i = 0; i < numberOfEvents; i++)
        try {
            Thread.currentThread().sleep(random.nextInt(400, 1001));
            EventType type = possibleTypes[random.nextInt(possibleTypes.length)];

            BuildingEvent event = new BuildingEvent(getNextId(), source, determinePriority(type), LocalDateTime.now(), type, createMessage(type));
            buffer.put(event);

            System.out.println();

        } catch (InterruptedException e) {
            throw new RuntimeException(e);
        }

        System.out.println(Thread.currentThread().getName() + " created all events");
    }
}
