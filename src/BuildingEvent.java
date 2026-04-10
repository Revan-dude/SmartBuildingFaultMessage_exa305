import java.time.LocalDateTime;
import java.time.format.DateTimeFormatter;

public class BuildingEvent {
    private int id;
    private String source;
    private int priority;
    private LocalDateTime timestamp;
    private String message;
    private EventType type;

    public BuildingEvent(int id, String source, int priority, LocalDateTime timestamp, EventType type, String message) {
        this.id = id;
        this.source = source;
        this.priority = priority;
        this.timestamp = timestamp;
        this.type = type;
        this.message = message;
    }

    public boolean isCritical() {
        return this.priority >= 9;
    }

    public String toString() {

        return String.format("[%s] Event #%d | Source: %s | Type: %s | Priority: %d | Message: %s",
                timestamp.format(DateTimeFormatter.ofPattern("HH:mm:ss")),
                id,
                source,
                this.type,
                priority,
                message
        );
    }

    public int getId() {
        return id;
    }

    public void setId(int id) {
        this.id = id;
    }

    public String getSource() {
        return source;
    }

    public void setSource(String source) {
        this.source = source;
    }

    public int getPriority() {
        return priority;
    }

    public void setPriority(int priority) {
        this.priority = priority;
    }

    public LocalDateTime getTimestamp() {
        return timestamp;
    }

    public void setTimestamp(LocalDateTime timestamp) {
        this.timestamp = timestamp;
    }

    public String getMessage() {
        return message;
    }

    public void setMessage(String message) {
        this.message = message;
    }

    public EventType getType() {
        return type;
    }

    public void setType(EventType type) {
        this.type = type;
    }
}
