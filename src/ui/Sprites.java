package ui;

import util.ImageLoader;

import java.awt.BasicStroke;
import java.awt.Color;
import java.awt.FontMetrics;
import java.awt.Graphics2D;
import java.awt.Image;
import java.awt.RenderingHints;

// Draws a sprite, or a "?" box with its #tag when the sprite doesn't exist yet
public class Sprites {
    public static String tag(String file) { return "#" + file.replace(".png", ""); }

    // width divided by height of a sprite (a placeholder counts as 1 to 2)
    static double ratio(String file) {
        Image img = ImageLoader.load(file);
        if (img != null && img.getHeight(null) > 0) {
            int frames = Art.frames(file, img.getWidth(null), img.getHeight(null));
            return (double) (img.getWidth(null) / frames) / img.getHeight(null);   // one frame, not the whole sheet
        }
        return 0.5;
    }

    public static void drawBox(Graphics2D g0, String file, int x, int y, int w, int h) {
        Graphics2D g = (Graphics2D) g0.create();
        Image img = ImageLoader.load(file);
        if (img != null) {
            g.setRenderingHint(RenderingHints.KEY_INTERPOLATION, RenderingHints.VALUE_INTERPOLATION_NEAREST_NEIGHBOR);
            int frames = Art.frames(file, img.getWidth(null), img.getHeight(null));
            int fw = img.getWidth(null) / frames;
            int idx = (int) ((System.currentTimeMillis() / Art.FRAME_MS) % frames);   // which frame to show right now
            g.drawImage(img, x, y, x + w, y + h, idx * fw, 0, (idx + 1) * fw, img.getHeight(null), null);
        } else placeholder(g, x, y, w, h, file);
        g.dispose();
    }

    // Sprite standing with its feet at (cx, by)
    public static void draw(Graphics2D g, String file, int cx, int by, int w, int h) {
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
