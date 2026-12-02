package scenario;

import entity.Patient;
import mechanics.Question;

import java.awt.Color;
import java.util.ArrayList;
import java.util.List;

// ===== THE THREE CASES =====
// Based on the AIDiquette first aid document.
// Each case is a subclass of Scenario and gives its own title, situation, patient and questions.
// Every new Question() is one question with three or four choices.
// new Question(question, hint, success text, RIGHT choice, wrong choice 1, why it is wrong, wrong choice 2, why, [wrong choice 3, why])
// The right choice is written first here. The game shuffles the order, so it lands on a different letter each time.
// Wound picture shown after step N is correct:  #<patient>_wound(N+1)   (e.g. after step 2 of the carpenter = #carpenter_wound3)

public class BurnScenario extends Scenario {
    public BurnScenario() {
        super("Level 1: The Kitchen Accident", new Color(0xFF8C1A));
    }

    @Override
    String getSituationText() {
        return "You arrive at your neighbor's kitchen, {player}, after hearing a crash and a scream from next door.\n\n"
             + "Aling Rosa has spilled hot cooking oil over her hand. The skin is red and starting to blister, and she is gritting her teeth in pain. "
             + "Nobody else is home. She is wearing a tight ring and a watch on that very hand.\n\n"
             + "Only you... and Lola Pilar, a retired nurse who came over when she heard the shout. Her knees no longer let her kneel beside her, so she can only guide you, "
             + "and she does it with questions instead of orders. Listen to her questions, pick the right choice, and act fast!";
    }

    @Override
    Patient setupPatient() {
        return new Patient("Aling Rosa", "Hot oil burn", "chef", "My hand... it's burning! Please help me!");
    }

    @Override
    List<Question> getQuestions() {
        List<Question> questions = new ArrayList<>();

        questions.add(new Question("Before we touch Aling Rosa, what comes first?",
                               "Protect yourself before you help others. Safety first!",
                               "You check that nothing is still burning or spilling, then pull on a pair of clean gloves. Now you can help safely.",
                               "Make sure the scene is safe, then put on gloves.",
                               "Rub butter on the burn to soothe it.", "Never put grease on a burn. It traps heat and can cause infection.",
                               "Pop the blisters right away.", "Popping blisters opens the skin to germs. Keep the skin closed and clean.",
                               "Rush in bare-handed and pull her sleeve off.", "Without gloves, germs pass both ways, and pulling cloth can tear burned skin. Safety and gloves first."));
        questions.add(new Question("The scene is safe. Aling Rosa is in pain. How do we stop the burning?",
                               "Think about what stops the burning without causing frostbite.",
                               "You hold her hand under cool running water. The heat leaves her skin.\nAling Rosa: \"Ahh... that feels so much better.\"",
                               "Run cool (not ice-cold) running water over the burn for 10 to 20 minutes.",
                               "Put ice cubes directly on the skin.", "Ice can cause frostbite and damage burned skin even more.",
                               "Apply a hot compress.", "Heat keeps burning the skin. A burn needs to be cooled.",
                               "Rub toothpaste on the burn.", "Toothpaste isn't a treatment. It irritates the burn and can cause infection."));
        questions.add(new Question("While the water runs, I see a tight ring and a watch on that hand. What do we do?",
                               "Swelling is coming fast. Don't let things get stuck.",
                               "You gently slide off the ring, the watch and her loose sleeve before the hand swells.",
                               "Gently remove the jewelry and any loose clothing before swelling begins.",
                               "Leave them on. They look expensive.", "Burns swell quickly. A tight ring can cut off blood flow.",
                               "Pull the ring off aggressively.", "Yanking hurts her and can tear burned skin. Be gentle.",
                               "Tighten the watch so it won't slip off.", "Tightening it makes things worse as the hand swells."));
        questions.add(new Question("The burn is cooled. Now we must cover it to prevent infection. What do we use?",
                               "Protect it from dirt, but nothing should stick to the raw skin.",
                               "You lay a clean, non-stick dressing over the burn. It is protected from dirt and germs.",
                               "A sterile non-stick dressing or a clean, dry cloth.",
                               "A fluffy cotton ball.", "Cotton fibers stick to burned skin.",
                               "A tight elastic bandage.", "A tight wrap presses on burned skin and hurts her more. Cover it loosely.",
                               "Leave it open to the air.", "An uncovered burn collects dirt and germs. Cover it."));
        questions.add(new Question("It's covered, but she says it still hurts a lot. What is our final instruction?",
                               "Deep burns need a doctor. Watch for pale, clammy skin.",
                               "You call for medical help and stay beside her, watching for signs of shock. Help is on the way!",
                               "Seek professional medical help for severe burns and monitor for shock.",
                               "Give her a glass of hot tea.", "A hot drink doesn't help a burn. She needs medical care.",
                               "Tell her to go to sleep.", "A severe burn needs a doctor, and you must keep watching her for shock.",
                               "Send her back to cooking.", "She is hurt and in pain. She needs care and rest, not more work."));
        return questions;
    }
}
