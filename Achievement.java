public class Achievement {

    public static void checkAchievements(int totalMinutes) {

        System.out.println("\n===== ACHIEVEMENTS =====");

        boolean earned = false;

        if (totalMinutes >= 60) {
            System.out.println("🏆 First Hour Studied");
            earned = true;
        }

        if (totalMinutes >= 300) {
            System.out.println("🏆 Study Warrior");
            earned = true;
        }

        if (totalMinutes >= 600) {
            System.out.println("🏆 Knowledge Master");
            earned = true;
        }

        if (!earned) {
            System.out.println("No achievements unlocked yet.");
        }
    }
}