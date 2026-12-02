package ui;

import entity.Patient;
import main.GameFrame;
import mechanics.GameManager;
import util.ImageLoader;

import java.awt.AlphaComposite;
import java.awt.BasicStroke;
import java.awt.Color;
import java.awt.Dimension;
import java.awt.Graphics;
import java.awt.Graphics2D;
import java.awt.Image;
import java.awt.RadialGradientPaint;
import java.awt.RenderingHints;
import java.awt.geom.Point2D;
import java.awt.geom.RoundRectangle2D;
import java.awt.image.BufferedImage;
import javax.swing.JPanel;

// ===== STAGE: the zoomed-in wound and the characters who slide in to talk =====

public class Stage extends JPanel {
    private final GameFrame frame;
    private String speakerFile;     // sprite of the character who is talking, or null
    private boolean speakerLeft;
    private float slide = 1f;       // 0 is off screen, 1 is in place
    private boolean leaving;
    private int shakeTicks, popTicks, flashTicks, shoutTicks;
    private String shout;

    public Stage(GameFrame frame) {
        this.frame = frame;
        setOpaque(false);
        setPreferredSize(new Dimension(900, 380));
    }

    public void reset() {
        speakerFile = null;
        leaving = false;
        shakeTicks = popTicks = flashTicks = shoutTicks = 0;
        shout = null;
    }

    // A character slides in from the left or right side
    public void speak(String file, boolean left) {
        if (file.equals(speakerFile) && !leaving) return;
        speakerFile = file;
        speakerLeft = left;
        slide = 0f;
        leaving = false;
    }

    // The talking character slides back out
    public void hideSpeaker() { if (speakerFile != null) leaving = true; }

    // Patient reacts to a wrong choice: the view shakes, flashes red and shows the cry
    public void hurt(String cry) {
        shakeTicks = 14;
        flashTicks = 10;
        shoutTicks = 40;
        shout = cry;
    }

    // Small zoom pop when something was done right
    public void pop() { popTicks = 8; }

    // Called about 30 times a second. Returns true when something changed and needs repainting.
    public boolean tick() {
        boolean changed = false;
        if (speakerFile != null) {
            if (leaving) {
                slide = Math.max(0f, slide - 0.12f);
                changed = true;
                if (slide <= 0f) { speakerFile = null; leaving = false; }
            } else if (slide < 1f) {
                slide = Math.min(1f, slide + 0.12f);
                changed = true;
            }
        }
        if (shakeTicks > 0) { shakeTicks--; changed = true; }
        if (popTicks > 0) { popTicks--; changed = true; }
        if (flashTicks > 0) { flashTicks--; changed = true; }
        if (shoutTicks > 0) {
            if (--shoutTicks == 0) shout = null;
            changed = true;
        }
        return changed;
    }

