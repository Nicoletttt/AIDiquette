package mechanics;

// One line of dialogue. who is player, lola, patient or narrator.
public class Line {
    public static final String PLAYER = "player", LOLA = "lola", PATIENT = "patient", NARRATOR = "narrator";
    public final String who, text;
    public final boolean hurt; // the patient is in pain, so the optional _hurt sprite is shown

    public Line(String who, String text) { this(who, text, false); }

    public Line(String who, String text, boolean hurt) {
        this.who = who;
        this.text = text;
        this.hurt = hurt;
    }
}
