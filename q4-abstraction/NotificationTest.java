// Name: Osei Derrick Mensah
// Student ID: 22484814
// Question 4

public class NotificationTest {
    public static void main(String[] args) {
        NotificationService service = new NotificationService();
        String longMessage = "Reminder: your DCIT 201 assignment is due. ".repeat(5);

        service.add(new SmsNotification("0241234567", "Class starts at 8am"));
        service.add(new SmsNotification("0209876543", longMessage));
        service.add(new SmsNotification("12345", "This should fail"));
        service.add(new EmailNotification("ama@st.ug.edu.gh", "Your results are ready to view on the portal"));
        service.add(new EmailNotification("ama.com", "This should fail"));
        service.add(new PushNotification("tok_abc12345", "New notice posted"));
        service.add(new PushNotification("abc", "This should fail"));

        double total = service.sendAll();
        System.out.println(String.format("Total cost: GHS %.2f", total));
        service.scheduleAll("2027-01-15 09:00");
    }
}