    @Override
    protected void paintComponent(Graphics g0) {
        Graphics2D g = (Graphics2D) g0.create();
        GameManager gm = frame.gm;
        if (gm.currentScenario == null) { g.dispose(); return; }
        g.setRenderingHint(RenderingHints.KEY_ANTIALIASING, RenderingHints.VALUE_ANTIALIAS_ON);
        int w = getWidth(), h = getHeight();
        Patient pt = gm.getPatient();

        // WOUND CLOSE-UP for the current stage: #chef_woundN / #carpenter_woundN / #worker_woundN
        // (N = questionIndex + 1). Drawn as a cutout on the level background. If missing, a framed "?" box with the tag is shown.
        String file = pt.woundFile(gm.questionIndex);
        Image img = ImageLoader.load(file);
        boolean cutout = img != null;
        if (cutout) {   // a wound picture can be an animation: frames side by side (for example water pouring)
            int n = Art.frames(file, img.getWidth(null), img.getHeight(null));
            if (n > 1 && img instanceof BufferedImage) {
                int frameW = img.getWidth(null) / n;
                int idx = (int) ((System.currentTimeMillis() / Art.FRAME_MS) % n);
                img = ((BufferedImage) img).getSubimage(idx * frameW, 0, frameW, img.getHeight(null));
            }
        }
        if (!cutout) {
            g.setColor(new Color(0, 0, 0, 110));
            g.fillRoundRect(0, 0, w, h, 20, 20);
        }

        // the wound close-up, centered
        int fh = h - 36, fw = Math.min(fh * 176 / 112, w - 420), fx = (w - fw) / 2, fy = 18;   // grows with the window
        Graphics2D f = (Graphics2D) g.create();
        float pop = popTicks > 0 ? 1f - 0.06f * popTicks / 8f : 1f;
        int shake = shakeTicks > 0 ? (int) (Math.sin(shakeTicks * 1.9) * 9) : 0;
        f.translate(shake + w / 2.0, fy + fh / 2.0);
        f.scale(pop, pop);
        f.translate(-w / 2.0, -(fy + fh / 2.0));
        RoundRectangle2D.Float frameShape = new RoundRectangle2D.Float(fx, fy, fw, fh, 30, 30);
        if (cutout) {
            double sc = Math.min((double) fw / img.getWidth(null), (double) fh / img.getHeight(null));
            int iw = (int) (img.getWidth(null) * sc), ih = (int) (img.getHeight(null) * sc);
            Image shown = img;
            if (flashTicks > 0) { // tint the cutout red, only where the picture is not transparent
                BufferedImage tint = new BufferedImage(iw, ih, BufferedImage.TYPE_INT_ARGB);
                Graphics2D tg = tint.createGraphics();
                tg.setRenderingHint(RenderingHints.KEY_INTERPOLATION, RenderingHints.VALUE_INTERPOLATION_NEAREST_NEIGHBOR);
                tg.drawImage(img, 0, 0, iw, ih, null);
                tg.setComposite(AlphaComposite.SrcAtop.derive(Math.min(1f, 0.15f + flashTicks * 0.05f)));
                tg.setColor(new Color(220, 0, 0));
                tg.fillRect(0, 0, iw, ih);
                tg.dispose();
                shown = tint;
            }
            f.setRenderingHint(RenderingHints.KEY_INTERPOLATION, RenderingHints.VALUE_INTERPOLATION_NEAREST_NEIGHBOR);
            f.drawImage(shown, fx + (fw - iw) / 2, fy + (fh - ih) / 2, iw, ih, null);
        } else {
            f.setColor(new Color(0x111118));
            f.fill(frameShape);
            f.setClip(frameShape);
            Sprites.placeholder(f, fx, fy, fw, fh, file);
            // dark edges make it look like a zoom lens
            f.setPaint(new RadialGradientPaint(new Point2D.Float(w / 2f, fy + fh / 2f), Math.max(fw, fh) * 0.62f,
                new float[]{0.55f, 1f}, new Color[]{new Color(0, 0, 0, 0), new Color(0, 0, 0, 190)}));
            f.fillRect(fx, fy, fw, fh);
            if (flashTicks > 0) {
                f.setColor(new Color(220, 0, 0, 25 + flashTicks * 9));
                f.fillRect(fx, fy, fw, fh);
            }
            f.setClip(null);
            f.setColor(Color.WHITE);
            f.setStroke(new BasicStroke(5f));
            f.draw(frameShape);
        }
        // label in the corner
        String tag = "ZOOM: " + pt.getName() + " (" + pt.getInjuryType() + ")";
        f.setFont(Theme.font(13));
        int tw = f.getFontMetrics().stringWidth(tag);
        f.setColor(new Color(0, 0, 0, 190));
        f.fillRoundRect(fx + 12, fy + 12, tw + 16, 26, 10, 10);
        f.setColor(Color.WHITE);
        f.drawString(tag, fx + 20, fy + 30);
        // the patient's cry
        if (shout != null) {
            f.setFont(Theme.font(40));
            int sw = f.getFontMetrics().stringWidth(shout);
            int bx = w / 2 - sw / 2, by = fy + 90;
            f.setColor(Color.BLACK);
            f.fillRoundRect(bx - 16, by - 46, sw + 32, 66, 20, 20);
            f.setColor(Color.WHITE);
            f.fillRoundRect(bx - 12, by - 42, sw + 24, 58, 16, 16);
            f.setColor(Theme.RED);
            f.drawString(shout, bx, by);
        }
        f.dispose();

        // TALKING CHARACTER slides in from the side: #player_male/#player_female (left), #lola, #chef_face/#carpenter_face/#worker_face
        // (and their _hurt versions). The exact sprite is chosen in GameScreen.nextLine().
        if (speakerFile != null) {
            int sh = (int) (h * 1.35);
            double ratio = Sprites.ratio(speakerFile);
            int sw = (int) (sh * ratio);
            int maxW = (int) (w * 0.35);
            if (sw > maxW) { sw = maxW; sh = (int) (sw / ratio); }
            float e = 1f - (1f - slide) * (1f - slide) * (1f - slide);
            int target = speakerLeft ? 10 : w - sw - 10;
            int offscreen = speakerLeft ? -sw - 30 : w + 30;
            int x = Math.round(offscreen + (target - offscreen) * e);
            int gap = (int)(sh * (ratio < 1 ? 0.14 : 0.17));
            Sprites.drawBox(g, speakerFile, x, h - sh + gap, sw, sh);
        }
        g.dispose();
    }
}
