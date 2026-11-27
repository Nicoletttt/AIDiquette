import javax.imageio.ImageIO;
import javax.swing.*;
import javax.swing.border.LineBorder;
import java.awt.*;
import java.awt.event.ActionListener;
import java.io.ByteArrayInputStream;
import java.io.File;
import java.util.Base64;
import java.util.HashMap;
import java.util.Map;

// AIDIQUETTE - a first aid survival game
//
// Files:  Main (start, look, asset loading)   Sfx (sounds and music)   Embedded (pasted sprites and sounds)
//         Model (game rules)   Levels (the 3 cases)   Stage (zoomed wound and talking characters)
//         Screens (menus)   GameScreen (gameplay)
// Online: add every file to the same project (OneCompiler Java Swing) and press Run.
// Laptop: put all the files in one folder, compile all the .java files, then run  java Main
//
// ===== SPRITES AND SOUNDS =====
// Every picture is listed in Art.java (with "#put ... here" notes for the artist).
// Every sound is listed at the top of Sfx.java. A missing picture shows a "?" box with its #tag.

public class Main {
    public static void main(String[] args) {
        Embedded.register();
        SwingUtilities.invokeLater(() -> new GameFrame().setVisible(true));
    }
}

// ===== LOOK =====

class Theme {
    static final Color MAROON = new Color(0x8B2635);
    static final Color RED = new Color(0xE03A1E);
    static final Color YELLOW = new Color(0xFFD23F);

    static Font font(int size) { return new Font(Font.MONOSPACED, Font.BOLD, size); }

    static JLabel label(String text, int size, Color color) {
        JLabel l = new JLabel(text, SwingConstants.CENTER);
        l.setFont(font(size));
        l.setForeground(color);
        l.setAlignmentX(Component.CENTER_ALIGNMENT);
        return l;
    }

    static <T extends JComponent> T c(T comp) {
        comp.setAlignmentX(Component.CENTER_ALIGNMENT);
        return comp;
    }

    static JPanel column() {
        JPanel p = new JPanel();
        p.setLayout(new BoxLayout(p, BoxLayout.Y_AXIS));
        p.setOpaque(false);
        return p;
    }

    static PixelButton btn(String text, Color color, ActionListener a) {
        PixelButton b = new PixelButton(text, color);
        b.addActionListener(a);
        Dimension d = new Dimension(280, 52);
        b.setPreferredSize(d);
        b.setMaximumSize(d);
        return b;
    }

    static void styleField(JComponent f) {
        f.setFont(font(20));
        f.setBackground(Color.WHITE);
        f.setForeground(Color.BLACK);
        f.setBorder(new LineBorder(Color.BLACK, 4));
        Dimension d = new Dimension(320, 46);
        f.setPreferredSize(d);
        f.setMaximumSize(d);
        f.setAlignmentX(Component.CENTER_ALIGNMENT);
    }
}

class PixelButton extends JButton {
    private final Color base;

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
        addActionListener(e -> Sfx.click()); // #snd_click on every button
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

// Loads files. Order: 1) Base64 text pasted into Embedded.java (online compilers)
//                     2) a file in an "assets" folder next to the program (laptop)
class Assets {
    private static final Map<String, String> EMBEDDED = new HashMap<>();
    private static final Map<String, byte[]> bytesCache = new HashMap<>();
    private static final Map<String, Image> imageCache = new HashMap<>();

    static void embed(String name, String base64) { EMBEDDED.put(name, base64); }

    // Raw file bytes (images and sounds), or null if the file doesn't exist
    static byte[] bytes(String name) {
        if (bytesCache.containsKey(name)) return bytesCache.get(name);
        byte[] data = null;
        try {
            if (EMBEDDED.containsKey(name)) data = Base64.getMimeDecoder().decode(EMBEDDED.get(name));
            else {
                File f = new File("assets/" + name);
                if (f.exists()) data = java.nio.file.Files.readAllBytes(f.toPath());
            }
        } catch (Exception ignored) { }
        bytesCache.put(name, data);
        return data;
    }

    // The image, or null if it doesn't exist
    static Image get(String name) {
        if (imageCache.containsKey(name)) return imageCache.get(name);
        Image img = null;
        byte[] data = bytes(name);
        try {
            if (data != null) img = ImageIO.read(new ByteArrayInputStream(data));
        } catch (Exception ignored) { }
        imageCache.put(name, img);
        return img;
    }
}

// Draws a sprite, or a "?" box with its #tag when the sprite doesn't exist yet
class Sprites {
    static String tag(String file) { return "#" + file.replace(".png", ""); }

    // width divided by height of a sprite (a placeholder counts as 1 to 2)
    static double ratio(String file) {
        Image img = Assets.get(file);
        if (img != null && img.getHeight(null) > 0) return (double) img.getWidth(null) / img.getHeight(null);
        return 0.5;
    }

    static void drawBox(Graphics2D g0, String file, int x, int y, int w, int h) {
        Graphics2D g = (Graphics2D) g0.create();
        Image img = Assets.get(file);
        if (img != null) {
            g.setRenderingHint(RenderingHints.KEY_INTERPOLATION, RenderingHints.VALUE_INTERPOLATION_NEAREST_NEIGHBOR);
            g.drawImage(img, x, y, w, h, null);
        } else placeholder(g, x, y, w, h, file);
        g.dispose();
    }

    // Sprite standing with its feet at (cx, by)
    static void draw(Graphics2D g, String file, int cx, int by, int w, int h) {
        drawBox(g, file, cx - w / 2, by - h, w, h);
    }

    static void placeholder(Graphics2D g0, int x, int y, int w, int h, String file) {
        Graphics2D g = (Graphics2D) g0.create();
        g.setColor(new Color(0x3A3A4F));
        g.fillRect(x, y, w, h);
        g.setColor(Color.WHITE);
        g.setStroke(new BasicStroke(2f, BasicStroke.CAP_BUTT, BasicStroke.JOIN_MITER, 10f, new float[]{5f, 4f}, 0f));
        g.drawRect(x + 1, y + 1, w - 3, h - 3);
        boolean cap = w >= 80 && h >= 60;
        g.setFont(Theme.font(Math.max(10, Math.min(120, Math.min(w, h) * 2 / 3))));
        FontMetrics fm = g.getFontMetrics();
        g.drawString("?", x + (w - fm.stringWidth("?")) / 2, y + (h + fm.getAscent() - fm.getDescent()) / 2 - (cap ? 10 : 0));
        if (cap) {
            String t = tag(file);
            g.setFont(Theme.font(w < 120 ? 9 : 12));
            fm = g.getFontMetrics();
            g.drawString(t, Math.max(x + 3, x + (w - fm.stringWidth(t)) / 2), y + h - 12);
        }
        g.dispose();
    }
}
