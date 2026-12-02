package mechanics;

import entity.HintCharacter;
import entity.Patient;
import entity.Player;
import scenario.BrokenBoneScenario;
import scenario.BurnScenario;
import scenario.OpenWoundScenario;
import scenario.Scenario;

import java.util.ArrayList;
import java.util.Collections;
import java.util.List;

// ===== GAME LOGIC =====

public class GameManager {
    static final boolean DEV_UNLOCK_ALL = false; // set to true to test all levels
    public static final boolean AUTO_CLUES = true;      // Lola asks the next clue question after every correct step

    public final Player player = new Player();
    public final HintCharacter hintCharacter = new HintCharacter();
    // ARRAY: holds the three scenarios (Easy, Medium, Hard)
    private final Scenario[] scenarios = {new BurnScenario(), new OpenWoundScenario(), new BrokenBoneScenario()};
    public Scenario currentScenario;
    public int levelNo, questionIndex, mistakes, hintLevel;
    public int unlocked = DEV_UNLOCK_ALL ? 3 : 1;

    // order[slot] says which choice is shown on button A, B, C or D. Choice 0 is the right one.
    int[] order = {0, 1, 2, 3};

    public static class Result {
        public final boolean ok;
        public final List<Line> lines; // what the characters say next
        public final String shout;     // the patient's cry (only for wrong choices)

        Result(boolean ok, List<Line> lines, String shout) {
            this.ok = ok;
            this.lines = lines;
            this.shout = shout;
        }
    }

    public void selectMode(int n) {
        levelNo = n;
        currentScenario = scenarios[n - 1];
        currentScenario.load();
        startGame();
    }

    // starts the chosen case from the first question, with full hearts
    void startGame() {
        questionIndex = 0;
        mistakes = 0;
        player.resetHearts();
        hintLevel = 0;
        shuffleChoices();
    }

    // moves on to the next question, if there is one
    void nextQuestion() {
        questionIndex++;
        hintLevel = 0;
        if (!won()) shuffleChoices();
    }

    // called when the case is completed: unlocks the next level
    void endGame() {
        unlocked = Math.max(unlocked, Math.min(3, levelNo + 1));
    }

    // plays the same case again from the start
    public void retry() {
        selectMode(levelNo);
    }

    public Patient getPatient() { return currentScenario.getPatient(); }

    public List<Question> getQuestions() { return currentScenario.getLoadedQuestions(); }

    public Question current() { return getQuestions().get(questionIndex); }

    void shuffleChoices() {
        List<Integer> l = new ArrayList<>();
        for (int i = 0; i < current().getChoices().length; i++) l.add(i);
        Collections.shuffle(l);
        order = new int[l.size()];
        for (int i = 0; i < order.length; i++) order[i] = l.get(i);
    }

    // The text on button A (slot 0), B (slot 1), C (slot 2) or D (slot 3)
    public String choice(int slot) { return current().getChoices()[order[slot]]; }

    // The player pressed button A, B, C or D
    public Result checkAnswer(int slot) {
        Question s = current();
        Patient p = getPatient();
        int picked = order[slot];
        List<Line> lines = new ArrayList<>();
        if (s.isCorrect(picked)) {
            nextQuestion();
            lines.addAll(successLines(s.success, p.getName()));
            if (won()) {
                endGame();
                lines.add(new Line(Line.LOLA, "Well done, " + player.getName() + "! That's exactly what a good first aider does."));
            } else {
                if (AUTO_CLUES) lines.add(new Line(Line.LOLA, getHint()));
            }
            return new Result(true, lines, null);
        }
        mistakes++;
        player.loseHeart();
        p.updateCondition(player.getHearts());
        String cry = p.react(false);
        lines.add(new Line(Line.PATIENT, cry, true));
        lines.add(new Line(Line.NARRATOR, s.why[picked]));
        if (player.isAlive()) lines.add(hintCharacter.speak(mistakes));
        else lines.add(new Line(Line.NARRATOR, p.getName() + " has become too weak to go on..."));
        return new Result(false, lines, cry);
    }

    // A success text can hold several lines. A line that starts with the patient's name is spoken by the patient.
    private List<Line> successLines(String success, String patientName) {
        List<Line> out = new ArrayList<>();
        String prefix = patientName + ": \"";
        for (String part : success.split("\n")) {
            if (part.startsWith(prefix) && part.endsWith("\""))
                out.add(new Line(Line.PATIENT, part.substring(prefix.length(), part.length() - 1)));
            else out.add(new Line(Line.NARRATOR, part));
        }
        return out;
    }

    // Lola's clue for the current step: first the question, after that the direct clue.
    public String getHint() {
        Question s = current();
        String t = hintLevel == 0 ? s.questionText : s.getHint();
        hintLevel = 1;
        return t;
    }

    public boolean won() { return currentScenario != null && questionIndex >= getQuestions().size(); }

    public boolean lost() { return currentScenario != null && !player.isAlive(); }

    public int stars() {
        int h = player.getHearts();
        return h >= 4 ? 3 : h == 3 ? 2 : 1;
    }

    public String storyText() { return currentScenario.getStoredSituation().replace("{player}", player.getName()); }
}
