package entity;

// ENCAPSULATION: the data is private. Other classes can only use it through these methods.
public class Player {
    public static final int MAX_HEARTS = 5;     // five mistakes lose

    private String name = "";
    private int age = 10;
    private String gender = "Male";
    private int hearts = MAX_HEARTS;

    public String getName() { return name; }

    int getAge() { return age; }

    public String getGender() { return gender; }

    public int getHearts() { return hearts; }

    public void setName(String name) { this.name = name.trim(); }

    public void setAge(int age) { this.age = age; }

    public void setGender(String gender) { this.gender = gender; }

    // takes away one heart, but never goes below zero
    public void loseHeart() { if (hearts > 0) hearts--; }

    public boolean isAlive() { return hearts > 0; }

    // full hearts again at the start of a level
    public void resetHearts() { hearts = MAX_HEARTS; }
}
