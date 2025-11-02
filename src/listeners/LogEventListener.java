package listeners;

import java.util.ArrayList;
import java.util.List;

public class LogEventListener implements EventListener {
    private String logFilePath;
    private final List<String> logMessages = new ArrayList<>();

    public LogEventListener(String logFilePath) {
        this.logFilePath = logFilePath;
    }

    public String getLogFilePath() {
        return logFilePath;
    }

    public void setLogFilePath(String logFilePath) {
        this.logFilePath = logFilePath;
    }

    public List<String> getLogMessages() {
        return logMessages;
    }

    @Override
    public void update(String eventType, Object data) {
        String message = "Log to " + logFilePath + ": Event '" + eventType + "' occurred. Details: " + data;
        logMessages.add(message);
    }
}
