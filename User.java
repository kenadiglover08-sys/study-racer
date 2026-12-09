public class User {

    private String name;
    private int xp;
    private int level;

    public User(String name) {
        this.name = name;
        this.xp = 0;
        this.level = 1;
    }

    public void addXP(int amount) {
        xp += amount;
        level = (xp / 100) + 1;
    }

    public String getName() {
        return name;
    }

    public int getXP() {
        return xp;
    }

    public int getLevel() {
        return level;
    }
}