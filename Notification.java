import java.time.LocalDateTime;

public class Notification {

    String id;
    String type;
    String message;
    LocalDateTime time;

    public Notification(String id, String type, String message, LocalDateTime time) {

        this.id = id;
        this.type = type;
        this.message = message;
        this.time = time;
    }

    public int calculatePriority() {

        if (type.equalsIgnoreCase("Placement")) {
            return 3;
        }

        else if (type.equalsIgnoreCase("Result")) {
            return 2;
        }

        else if (type.equalsIgnoreCase("Event")) {
            return 1;
        }

        return 0;
    }

    public LocalDateTime getTime() {
        return time;
    }

    @Override
    public String toString() {

        return type + " | " + message + " | " + time;
    }
}