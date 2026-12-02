package screens;

import main.GameFrame;
import ui.Art;
import ui.Sprites;
import ui.Theme;

import java.awt.Color;
import java.awt.Cursor;
import java.awt.Dimension;
import java.awt.FlowLayout;
import java.awt.Graphics;
import java.awt.Graphics2D;
import java.awt.event.MouseAdapter;
import java.awt.event.MouseEvent;
import javax.swing.Box;
import javax.swing.JPanel;

public class GenderScreen extends Screen {
    public GenderScreen(GameFrame f) { super(f); }

    private class Card extends JPanel {
        final String gender;
        boolean hover;

        Card(String gender) {
            this.gender = gender;
            setPreferredSize(new Dimension(210, 280));
            setOpaque(false);
            setCursor(Cursor.getPredefinedCursor(Cursor.HAND_CURSOR));
            addMouseListener(new MouseAdapter() {
                @Override public void mouseClicked(MouseEvent e) {
                    frame.gm.player.setGender(Card.this.gender);
                    frame.showScreen("setup");
                }
                @Override public void mouseEntered(MouseEvent e) { hover = true; repaint(); }
                @Override public void mouseExited(MouseEvent e) { hover = false; repaint(); }
            });
        }

        @Override
        protected void paintComponent(Graphics g0) {
            Graphics2D g = (Graphics2D) g0;
            g.setColor(Color.WHITE);
            g.fillRoundRect(0, 0, getWidth(), getHeight() - 50, 30, 30);
            g.setColor(hover ? Theme.MAROON.brighter() : Theme.MAROON);
            g.fillRoundRect(4, 4, getWidth() - 8, getHeight() - 58, 26, 26);
            // #player_male / #player_female
            Sprites.draw(g, Art.player(gender), getWidth() / 2, 253, 135, 270);
            g.setColor(Color.WHITE);
            g.fillRoundRect(0, getHeight() - 44, getWidth(), 44, 20, 20);
            g.setColor(Theme.MAROON);
            g.fillRoundRect(3, getHeight() - 41, getWidth() - 6, 38, 16, 16);
            g.setColor(Color.WHITE);
            g.setFont(Theme.font(20));
            int tw = g.getFontMetrics().stringWidth(gender.toUpperCase());
            g.drawString(gender.toUpperCase(), (getWidth() - tw) / 2, getHeight() - 15);
        }
    }

    @Override
    public void buildScreen() {
        JPanel col = Theme.column();
        col.add(Theme.label("PLAYER", 54, Theme.YELLOW));
        new javax.swing.Timer(Art.FRAME_MS, e -> { if (isShowing()) repaint(); }).start();   // keeps the player animation moving
        col.add(Box.createVerticalStrut(20));
        JPanel row = new JPanel(new FlowLayout(FlowLayout.CENTER, 40, 0));
        row.setOpaque(false);
        row.add(new Card("Female"));
        row.add(new Card("Male"));
        col.add(row);
        col.add(Box.createVerticalStrut(20));
        col.add(Theme.c(Theme.btn("BACK", Theme.MAROON, e -> frame.showScreen("title"))));
        add(col);
    }
}
