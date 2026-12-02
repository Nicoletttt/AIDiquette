package main;

import javax.swing.SwingUtilities;

// AIDIQUETTE - a first aid survival game
//
// Folders in src:  main (start and window)   screens (what the player sees)   scenario (the 3 cases)
//                  entity (player, patient, guide)   mechanics (game rules)   ui (drawing)
//                  util (pictures and sounds)   exception (custom exception)
// To run, see notes/runProgram.txt
//
// ===== SPRITES AND SOUNDS =====
// Every picture is listed in ui/Art.java (with "#put ... here" notes for the artist).
// Every sound is listed at the top of util/SoundPlayer.java. A missing picture shows a "?" box with its #tag.

public class Main {
    public static void main(String[] args) {
        SwingUtilities.invokeLater(() -> new GameFrame().setVisible(true));
    }
}
