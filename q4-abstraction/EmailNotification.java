// Name: Adzinyo Victoria
// Student ID: 22461089
// Question 4

public class EmailNotification extends Notification implements Schedulable {
    public EmailNotification(String recipient, String message) {
        super(recipient, message);
    }

    @Override
    public String getChannel() {
        return "Email";
    }

    @Override
    public boolean isValidRecipient() {
        if (getRecipient() == null) {
            return false;
        }
        int at = getRecipient().indexOf('@');
        // there must be an @, and a . somewhere after it
        return at >= 0 && getRecipient().indexOf('.', at + 1) >= 0;
    }

    @Override
    public double getCost() {
        return 0;
    }

    @Override
    public String schedule(String dateTime) {
        return "Email to " + getRecipient() + " scheduled for " + dateTime;
    }
}
