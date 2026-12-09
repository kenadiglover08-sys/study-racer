public class StudySession {

    private String subject;
    private int minutesStudied;

    public StudySession(String subject, int minutesStudied) {
        this.subject = subject;
        this.minutesStudied = minutesStudied;
    }

    public String getSubject() {
        return subject;
    }

    public int getMinutesStudied() {
        return minutesStudied;
    }
}