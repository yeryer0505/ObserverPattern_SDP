import school.SchoolSystem;
import listeners.EmailNotificationListener;
import listeners.LogEventListener;

public class Demo {
    public static void main(String[] args) {
        String logPath = "school_log.txt";
        String teacherEmail = "teacher@school.com";
        String adminEmail = "admin@school.com";

        SchoolSystem schoolSystem = new SchoolSystem();

        LogEventListener logListener = new LogEventListener(logPath);
        EmailNotificationListener teacherListener = new EmailNotificationListener(teacherEmail);
        EmailNotificationListener adminListener = new EmailNotificationListener(adminEmail);

        schoolSystem.getEvents().subscribe(SchoolSystem.EVENT_STUDENT_REGISTERED, logListener);
        schoolSystem.getEvents().subscribe(SchoolSystem.EVENT_STUDENT_REGISTERED, adminListener);

        schoolSystem.getEvents().subscribe(SchoolSystem.EVENT_GRADE_UPDATED, logListener);
        schoolSystem.getEvents().subscribe(SchoolSystem.EVENT_GRADE_UPDATED, teacherListener);

        schoolSystem.registerStudent("Yerkin Yerassyl");
        schoolSystem.registerStudent("Nurkassymov Nauryzbay");
        schoolSystem.registerStudent("Asylzhan Bakytzhan");

        schoolSystem.updateGrade("Yerkin Yerassyl", 95.67f);
        schoolSystem.getEvents().unsubscribe(SchoolSystem.EVENT_STUDENT_REGISTERED, adminListener);


        System.out.println("\nFINAL STATES:");
        System.out.println("Last registered student: " + schoolSystem.getLastRegisteredStudent());
        System.out.println("Last updated student: " + schoolSystem.getLastUpdatedStudent());
        System.out.println("Last grade: " + schoolSystem.getLastGrade());

        System.out.println("\nLog File (" + logListener.getLogFilePath() + ")");
        logListener.getLogMessages().forEach(System.out::println);

        System.out.println("\nTeacher's Email Notifications:");
        System.out.println(teacherListener.getLastMessage());

        System.out.println("\nAdmin's Email Notifications:");
        System.out.println(adminListener.getLastMessage());

        System.out.println("\n(Admin unsubscribed — no new notification for Asylzhan Bakytzhan)");
    }
}
