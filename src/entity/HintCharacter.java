package entity;

import mechanics.Line;
import ui.Art;

// Lola Pilar gives the clues. Clue 1 is a question, clue 2 is more direct.
public class HintCharacter {
    private final String name = "Lola Pilar";
    private final String sprite = Art.LOLA;
    private final String[] hintLines = {
        "Hmm... think about what the body really needs right now.",
        "Easy, dear. Panic hurts them more than it helps.",
        "When you're unsure, do nothing that could cause more harm."
    };

    public String getName() { return name; }

    public String getSprite() { return sprite; }

    // step 1 gives the first line, step 2 the second, and so on
    String getHint(int step) {
        return hintLines[Math.min(step - 1, hintLines.length - 1)];
    }

    // the same clue, as a line of dialogue
    public Line speak(int step) {
        return new Line(Line.LOLA, getHint(step));
    }
}
