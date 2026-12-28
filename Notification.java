// Name: Essar Jehu | ID: 22479983 | Q4: Abstraction
public abstract class Notification {
    private final String recipient;
    private final String message;

    public Notification(String recipient, String message) {
        this.recipient = recipient;
        this.message = message;
    }

    public String getRecipient() {
        return recipient;
    }

    public String getMessage() {
        return message;
    }

    public abstract String getChannel();

    public abstract boolean isValidRecipient();

    public abstract double getCost();

    public final String send() {
        if (!isValidRecipient()) {
            return "[" + getChannel() + "] Failed: invalid recipient (" + recipient + ")";
        }

        String preview = message;
        if (message.length() > 30) {
            preview = message.substring(0, 30) + "...";
        }

        String costText = String.format("%.2f", getCost());
        return "[" + getChannel() + "] To " + recipient + ": " + preview + " (Cost: GHS " + costText + ")";
    }
}