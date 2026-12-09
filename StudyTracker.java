import java.util.ArrayList;

public class StudyTracker {

    private ArrayList<StudySession> sessions;

    public StudyTracker() {
        sessions = new ArrayList<>();
    }

    public void addSession(StudySession session) {
        sessions.add(session);
    }

    public void displaySessions() {

        if (sessions.isEmpty()) {
            System.out.println("No study sessions recorded.");
            return;
        }

        System.out.println("\n===== STUDY SESSIONS =====");

        for (StudySession session : sessions) {
            System.out.println(session.getSubject() + " - " + session.getMinutesStudied() + " minutes");
        }
    }

    public int getTotalMinutes() {

        int total = 0;

        for (StudySession session : sessions) {
            total += session.getMinutesStudied();
        }

        return total;
    }
}