package listeners;

public class EmailNotificationListener implements EventListener {
    private String email;
    private String lastMessage;

    public EmailNotificationListener(String email) {
        this.email = email;
    }

    @Override
    public void update(String eventType, Object data) {
        this.lastMessage = "Email to " + email + ": Event '" + eventType + "' occurred. Details: " + data;
    }

    public String getEmail() {
        return email;
    }

    public void setEmail(String email) {
        this.email = email;
    }

    public String getLastMessage() {
        return lastMessage;
    }
}
