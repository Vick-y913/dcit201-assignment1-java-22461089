// Name: Adzinyo Victoria
// Student ID: 22461089
// Question 4

public class NotificationTest {
    public static void main(String[] args) {
        NotificationService service = new NotificationService();

        // "A".repeat(200) makes an SMS of 200 characters, which costs 2 x 0.05
        service.add(new SmsNotification("0241234567", "Lab moved to Friday."));
        service.add(new SmsNotification("0559876543", "A".repeat(200)));
        service.add(new SmsNotification("12345", "This number is invalid."));
        service.add(new EmailNotification("student@st.ug.edu.gh",
                "Your DCIT 201 assignment has been received."));
        service.add(new EmailNotification("student.ug.edu", "This address is invalid."));
        service.add(new PushNotification("tok_abc12345", "New notice posted."));
        service.add(new PushNotification("tok_1", "This token is too short."));

        double total = service.sendAll();
        System.out.println("Total cost: GHS " + String.format("%.2f", total));
        service.scheduleAll("2027-01-15 09:00");
    }
}
