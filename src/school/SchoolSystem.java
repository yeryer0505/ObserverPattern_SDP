package school;

import publisher.EventManager;
import java.util.List;

public class SchoolSystem {
    public static String EVENT_STUDENT_REGISTERED = "student_registered";
    public static String EVENT_GRADE_UPDATED = "grade_updated";

    private EventManager events;
    private String lastRegisteredStudent;
    private String lastUpdatedStudent;
    private float lastGrade;

    public SchoolSystem() {
        this.events = new EventManager(List.of(EVENT_STUDENT_REGISTERED, EVENT_GRADE_UPDATED));
    }

    public EventManager getEvents() {
        return events;
    }

    public void setEvents(EventManager events) {
        this.events = events;
    }

    public String getLastRegisteredStudent() {
        return lastRegisteredStudent;
    }

    public String getLastUpdatedStudent() {
        return lastUpdatedStudent;
    }

    public float getLastGrade() {
        return lastGrade;
    }

    public void registerStudent(String studentName) {
        this.lastRegisteredStudent = studentName;
        events.notify(EVENT_STUDENT_REGISTERED, studentName);
    }

    public void updateGrade(String studentName, float grade) {
        this.lastUpdatedStudent = studentName;
        this.lastGrade = grade;
        String info = studentName + " received grade " + grade;
        events.notify(EVENT_GRADE_UPDATED, info);
    }
}
