package screens;

import main.GameFrame;
import ui.PixelButton;
import ui.Theme;

import java.awt.Color;
import java.awt.Dimension;
import java.awt.FlowLayout;
import javax.swing.Box;
import javax.swing.JLabel;
import javax.swing.JPanel;

public class ModeScreen extends Screen {
    private final String[] modes = {"EASY", "MEDIUM", "HARD"};
    private final String[] names = {"BURN", "OPEN WOUND", "BROKEN BONE"};
    private final String[] who = {"(CHEF)", "(CARPENTER)", "(WORKER)"};
    private final PixelButton[] lv = new PixelButton[3];
    private final JLabel greet = Theme.label("", 20, Color.WHITE);

    private PixelButton play;
    private int selected;     // the chosen level, or 0 if none yet

    public ModeScreen(GameFrame f) { super(f); }

    @Override
    public void buildScreen() {
        JPanel col = Theme.column();
        col.add(Theme.label("SELECT MODE", 48, Theme.YELLOW));
        col.add(greet);
        col.add(Box.createVerticalStrut(30));

        JPanel row = new JPanel(new FlowLayout(FlowLayout.CENTER, 20, 0));
        row.setOpaque(false);
        for (int i = 0; i < 3; i++) {
            final int n = i + 1;
            lv[i] = Theme.btn("", Theme.MAROON, e -> {
                selected = n;
                refresh();
            });
            lv[i].setFont(Theme.font(18));
            lv[i].setPreferredSize(new Dimension(260, 200));
            row.add(lv[i]);
        }
        col.add(Theme.c(row));
        col.add(Box.createVerticalStrut(24));
        play = Theme.btn("PLAY", Theme.RED, e -> {
            frame.gm.selectMode(selected);
            frame.showScreen("story");
        });
        col.add(Theme.c(play));
        col.add(Box.createVerticalStrut(10));
        col.add(Theme.c(Theme.btn("BACK", Theme.MAROON, e -> frame.showScreen("setup"))));
        add(col);
    }

    @Override
    public void onShow() {
        greet.setText("Hello, " + frame.gm.player.getName() + "! Choose a mode.");
        selected = 0;
        refresh();
    }

    // updates the three mode buttons and the PLAY button
    private void refresh() {
        for (int i = 0; i < 3; i++) {
            boolean open = i < frame.gm.unlocked;
            String body = open ? names[i] + "<br>" + who[i] : "LOCKED";
            lv[i].setText("<html><center>LEVEL " + (i + 1) + "<br>" + modes[i] + "<br><br>" + body + "</center></html>");
            lv[i].setEnabled(open);
            lv[i].setBase(selected == i + 1 ? Theme.RED : Theme.MAROON);
        }
        play.setEnabled(selected > 0);
    }
}
