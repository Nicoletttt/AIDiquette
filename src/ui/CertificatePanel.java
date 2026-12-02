package ui;

import screens.Screen;
import util.ImageLoader;

import java.awt.BasicStroke;
import java.awt.Color;
import java.awt.Container;
import java.awt.Dimension;
import java.awt.Font;
import java.awt.Graphics;
import java.awt.Graphics2D;
import java.awt.Image;
import java.awt.RenderingHints;
import java.time.LocalDate;
import java.time.format.DateTimeFormatter;
import java.util.Locale;
import javax.swing.JComponent;
import javax.swing.SwingUtilities;

// ===== CERTIFICATE =====
// Shows assets/certificate/certificate.jpg after level 3, with the player's name and today's date.
public class CertificatePanel extends JComponent {
    static final String FILE = "certificate.jpg";
    private String playerName = "";

    public CertificatePanel() {
        // resize the picture when the window size changes
        addHierarchyBoundsListener(new java.awt.event.HierarchyBoundsAdapter() {
            @Override
            public void ancestorResized(java.awt.event.HierarchyEvent e) { revalidate(); }
        });
    }

    public void setPlayerName(String name) {
        playerName = name;
        repaint();
    }

    // as large as fits on the screen, leaving room for the button below
    @Override
    public Dimension getPreferredSize() {
        Container screen = SwingUtilities.getAncestorOfClass(Screen.class, this);
        Image img = ImageLoader.load(FILE);
        if (screen == null || img == null || screen.getWidth() == 0) return new Dimension(900, 506);
        double scale = Math.min((screen.getWidth() - 40.0) / img.getWidth(null),
                                (screen.getHeight() - 140.0) / img.getHeight(null));
        return new Dimension((int) (img.getWidth(null) * scale), (int) (img.getHeight(null) * scale));
    }

    @Override
    public Dimension getMaximumSize() { return getPreferredSize(); }

    @Override
    protected void paintComponent(Graphics g0) {
        Image img = ImageLoader.load(FILE);
        if (img == null) return;
        Graphics2D g = (Graphics2D) g0.create();
        g.setRenderingHint(RenderingHints.KEY_INTERPOLATION, RenderingHints.VALUE_INTERPOLATION_BICUBIC);
        g.setRenderingHint(RenderingHints.KEY_TEXT_ANTIALIASING, RenderingHints.VALUE_TEXT_ANTIALIAS_ON);
        g.scale((double) getWidth() / img.getWidth(null), (double) getHeight() / img.getHeight(null));
        g.drawImage(img, 0, 0, null);

        // The positions below are in pixels of the 1920 x 1080 picture.
        // name: centered above the long red line
        g.setColor(new Color(0x822832));
        int size = 72;
        g.setFont(new Font(Font.SERIF, Font.BOLD, size));
        // long names get smaller letters so the whole name fits on the line
        while (size > 12 && g.getFontMetrics().stringWidth(playerName) > 1080)
            g.setFont(new Font(Font.SERIF, Font.BOLD, --size));
        int x = 1238 - g.getFontMetrics().stringWidth(playerName) / 2;
        g.drawString(playerName, x, 540);

        // date: after "Date of Completion:"
        g.setColor(new Color(0x704E12));
        g.setFont(new Font(Font.SERIF, Font.BOLD, 23));
        g.drawString(LocalDate.now().format(DateTimeFormatter.ofPattern("MMMM d, yyyy", Locale.ENGLISH)), 930, 770);
        int w = img.getWidth(null), h = img.getHeight(null);
        g.setColor(Color.BLACK);
        g.setStroke(new BasicStroke(10));
        g.drawRect(5, 5, w - 10, h - 10);
        g.setColor(Color.WHITE);
        g.drawRect(15, 15, w - 30, h - 30);
        g.setColor(Theme.MAROON);
        g.drawRect(25, 25, w - 50, h - 50);
        g.dispose();
    }
}
