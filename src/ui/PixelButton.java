package ui;

import util.SoundPlayer;

import java.awt.Color;
import java.awt.Cursor;
import java.awt.Graphics;
import java.awt.Graphics2D;
import javax.swing.JButton;

public class PixelButton extends JButton {
    private Color base;

    PixelButton(String text, Color base) {
        super(text);
        this.base = base;
        setContentAreaFilled(false);
        setFocusPainted(false);
        setBorderPainted(false);
        setRolloverEnabled(true);
        setForeground(Color.WHITE);
        setFont(Theme.font(16));
        setCursor(Cursor.getPredefinedCursor(Cursor.HAND_CURSOR));
        addActionListener(e -> SoundPlayer.click()); // #snd_click on every button
    }

    // changes the button color (used to highlight the chosen mode)
    public void setBase(Color color) {
        base = color;
        repaint();
    }

    @Override
    protected void paintComponent(Graphics g0) {
        Graphics2D g = (Graphics2D) g0.create();
        Color c = !isEnabled() ? new Color(0x555555) : getModel().isRollover() ? base.brighter() : base;
        g.setColor(Color.WHITE);
        g.fillRoundRect(0, 0, getWidth(), getHeight(), 18, 18);
        g.setColor(c);
        g.fillRoundRect(3, 3, getWidth() - 6, getHeight() - 6, 14, 14);
        g.dispose();
        super.paintComponent(g0);
    }
}
