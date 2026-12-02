package main;

import mechanics.GameManager;
import screens.GameScreen;
import screens.GenderScreen;
import screens.ModeScreen;
import screens.ProcedureScreen;
import screens.ResultScreen;
import screens.Screen;
import screens.SetupScreen;
import screens.SituationScreen;
import screens.TitleScreen;
import util.SoundPlayer;

import java.awt.CardLayout;
import java.awt.Dimension;
import java.util.HashMap;
import java.util.Map;
import javax.swing.JFrame;
import javax.swing.JPanel;

// ===== FRAME + SCREENS =====
public class GameFrame extends JFrame {
    final CardLayout cardLayout = new CardLayout();
    final JPanel root = new JPanel(cardLayout);
    public final GameManager gm = new GameManager();
    private final Map<String, Screen> screens = new HashMap<>();

    GameFrame() {
        super("Aidiquette");
        setDefaultCloseOperation(EXIT_ON_CLOSE);
        setSize(1000, 650);                          // size when the window is not maximized
        setMinimumSize(new Dimension(1000, 650));
        setLocationRelativeTo(null);
        setExtendedState(JFrame.MAXIMIZED_BOTH);     // opens filling the screen
        add(root);
        reg("title", new TitleScreen(this));
        reg("gender", new GenderScreen(this));
        reg("setup", new SetupScreen(this));
        reg("levels", new ModeScreen(this));
        reg("procedure", new ProcedureScreen(this));
        reg("story", new SituationScreen(this));
        reg("game", new GameScreen(this));
        reg("result", new ResultScreen(this));
        showScreen("title");
    }

    private void reg(String name, Screen s) {
        s.buildScreen();
        screens.put(name, s);
        root.add(s, name);
    }

    public void showScreen(String name) {
        boolean level = name.equals("story") || name.equals("game") || name.equals("result");
        if (level) SoundPlayer.musicLevel(); // #snd_music_level
        else SoundPlayer.musicMenu();        // #snd_music_menu
        screens.get(name).onShow();
        cardLayout.show(root, name);
    }
}
