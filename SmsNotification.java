// Name: Essar Jehu | ID: 22479983 | Q4: Abstraction
public class SmsNotification extends Notification implements Schedulable {
    public SmsNotification(String recipient, String message) {
        super(recipient, message);
    }

    @Override
    public String getChannel() {
        return "SMS";
    }

    @Override
    public boolean isValidRecipient() {
        String phone = getRecipient();
        if (phone == null || phone.length() != 10 || phone.charAt(0) != '0') {
            return false;
        }
        for (int i = 0; i < phone.length(); i++) {
            if (!Character.isDigit(phone.charAt(i))) {
                return false;
            }
        }
        return true;
    }

    @Override
    public double getCost() {
        if (getMessage() == null || getMessage().length() == 0) {
            return 0.05;
        }
        int parts = (int) Math.ceil(getMessage().length() / 160.0);
        return parts * 0.05;
    }

    @Override
    public String schedule(String dateTime) {
        return "SMS scheduled for " + dateTime + " to " + getRecipient();
    }
}
