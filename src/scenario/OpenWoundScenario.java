package scenario;

import entity.Patient;
import mechanics.Question;

import java.awt.Color;
import java.util.ArrayList;
import java.util.List;

public class OpenWoundScenario extends Scenario {
    public OpenWoundScenario() {
        super("Level 2: The Workshop Incident", new Color(0xC1121F));
    }

    @Override
    String getSituationText() {
        return "Saturday morning at Tonyo's carpentry workshop. You came to pick up a chair you ordered, {player}, when you hear a yelp over the noise of the saw.\n\n"
             + "Carpenter Tonyo has a deep cut on his forearm and blood is spurting out. A large splinter of wood is stuck deep in the wound. "
             + "His helpers haven't arrived yet.\n\n"
             + "It's just you, and Lola Pilar, who lives next door and heard the shout. She can't bend down to treat him herself, but she knows what should happen, and she asks the right questions. "
             + "Stop the bleeding, protect the wound, watch for shock. The order matters!";
    }

    @Override
    Patient setupPatient() {
        return new Patient("Carpenter Tonyo", "Open wound", "carpenter", "My arm... it's bleeding a lot and there's wood stuck in it! Help me!");
    }

    @Override
    List<Question> getQuestions() {
        List<Question> questions = new ArrayList<>();

        questions.add(new Question("Blood is spurting from his forearm. What is the FIRST thing we do?",
                               "The top priority is stopping the severe bleeding immediately.",
                               "You put on gloves and press a clean cloth firmly on the wound. The bleeding slows.",
                               "Put on gloves and apply firm, direct pressure with a clean cloth.",
                               "Wash the wound with soap and water.", "Stopping severe bleeding comes first. Washing can wait.",
                               "Run to find a phone.", "Leaving him alone while he bleeds is dangerous. Control the bleeding first.",
                               "Tie a rag loosely around his neck.", "That does nothing for his arm. Press directly on the wound."));
        questions.add(new Question("There's a large splinter of wood deeply stuck in the wound. What do we do?",
                               "Pulling it out can cause massive, uncontrolled bleeding.",
                               "You leave the splinter where it is and press gently around it. The bleeding is held back.\nCarpenter Tonyo: \"Mmm... it hurts, but okay.\"",
                               "Leave the object in place and apply pressure around it.",
                               "Pull it out as hard as you can.", "Removing an embedded object can cause fatal bleeding.",
                               "Push it deeper into his arm.", "That makes the injury worse and can damage more tissue.",
                               "Wiggle it loose a little at a time.", "Moving it can tear the wound open. Leave it in place."));
        questions.add(new Question("The bleeding is controlled, but the first cloth is soaked. What's our next step?",
                               "Removing a soaked cloth rips away the forming blood clot.",
                               "You add more layers of dressing on top and secure them with a bandage.",
                               "Add more layers of dressing on top of the soaked cloth and secure it with a bandage.",
                               "Take the soaked cloth off and throw it away.", "Never remove a blood-soaked dressing. It rips away the forming clot.",
                               "Leave the wound open to the air.", "An open wound collects dirt and germs. Keep it covered.",
                               "Pour water over the soaked cloth.", "Water won't stop bleeding. Add layers on top and secure them."));
        questions.add(new Question("We've secured the bandage firmly. What must we check right away?",
                               "CSM check! Make sure the bandage isn't acting like a tourniquet.",
                               "You check his fingers for warmth, color and feeling. They're warm and pink, so the blood is still flowing.",
                               "Check his fingers for warmth, color and feeling.",
                               "Ask if he is hungry.", "Food is not the concern now. Check that the bandage isn't cutting off blood flow.",
                               "Check if the bandage matches his shirt.", "Looks don't matter. Circulation does.",
                               "Ask him to lift a heavy plank.", "Moving a wounded arm can restart the bleeding. Check circulation gently."));
        questions.add(new Question("Tonyo looks pale and says he feels dizzy. What is happening, and what do we do?",
                               "Blood loss means blood isn't reaching the brain.",
                               "You lay him flat, raise his legs and cover him with a jacket. You tell him help is coming.",
                               "He is going into shock. Lay him flat, raise his legs and keep him warm.",
                               "Give him food and water.", "Never give food or drink to someone in shock. It can cause choking or vomiting.",
                               "Slap his face to wake him up.", "Slapping hurts him and doesn't help. Lay him flat and keep him warm.",
                               "Make him stand up and walk it off.", "Standing makes dizziness worse. He should lie down."));
        return questions;
    }
}
