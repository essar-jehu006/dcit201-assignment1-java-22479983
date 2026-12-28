// Name: Essar Jehu | ID: 22479983 | Q4: Abstraction
public class EmailNotification extends Notification implements Schedulable {
    public EmailNotification(String recipient, String message) {
        super(recipient, message);
    }

    @Override
    public String getChannel() {
        return "EMAIL";
    }

    @Override
    public boolean isValidRecipient() {
        String email = getRecipient();
        if (email == null) {
            return false;
        }
        int atPosition = email.indexOf('@');
        if (atPosition == -1) {
            return false;
        }
        int dotPosition = email.indexOf('.', atPosition + 1);
        return dotPosition != -1;
    }

    @Override
    public double getCost() {
        return 0.0;
    }

    @Override
    public String schedule(String dateTime) {
        return "Email scheduled for " + dateTime + " to " + getRecipient();
    }
}
