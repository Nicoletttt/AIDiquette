package screens;

import main.GameFrame;
import ui.Theme;

import java.awt.Color;
import java.awt.Dimension;
import java.awt.Graphics;
import java.awt.Graphics2D;
import javax.swing.Box;
import javax.swing.JLabel;
import javax.swing.JPanel;

// ===== PROCEDURE =====
// Explains how to play. It opens from the title screen.
public class ProcedureScreen extends Screen {
    public ProcedureScreen(GameFrame f) { super(f); }

    @Override
    public void buildScreen() {
        JLabel body = new JLabel("<html><div style='width:600px'>"
                + "Someone is hurt and YOU are the only one who can help.<br><br>"
                + "1. Choose a mode, read the situation, then press PLAY.<br><br>"
                + "2. Characters talk to you. Press CONTINUE to read each line.<br><br>"
                + "3. Pick the right choice for every first aid step. Watch the wound change as you treat it.<br><br>"
                + "4. Each wrong choice costs one heart. Lose all five and you must try again.<br><br>"
                + "5. Lola Pilar asks questions to guide you. Press HINT for a more direct clue."
                + "</div></html>");
        body.setFont(Theme.font(15));
        body.setForeground(Color.WHITE);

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
        box.setBorder(new javax.swing.border.EmptyBorder(24, 32, 24, 32));
        box.add(body);

        JPanel col = Theme.column();
        col.add(Theme.label("PROCEDURE", 40, Theme.YELLOW));
        col.add(Box.createVerticalStrut(12));
        col.add(Theme.c(box));
        col.add(Box.createVerticalStrut(16));
        col.add(Theme.c(Theme.btn("BACK", Theme.MAROON, e -> frame.showScreen("title"))));
        add(col);
    }
}
