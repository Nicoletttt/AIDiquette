package scenario;

import entity.Patient;
import mechanics.Question;

import java.awt.Color;
import java.util.ArrayList;
import java.util.List;

public class BrokenBoneScenario extends Scenario {
    public BrokenBoneScenario() {
        super("Level 3: The Construction Site", new Color(0x7B0D1E));
    }

    @Override
    String getSituationText() {
        return "A busy afternoon at a construction site, {player}. You hear a loud crash and a shout for help.\n\n"
             + "A worker named Dodong is on the ground. His leg is broken, and the bone is bent at a weird angle.\n\n"
             + "Lola Pilar is nearby, and she will guide you with her questions. Keep the leg still, splint it well, and check on him carefully!";
    }

    @Override
    Patient setupPatient() {
        return new Patient("Dodong", "Fractured leg", "worker", "My leg... I can't feel it... I'm so dizzy... please help me!");
    }

    @Override
    List<Question> getQuestions() {
        List<Question> questions = new ArrayList<>();

        // Scene 1: The Fracture
        questions.add(new Question("A worker's leg is broken, and the bone is bent at a weird angle. What is your priority?",
                               "Don't move the bone.",
                               "Straightening a broken bone can cause the sharp ends to sever arteries or nerves. Immobilize it exactly as it is.",
                               "Control any bleeding and immobilize the leg in the position you found it.",
                               "Straighten the leg.", "Straightening a broken bone can cause the sharp ends to sever arteries or nerves.",
                               "Tell the worker to walk to the ambulance.", "Walking moves the broken bone and can cause more damage. Keep the leg still.",
                               "Give the worker a painkiller.", "Painkillers don't fix the broken bone. Immobilize it first."));
        // Scene 2: Preparing the Splint
        questions.add(new Question("You need to splint the leg. What materials do you look for?",
                               "The splint needs to be hard to prevent movement.",
                               "A splint must be rigid to hold the broken bones in place and prevent them from moving.",
                               "Rigid objects like wooden boards, rolled newspapers, or metal rods.",
                               "A soft, fluffy pillow.", "A soft pillow is not rigid enough to stop the broken bones from moving.",
                               "A piece of string.", "String cannot hold the broken bones in place. A splint must be rigid.",
                               "A wet towel.", "A wet towel is not rigid and can cause more damage. Use a hard material."));
        // Scene 3: Applying the Splint
        questions.add(new Question("Where do you place the rigid boards?",
                               "Immobilize the joints above and below the fracture.",
                               "A splint must immobilize the joints above and below the fracture to ensure the broken bone cannot move.",
                               "On both sides of the leg, extending above the knee and below the ankle.",
                               "Only directly on the break.", "A splint only on the break lets the joints move, so the bone can move too.",
                               "Only on the front of the leg.", "One side is not enough support. Splint both sides of the leg.",
                               "Only on the back of the leg.", "One side is not enough support. Splint both sides of the leg."));
        // Scene 4: Securing the Splint
        questions.add(new Question("How do you tie the splint to the leg?",
                               "Tying directly on the break will cause extreme pain.",
                               "Tying directly over the fracture increases pain and can displace the bone. Ties should be snug but allow you to slip a finger underneath.",
                               "Tie it above and below the fracture site, avoiding the break itself.",
                               "Over the break itself.", "Tying directly over the fracture increases pain and can displace the bone.",
                               "Tie it so tight that the leg goes numb.", "Ties that are too tight cut off blood flow. You should be able to slip a finger underneath.",
                               "Tie it only at the ankle.", "Tying only at the ankle doesn't immobilize the knee joint. Tie above and below the fracture."));
        // Scene 5: Final Check
        questions.add(new Question("The splint is secured. What is the final crucial check?",
                               "Make sure the ties aren't so tight that they stop blood flow.",
                               "Ensuring the bands are not too tight prevents permanent tissue damage. If the foot is cold or blue, loosen the ties immediately.",
                               "Check the foot for warmth, pink color, and sensation to ensure circulation is not cut off.",
                               "Checking the worker's blood pressure.", "Blood pressure won't show if the ties are cutting off blood to the foot. Check the foot.",
                               "Ask the worker to stand up.", "Standing puts weight on the broken leg. Keep him still.",
                               "Remove the splint to see if the leg is straight.", "Removing the splint can cause the broken bone to move. Check circulation without removing it."));
        return questions;
    }
}
