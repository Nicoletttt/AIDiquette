package screens;

import main.GameFrame;
import ui.Art;
import ui.Sprites;
import ui.Theme;
import util.ImageLoader;

import java.awt.Color;
import java.awt.GradientPaint;
import java.awt.Graphics;
import java.awt.Graphics2D;
import java.awt.GridBagLayout;
import java.awt.Image;
import javax.swing.JPanel;

public abstract class Screen extends JPanel {
    protected final GameFrame frame;

    Screen(GameFrame frame) {
        this.frame = frame;
        setLayout(new GridBagLayout());
    }

    public abstract void buildScreen();

    public void onShow() { }

    // Menus use #bg_menu
    String backgroundFile() { return Art.BG_MENU; }

    // Story, gameplay and result screens use #bg_level1, #bg_level2 or #bg_level3 (or #bg_menu if that one is missing)
    protected String levelBackground() {
        String f = Art.bgLevel(frame.gm.levelNo);
        return ImageLoader.load(f) != null ? f : Art.BG_MENU;
    }

    @Override
    protected void paintComponent(Graphics g0) {
        Graphics2D g = (Graphics2D) g0;
        Image bg = ImageLoader.load(backgroundFile()); // #bg_menu / #bg_levelN
        if (bg != null) {
            g.drawImage(bg, 0, 0, getWidth(), getHeight(), this);
            if (this instanceof GameScreen || this instanceof SituationScreen
                    || (this instanceof ResultScreen && !backgroundFile().equals(Art.BG_MENU))) {
                // dark overlay for the gameplay screen, so the text is easier to read
                g.setColor(new Color(0, 0, 0, 120));
                g.fillRect(0, 0, getWidth(), getHeight());
            }
        } else {
            // placeholder background with its tag
            g.setPaint(new GradientPaint(0, 0, new Color(0x1B1B2F), 0, getHeight(), new Color(0x4A1420)));
            g.fillRect(0, 0, getWidth(), getHeight());
            g.setColor(new Color(255, 255, 255, 90));
            g.setFont(Theme.font(14));
            g.drawString("BACKGROUND MISSING: " + Sprites.tag(backgroundFile()), 12, getHeight() - 10);
        }
    }
}
