package screens;

import entity.Player;
import main.GameFrame;
import mechanics.GameManager;
import ui.Art;
import ui.CertificatePanel;
import ui.ThanksPanel;
import ui.Theme;
import util.SoundPlayer;

import java.awt.Color;
import java.awt.Component;
import java.awt.Dimension;
import java.awt.FlowLayout;
import java.awt.Font;
import java.awt.Graphics;
import java.awt.Graphics2D;
import javax.swing.Box;
import javax.swing.JLabel;
import javax.swing.JPanel;

public class ResultScreen extends Screen {
    private final JLabel head = Theme.label("", 46, Theme.YELLOW);
    private final JLabel stars = Theme.label("", 38, Theme.YELLOW);
    private final JLabel msg = new JLabel();
    private final JPanel row = new JPanel(new FlowLayout(FlowLayout.CENTER, 14, 0));
    private final CertificatePanel cert = new CertificatePanel();
    private final ThanksPanel thanks = new ThanksPanel();
    private final JLabel note = new JLabel();
    private final JPanel noteBox = new JPanel() {   // bordered box for the level 3 message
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

    private boolean finale;   // true from the congratulations screen up to the thank-you message

    public ResultScreen(GameFrame f) { super(f); }

    @Override String backgroundFile() { return finale ? Art.BG_MENU : levelBackground(); } // #bg_levelN, then #bg_menu

    @Override
    public void buildScreen() {
        stars.setFont(new Font("Segoe UI Symbol", Font.BOLD, 38));
        msg.setFont(Theme.font(17));
        msg.setForeground(Color.WHITE);
        msg.setAlignmentX(Component.CENTER_ALIGNMENT);
        row.setOpaque(false);
        JPanel col = Theme.column();
        col.add(Theme.c(cert));
        col.add(Theme.c(thanks));
        col.add(head);
        col.add(Box.createVerticalStrut(8));
        col.add(stars);
        col.add(Box.createVerticalStrut(18));
        col.add(msg);
        col.add(Box.createVerticalStrut(14));
        note.setFont(Theme.font(15));
        note.setForeground(Color.WHITE);
        noteBox.setOpaque(false);
        noteBox.setBorder(new javax.swing.border.EmptyBorder(22, 28, 22, 28));
        noteBox.add(note);
        col.add(Theme.c(noteBox));
        col.add(Box.createVerticalStrut(20));
        col.add(row);
        add(col);
    }

    private void html(String text) {
        msg.setText("<html><div style='text-align:center;width:620px'>" + text.replace("\n", "<br>") + "</div></html>");
    }

    // shows the congratulations message on the menu background
    private void showCongrats() {
        finale = true;
        head.setText("CONGRATULATIONS!");
        for (Component part : head.getParent().getComponents())
            part.setVisible(part != cert && part != thanks && part != stars && part != msg);
        row.removeAll();
        row.add(Theme.btn("VIEW CERTIFICATE", Theme.RED, e -> showCertificate()));
        revalidate();
        repaint();
    }

    // shows the certificate picture
    private void showCertificate() {
        for (Component part : head.getParent().getComponents()) part.setVisible(part == cert || part == row);
        row.removeAll();
        row.add(Theme.btn("NEXT", Theme.RED, e -> showThanks()));
        row.setBorder(new javax.swing.border.EmptyBorder(16, 0, 0, 0));
        revalidate();
        repaint();
    }

    // shows the thank-you message
    private void showThanks() {
        for (Component part : head.getParent().getComponents()) part.setVisible(part == thanks || part == row);
        row.removeAll();
        row.add(Theme.btn("BACK TO MENU", Theme.MAROON, e -> frame.showScreen("title")));
        revalidate();
        repaint();
    }

    @Override
    public void onShow() {
        GameManager gm = frame.gm;
        Player p = gm.player;
        row.removeAll();
        row.setBorder(null);
        finale = false;
        for (Component part : head.getParent().getComponents()) part.setVisible(part != cert && part != thanks);
        noteBox.setVisible(false);
        if (gm.won()) {
            SoundPlayer.win(); // #snd_win
            int s = gm.stars();
            head.setText("LEVEL COMPLETE!");
            StringBuilder st = new StringBuilder();
            for (int i = 0; i < 3; i++) st.append(i < s ? "\u2605" : "\u2606");
            stars.setText(st.toString());
            if (gm.levelNo == 3) {
                html(gm.getPatient().thank(p.getName()));
                note.setText("<html><div style='text-align:center;width:580px'>"
                        + "You've conquered all 3 levels of the AIDiquette First Aid Simulator "
                        + "and proven you know the proper way to first aid people when it matters most. "
                        + "As a result, you will receive a Certificate of Completion."
                        + "<br><br>Just click the button below to view your certificate and celebrate this well-earned achievement!</div></html>");
                cert.setPlayerName(p.getName());
                row.add(Theme.btn("NEXT", Theme.RED, e -> showCongrats()));
            } else {
                html(gm.getPatient().thank(p.getName()));
                row.add(Theme.btn("NEXT LEVEL", Theme.RED, e -> {
                    gm.selectMode(gm.levelNo + 1);
                    frame.showScreen("story");
                }));
            }
        } else {
            SoundPlayer.fail(); // #snd_fail
            head.setText("GAME OVER");
            stars.setText("\u2606\u2606\u2606");
            html(gm.getPatient().getName() + " couldn't be saved this time.\nRemember: the right item at the right time. Try again!");
            row.add(Theme.btn("RETRY", Theme.RED, e -> {
                gm.retry();
                frame.showScreen("game");
            }));
        }

        if (!(gm.won() && gm.levelNo == 3)) {   // level 3 win shows only NEXT
            row.add(Theme.btn("LEVEL SELECT", Theme.MAROON, e -> frame.showScreen("levels")));
        }
        row.revalidate();
        row.repaint();
    }
}
