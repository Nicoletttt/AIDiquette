package scenario;

import entity.Patient;
import mechanics.Question;

import java.awt.Color;
import java.util.List;

// ABSTRACTION: Scenario says what every case must provide, without fixing the details.
public abstract class Scenario {
    private final String title;
    private final Color accent;
    private String situationText;
    private Patient patient;
    private List<Question> questions;

    Scenario(String title, Color accent) {
        this.title = title;
        this.accent = accent;
    }

    public String getTitle() { return title; }

    public Color getAccent() { return accent; }

    // Each case must write its own version of these three methods
    abstract String getSituationText();

    abstract Patient setupPatient();

    abstract List<Question> getQuestions();

    // prepares a fresh copy of the case (used when it starts or is retried)
    public void load() {
        // POLYMORPHISM: the same calls give different results for each kind of Scenario
        situationText = getSituationText();
        patient = setupPatient();
        questions = getQuestions();
    }

    public String getStoredSituation() { return situationText; }

    public Patient getPatient() { return patient; }

    public List<Question> getLoadedQuestions() { return questions; }
}
