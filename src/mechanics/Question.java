package mechanics;

// One question with three or four choices. The right choice is stored first (choices[0]);
// the game shuffles the order so it lands on a different letter each time.
public class Question {
    public final String questionText, success;
    private final String hintText;
    private final String[] choices;
    private final int correctIndex = 0; // the right choice is stored first
    final String[] why; // why[i] explains why choices[i] is wrong

    public Question(String question, String hint, String success, String right,
         String w1, String why1, String w2, String why2, String w3, String why3) {
        this.questionText = question;
        this.hintText = hint;
        this.success = success;
        choices = new String[] {right, w1, w2, w3};
        why = new String[] {null, why1, why2, why3};
    }

    // A question with three choices (A, B, C)
    public Question(String question, String hint, String success, String right,
         String w1, String why1, String w2, String why2) {
        this.questionText = question;
        this.hintText = hint;
        this.success = success;
        choices = new String[] {right, w1, w2};
        why = new String[] {null, why1, why2};
    }

    // true if this is the right choice (the right one is stored first)
    boolean isCorrect(int choice) { return choice == correctIndex; }

    // a copy, so other classes can't change the real choices
    public String[] getChoices() { return choices.clone(); }

    String getHint() { return hintText; }
}
