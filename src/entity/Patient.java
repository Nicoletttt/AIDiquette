package entity;

import ui.Art;

import java.util.Random;

// ENCAPSULATION: the patient's details and condition are private.
public class Patient {
    private static final String[] CRIES = {"AWW!!", "OUCH!", "AAH! That hurts!", "STOP! It hurts!"};
    private static final String[] WEAK = {"Aaagh...", "I... can't...", "Please... help..."};
    private static final Random RNG = new Random();
    private final String name, injuryType, id, reactionText;
    private String condition = "Stable";   // Stable, Weak or Critical

    // id is chef, carpenter or worker. It is used for the sprite names.
    public Patient(String name, String injuryType, String id, String reactionText) {
        this.name = name;
        this.injuryType = injuryType;
        this.id = id;
        this.reactionText = reactionText;
    }

    public String getName() { return name; }

    public String getInjuryType() { return injuryType; }

    public String getReactionText() { return reactionText; }

    String getCondition() { return condition; }

    // the condition gets worse as hearts are lost
    public void updateCondition(int heartsLeft) {
        condition = heartsLeft > 2 ? "Stable" : heartsLeft > 0 ? "Weak" : "Critical";
    }

    public String spriteFile() { return Art.face(id); }

    public String hurtFile() { return Art.hurt(id); }

    // Wound close-up for this stage (see Art.java)
    public String woundFile(int stage) { return Art.wound(id, stage); }

    // How the patient reacts to a choice. A wrong choice gets a cry that weakens as the condition worsens.
    public String react(boolean correct) {
        if (correct) return "That feels better...";
        String[] pool = condition.equals("Stable") ? CRIES : WEAK;
        return pool[RNG.nextInt(pool.length)];
    }

    public String thank(String playerName) {
        return name + ": \"Thank you, " + playerName + "! You saved me.\"";
    }
}
