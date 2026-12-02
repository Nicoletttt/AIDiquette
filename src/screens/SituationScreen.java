package screens;

import main.GameFrame;
import mechanics.GameManager;
import ui.Theme;

import java.awt.Color;
import java.awt.Component;
import java.awt.Dimension;
import java.awt.Graphics;
import java.awt.Graphics2D;
import javax.swing.Box;
import javax.swing.BoxLayout;
import javax.swing.JLabel;
import javax.swing.JPanel;

public class SituationScreen extends Screen {
    private final JLabel title = Theme.label("", 20, Theme.YELLOW);
    private final JLabel body = new JLabel();

    public SituationScreen(GameFrame f) { super(f); }

    @Override String backgroundFile() { return levelBackground(); } // #bg_levelN

    @Override
    public void buildScreen() {
        body.setFont(Theme.font(14));
        body.setForeground(Color.WHITE);
        body.setAlignmentX(Component.CENTER_ALIGNMENT);

        // the bordered box: black edge, white border, maroon inside
        JPanel box = new JPanel() {
            @Override
            protected void paintComponent(Graphics g0) {
                Graphics2D g = (Graphics2D) g0.create();
                int w = getWidth(), h = getHeight();
                g.setColor(Color.BLACK);
                g.fillRoundRect(0, 0, w, h, 40, 40);
                g.setColor(Color.WHITE);
                g.fillRoundRect(5, 5, w - 10, h - 10, 32, 32);
                g.setColor(Theme.MAROON);
                g.fillRoundRect(11, 11, w - 22, h - 22, 22, 22);
                g.dispose();
            }

            @Override
            public Dimension getMaximumSize() { return getPreferredSize(); }
        };
        box.setOpaque(false);
        box.setLayout(new BoxLayout(box, BoxLayout.Y_AXIS));
        box.setBorder(new javax.swing.border.EmptyBorder(24, 32, 24, 32));
        box.add(title);
        box.add(Box.createVerticalStrut(12));
        box.add(body);

        JLabel warning = Theme.label("WARNING: This level shows injuries, blood and gore.", 15, Color.BLACK);
        warning.setOpaque(true);
        warning.setBackground(Theme.YELLOW);
        warning.setBorder(new javax.swing.border.EmptyBorder(7, 16, 7, 16));

        JPanel col = Theme.column();
        col.add(Theme.label("SITUATION", 40, Theme.YELLOW));
        col.add(Box.createVerticalStrut(10));
        col.add(Theme.c(box));
        col.add(Box.createVerticalStrut(12));
        col.add(warning);
        col.add(Box.createVerticalStrut(12));
        col.add(Theme.c(Theme.btn("PLAY", Theme.RED, e -> frame.showScreen("game"))));
        col.add(Box.createVerticalStrut(8));
        col.add(Theme.c(Theme.btn("BACK", Theme.MAROON, e -> frame.showScreen("levels"))));
        add(col);
    }

    @Override
    public void onShow() {
        GameManager gm = frame.gm;
        title.setText(gm.currentScenario.getTitle());
        body.setText("<html><div style='text-align:center;width:620px'>" + gm.storyText().replace("\n\n", "<br><br>") + "</div></html>");
    }
}
