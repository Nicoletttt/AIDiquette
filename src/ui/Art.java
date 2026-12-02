package ui;

// ===================================================================
//  ART LIST - every picture the game uses is listed here.
//  ARTIST: save each picture as  assets/<name>.png  (the name is the tag without the "#").
//  Until a picture exists, the game shows a "?" box with its #tag.
// ===================================================================
public class Art {

    // ----- BACKGROUNDS (about 1000x650) -----
    public static final String BG_MENU = "bg_menu.png";          // #put bg_menu here  (title, gender, setup, mode, procedure)
    static final String[] BG_LEVEL = {
        "bg_level1.png",                                  // #put bg_level1 here  (kitchen)
        "bg_level2.png",                                  // #put bg_level2 here  (workshop)
        "bg_level3.png"};                                 // #put bg_level3 here  (construction site)

    // ----- HEARTS (32x32) -----
    public static final String HEART_FULL = "heart_full.png";    // #put heart_full here   (a heart left)
    public static final String HEART_EMPTY = "heart_empty.png";  // #put heart_empty here  (a heart lost)

    // ----- CHARACTERS (tall, about 64x128) -----
    static final String PLAYER_MALE = "player_male.png";      // #put player_male here
    static final String PLAYER_FEMALE = "player_female.png";  // #put player_female here
    public static final String LOLA = "lola.png";                    // #put lola here  (Lola Pilar, the guide)

    static final String CHEF_FACE = "chef_face.png";              // #put chef_face here  (Mang Rico)
    static final String CARPENTER_FACE = "carpenter_face.png";    // #put carpenter_face here  (Tonyo)
    static final String WORKER_FACE = "worker_face.png";          // #put worker_face here  (Dodong, the construction worker)

    // optional pain faces (used when the patient is hurt by a wrong choice)
    static final String CHEF_HURT = "chef_hurt.png";              // #put chef_hurt here
    static final String CARPENTER_HURT = "carpenter_hurt.png";    // #put carpenter_hurt here
    static final String WORKER_HURT = "worker_hurt.png";          // #put worker_hurt here

    // ----- WOUND CLOSE-UPS (about 540x344, transparent background, same framing in every stage) -----
    // Only the patient's wound AFTER a correct choice. No hands, no action shots.
    static final String[] CHEF_WOUND = {
        "chef_wound1.png",   // #put chef_wound1 here: start. Red blistered hand, oil on it, ring and watch on
        "chef_wound2.png",   // #put chef_wound2 here: after cool water. Much less red, wet skin
        "chef_wound3.png",   // #put chef_wound3 here: after jewelry removed. Ring and watch gone, slightly swollen
        "chef_wound4.png"};  // #put chef_wound4 here: after dressing. Burn covered with a clean non-stick dressing

    static final String[] CARPENTER_WOUND = {
        "carpenter_wound1.png",  // #put carpenter_wound1 here: start. Deep forearm cut, splinter stuck in it, spurting blood
        "carpenter_wound2.png",  // #put carpenter_wound2 here: gloved hand presses a clean cloth onto the cut
        "carpenter_wound3.png",  // #put carpenter_wound3 here: cloth soaked with blood, splinter left in
        "carpenter_wound4.png"}; // #put carpenter_wound4 here: layers and bandage tied on, splinter sticking out

    static final String[] WORKER_WOUND = {
        "worker_wound1.png",  // #put worker_wound1 here: start. Broken leg, bent at an odd angle
        "worker_wound2.png",  // #put worker_wound2 here: a rigid board is found for the splint
        "worker_wound3.png",  // #put worker_wound3 here: board on the leg, ties ready underneath
        "worker_wound4.png"}; // #put worker_wound4 here: splint tied above and below the break

    // Which wound picture is shown after N correct choices (N = 0 is the start).
    // Numbers are positions in the lists above (0 = first picture). A repeat means that choice changes nothing you can see.
    static final int[] CHEF_STAGES = {0, 0, 1, 2, 3, 3};         // gloves: no change | cool water | jewelry | dressing | get help: no change
    static final int[] CARPENTER_STAGES = {0, 1, 2, 3, 3, 3};    // gloves and pressure | splinter left in (cloth soaks through) | layers and bandage | check fingers, shock care: no change
    static final int[] WORKER_STAGES = {0, 0, 1, 2, 3, 3};          // immobilize: no change | board | splint placed | tied | check foot: no change

    // ----- ANIMATION -----
    // A picture can hold several frames side by side in one row (export a sprite sheet from Aseprite).
    //   hearts:      square frames          (16x16 or 32x32, for example 5 frames = 80x16)
    //   characters:  frames half as wide as they are tall (56x112 or 64x128, for example 22 frames = 1232x112)
    // The number of frames is worked out from the picture size, so nothing else needs to be set.
    //   wounds:      frames 176x112 (or any size with the same shape), for example water pouring = 9 frames
    // Every other picture (backgrounds) is a single image. A one-frame picture works as before.
    public static final int FRAME_MS = 100;   // time per frame, the same as the Aseprite default

    static int frames(String file, int w, int h) {
        if (h <= 0) return 1;
        float frameRatio;              // frame width divided by frame height
        if (file.startsWith("heart_")) frameRatio = 1f;
        else if (file.equals(WORKER_FACE) || file.equals(WORKER_HURT)) frameRatio = 1f;   // this patient sits on a square 64x64 canvas
        else if (file.contains("_wound")) frameRatio = 176f / 112f;                       // wound close-ups: 176x112 per frame
        else if (file.startsWith("player_") || file.equals(LOLA) || file.endsWith("_face.png") || file.endsWith("_hurt.png")) frameRatio = 0.5f;
        else return 1;
        return Math.max(1, Math.round(w / (h * frameRatio)));
    }

    // ----- helpers used by the game -----
    public static String player(String gender) { return gender.equalsIgnoreCase("Female") ? PLAYER_FEMALE : PLAYER_MALE; }

    public static String bgLevel(int level) { return BG_LEVEL[Math.max(0, Math.min(2, level - 1))]; }

    public static String face(String id) {
        return id.equals("chef") ? CHEF_FACE : id.equals("carpenter") ? CARPENTER_FACE : WORKER_FACE;
    }

    public static String hurt(String id) {
        return id.equals("chef") ? CHEF_HURT : id.equals("carpenter") ? CARPENTER_HURT : WORKER_HURT;
    }

    public static String wound(String id, int stage) {
        String[] pics = id.equals("chef") ? CHEF_WOUND : id.equals("carpenter") ? CARPENTER_WOUND : WORKER_WOUND;
        int[] map = id.equals("chef") ? CHEF_STAGES : id.equals("carpenter") ? CARPENTER_STAGES : WORKER_STAGES;
        return pics[map[Math.min(stage, map.length - 1)]];
    }
}
