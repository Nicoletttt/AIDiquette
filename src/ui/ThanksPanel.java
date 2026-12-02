package ui;

import java.awt.Color;
import java.awt.Component;
import java.awt.Dimension;
import java.awt.Graphics;
import java.awt.Graphics2D;
import javax.swing.Box;
import javax.swing.BoxLayout;
import javax.swing.JLabel;
import javax.swing.JPanel;

// ===== THANK YOU MESSAGE =====
// A bordered box shown after the certificate.
public class ThanksPanel extends JPanel {

    public ThanksPanel() {
        setOpaque(false);
        setLayout(new BoxLayout(this, BoxLayout.Y_AXIS));
        setBorder(new javax.swing.border.EmptyBorder(24, 32, 24, 32));

        JLabel heading = Theme.label("From All of Us \u2014 Thank You, First Aid Hero!", 20, Theme.YELLOW);
        JLabel body = new JLabel("<html><div style='text-align:center;width:620px'>"
                + "Thank you for playing our game and dedicating your time to learning how to properly first aid injured people \u2014 "
                + "your commitment to being prepared is truly admirable, and it could one day mean the world to someone in need. "
                + "Every level you completed brought you closer to being the calm, capable helper others can count on."
                + "<br><br>A Reminder to Carry With You: Always check the scene for safety before rushing in, "
                + "call for emergency help when needed, and provide care only within your training. "
                + "Stay calm, act with confidence, and never hesitate to lend a hand \u2014 because your knowledge saves lives. "
                + "Thank you for playing, and stay ready to be someone's hero!</div></html>");
        body.setFont(Theme.font(14));
        body.setForeground(Color.WHITE);
        body.setAlignmentX(Component.CENTER_ALIGNMENT);

        add(Theme.c(heading));
        add(Box.createVerticalStrut(16));
        add(body);
    }

    @Override
    public Dimension getMaximumSize() { return getPreferredSize(); }

    // border: black edge, white border, maroon inside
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
}
