package ui;

import java.awt.Color;
import java.awt.Component;
import java.awt.Dimension;
import java.awt.Font;
import java.awt.event.ActionListener;
import javax.swing.BoxLayout;
import javax.swing.JComponent;
import javax.swing.JLabel;
import javax.swing.JPanel;
import javax.swing.SwingConstants;
import javax.swing.border.LineBorder;

public class Theme {
    public static final Color MAROON = new Color(0x8B2635);
    public static final Color RED = new Color(0xE03A1E);
    public static final Color YELLOW = new Color(0xFFD23F);

    public static Font font(int size) { return new Font("Verdana", Font.BOLD, size); }

    public static JLabel label(String text, int size, Color color) {
        JLabel l = new JLabel(text, SwingConstants.CENTER);
        l.setFont(font(size));
        l.setForeground(color);
        l.setAlignmentX(Component.CENTER_ALIGNMENT);
        return l;
    }

    public static <T extends JComponent> T c(T comp) {
        comp.setAlignmentX(Component.CENTER_ALIGNMENT);
        return comp;
    }

    public static JPanel column() {
        JPanel p = new JPanel();
        p.setLayout(new BoxLayout(p, BoxLayout.Y_AXIS));
        p.setOpaque(false);
        return p;
    }

    public static PixelButton btn(String text, Color color, ActionListener a) {
        PixelButton b = new PixelButton(text, color);
        b.addActionListener(a);
        Dimension d = new Dimension(280, 52);
        b.setPreferredSize(d);
        b.setMaximumSize(d);
        return b;
    }

    public static void styleField(JComponent f) {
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
