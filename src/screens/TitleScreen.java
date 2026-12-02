package screens;

import main.GameFrame;
import ui.Theme;

import java.awt.Color;
import javax.swing.Box;
import javax.swing.JPanel;

public class TitleScreen extends Screen {
    public TitleScreen(GameFrame f) { super(f); }

    @Override
    public void buildScreen() {
        JPanel col = Theme.column();
        col.add(Theme.label("AIDIQUETTE", 64, Theme.YELLOW));
        col.add(Theme.label("A first aid survival game", 18, Color.WHITE));
        col.add(Box.createVerticalStrut(40));
        col.add(Theme.c(Theme.btn("START", Theme.MAROON, e -> frame.showScreen("gender"))));
        col.add(Box.createVerticalStrut(14));
        col.add(Theme.c(Theme.btn("HOW TO PLAY", Theme.MAROON, e -> frame.showScreen("procedure"))));
        col.add(Box.createVerticalStrut(14));
        col.add(Theme.c(Theme.btn("QUIT", Theme.MAROON, e -> System.exit(0))));
        add(col);
    }
}
