package screens;

import entity.Patient;
import entity.Player;
import main.GameFrame;
import mechanics.GameManager;
import mechanics.Line;
import ui.Art;
import ui.PixelButton;
import ui.Sprites;
import ui.Stage;
import ui.Theme;
import util.ImageLoader;
import util.SoundPlayer;

import java.awt.BorderLayout;
import java.awt.CardLayout;
import java.awt.Color;
import java.awt.Dimension;
import java.awt.FlowLayout;
import java.awt.Graphics;
import java.awt.Graphics2D;
import java.awt.GridBagLayout;
import java.awt.GridLayout;
import java.awt.event.ActionEvent;
import java.awt.event.MouseAdapter;
import java.awt.event.MouseEvent;
import java.util.ArrayDeque;
import java.util.ArrayList;
import java.util.Collections;
import java.util.Deque;
import java.util.List;
import javax.swing.AbstractAction;
import javax.swing.Action;
import javax.swing.BorderFactory;
import javax.swing.JComponent;
import javax.swing.JLabel;
import javax.swing.JOptionPane;
import javax.swing.JPanel;
import javax.swing.JTextArea;
import javax.swing.KeyStroke;
import javax.swing.border.EmptyBorder;
import javax.swing.border.LineBorder;

// ===== GAMEPLAY SCREEN =====
// Two phases:  1) characters talk, the player presses CONTINUE for every line
//              2) the player picks the right choice (A, B, C or D)

public class GameScreen extends Screen {
    private final Stage stage;
    private final JLabel titleLbl = Theme.label("", 20, Theme.YELLOW);
    private final HealthBar bar = new HealthBar();
    private PixelButton hintBtn, contBtn;
    private final CardLayout bottomCards = new CardLayout();
    private final JPanel bottom = new JPanel(bottomCards);
    private final JLabel nameplate = new JLabel(" ");
    private final JTextArea talk = new JTextArea(3, 40);
    private final JLabel progress = Theme.label("", 15, Color.WHITE);
    private final JPanel choicesPanel = new JPanel(new GridLayout(2, 2, 10, 8));
    private final PixelButton[] choiceBtns = new PixelButton[4];
    private final JLabel questionLbl = Theme.label("", 14, Theme.YELLOW);

    // dialogue state
    private final Deque<Line> queue = new ArrayDeque<>();
    private Line cur;
    private int shown;                 // how many letters of the current line are visible
    private boolean busy, finishAfter; // busy: dialogue is running. finishAfter: go to the result screen when it ends.

    public GameScreen(GameFrame f) {
        super(f);
        stage = new Stage(f);
        new javax.swing.Timer(30, e -> tick()).start();
    }

    @Override String backgroundFile() { return levelBackground(); } // #bg_levelN

    // The patient's health as 5 hearts. One wrong choice takes one heart.
    private class HealthBar extends JComponent {
        private final int size = 32, gap = 6;
        private final int total = Player.MAX_HEARTS;
        // ARRAY: holds the picture name of each heart icon on screen
        private final String[] heartIcons = new String[total];

        HealthBar() { setPreferredSize(new Dimension(total * size + (total - 1) * gap + 4, size + 4)); }

        @Override
        protected void paintComponent(Graphics g0) {
            Graphics2D g = (Graphics2D) g0.create();
            int full = frame.gm.player.getHearts();
            for (int i = 0; i < total; i++) {
                // #heart_full for every heart left, #heart_empty for every heart lost
                heartIcons[i] = i < full ? Art.HEART_FULL : Art.HEART_EMPTY;
            }
            for (int i = 0; i < heartIcons.length; i++) {
                Sprites.drawBox(g, heartIcons[i], 2 + i * (size + gap), 2, size, size);
            }
            g.dispose();
        }
    }

    @Override
    public void buildScreen() {
        setLayout(new BorderLayout(0, 8));
        setBorder(new EmptyBorder(24, 16, 24, 16));

        // top bar
        JPanel top = new JPanel(new BorderLayout(12, 0));
        top.setOpaque(false);
        top.add(bar, BorderLayout.WEST);
        top.add(titleLbl, BorderLayout.CENTER);
        JPanel right = new JPanel(new FlowLayout(FlowLayout.RIGHT, 8, 0));
        right.setOpaque(false);
        hintBtn = Theme.btn("HINT", new Color(0xB8860B), e -> {
            if (!busy) startDialogue(Collections.singletonList(new Line(Line.LOLA, frame.gm.getHint())));
        });
        hintBtn.setPreferredSize(new Dimension(90, 34));
        PixelButton menu = Theme.btn("MENU", Theme.MAROON, e -> {
            int r = JOptionPane.showConfirmDialog(frame, "Leave this case and go back to level select?", "Pause",
                JOptionPane.YES_NO_OPTION);
            if (r == JOptionPane.YES_OPTION) {
                queue.clear();
                busy = false;
                frame.showScreen("levels");
            }
        });
        menu.setPreferredSize(new Dimension(90, 34));
        right.add(hintBtn);
        right.add(menu);
        top.add(right, BorderLayout.EAST);
        add(top, BorderLayout.NORTH);

        // the stage (wound close-up and talking characters). Tapping it also continues the dialogue.
        add(stage, BorderLayout.CENTER);
        stage.addMouseListener(new MouseAdapter() {
            @Override public void mouseClicked(MouseEvent e) { advance(); }
        });

        // bottom, page 1: the dialogue box
        nameplate.setOpaque(true);
        nameplate.setForeground(Color.WHITE);
        nameplate.setFont(Theme.font(15));
        nameplate.setBorder(new EmptyBorder(3, 12, 3, 12));
        JPanel plateRow = new JPanel(new FlowLayout(FlowLayout.LEFT, 0, 0));
        plateRow.setOpaque(false);
        plateRow.add(nameplate);
        talk.setEditable(false);
        talk.setLineWrap(true);
        talk.setWrapStyleWord(true);
        talk.setFont(Theme.font(16));
        talk.setBackground(Color.WHITE);
        talk.setForeground(Color.BLACK);
        talk.setBorder(BorderFactory.createCompoundBorder(new LineBorder(Color.BLACK, 4), new EmptyBorder(6, 10, 6, 10)));
        contBtn = Theme.btn("CONTINUE >>", Theme.RED, e -> advance());
        contBtn.setPreferredSize(new Dimension(160, 60));
        JPanel contWrap = new JPanel(new GridBagLayout());
        contWrap.setOpaque(false);
        contWrap.add(contBtn);
        JPanel dialogue = new JPanel(new BorderLayout(8, 4));
        dialogue.setOpaque(false);
        dialogue.add(plateRow, BorderLayout.NORTH);
        dialogue.add(talk, BorderLayout.CENTER);
        dialogue.add(contWrap, BorderLayout.EAST);

        // bottom, page 2: the four choices. A and B are on the left, C and D on the right.
        for (int i = 0; i < 4; i++) {
            final int slot = i;
            choiceBtns[i] = Theme.btn("", Theme.MAROON, e -> onChoose(slot));
            choiceBtns[i].setFont(Theme.font(12));
            choiceBtns[i].setPreferredSize(new Dimension(430, 48));
        }
        choicesPanel.setOpaque(false);
        choicesPanel.add(choiceBtns[0]); // A  top left
        choicesPanel.add(choiceBtns[2]); // C  top right
        choicesPanel.add(choiceBtns[1]); // B  bottom left
        choicesPanel.add(choiceBtns[3]); // D  bottom right
        JPanel head = new JPanel(new GridLayout(2, 1));
        head.setOpaque(false);
        head.add(questionLbl);
        head.add(progress);
        JPanel items = new JPanel(new BorderLayout(0, 4));
        items.setOpaque(false);
        items.add(head, BorderLayout.NORTH);
        items.add(choicesPanel, BorderLayout.CENTER);

        bottom.setOpaque(false);
        bottom.add(dialogue, "dialogue");
        bottom.add(items, "items");
        bottom.setPreferredSize(new Dimension(900, 165));
        add(bottom, BorderLayout.SOUTH);

        // space or enter also continues
        Action next = new AbstractAction() {
            @Override public void actionPerformed(ActionEvent e) { advance(); }
        };
        getInputMap(WHEN_IN_FOCUSED_WINDOW).put(KeyStroke.getKeyStroke("SPACE"), "next");
        getInputMap(WHEN_IN_FOCUSED_WINDOW).put(KeyStroke.getKeyStroke("ENTER"), "next");
        getActionMap().put("next", next);
    }

    @Override
    public void onShow() {
        GameManager gm = frame.gm;
        Patient pt = gm.getPatient();
        titleLbl.setText(gm.currentScenario.getTitle());
        stage.reset();
        queue.clear();
        busy = false;
        finishAfter = false;
        cur = null;

        loadChoices();
        refresh();

        // opening scene
        List<Line> intro = new ArrayList<>();
        intro.add(new Line(Line.LOLA, "I can't kneel anymore, but I can watch. I'll ask you questions, " + gm.player.getName() + ". Listen carefully."));
        intro.add(new Line(Line.PATIENT, pt.getReactionText(), true));
        intro.add(new Line(Line.PLAYER, "Hold on! I'm going to help you."));
        if (GameManager.AUTO_CLUES) intro.add(new Line(Line.LOLA, gm.getHint()));
        startDialogue(intro);
    }

    // ----- dialogue -----

    private void startDialogue(List<Line> lines) {
        queue.clear();
        queue.addAll(lines);
        busy = true;
        finishAfter = frame.gm.won() || frame.gm.lost();
        hintBtn.setEnabled(false);
        bottomCards.show(bottom, "dialogue");
        nextLine();
    }

    private void nextLine() {
        cur = queue.poll();
        if (cur == null) { endDialogue(); return; }
        GameManager gm = frame.gm;
        Patient pt = gm.getPatient();
        String who;
        Color color;
        String file = null;
        boolean left = false;
        switch (cur.who) {
            case Line.PLAYER:
                who = gm.player.getName();
                color = Theme.RED;
                file = Art.player(gm.player.getGender());
                left = true;
                break;
            case Line.LOLA:
                who = gm.hintCharacter.getName();
                color = new Color(0x6B4C9A);
                file = gm.hintCharacter.getSprite();
                break;
            case Line.PATIENT:
                who = pt.getName();
                color = gm.currentScenario.getAccent().darker();
                // #chef_face / #carpenter_face / #worker_face, or the _hurt version when in pain
                file = cur.hurt && ImageLoader.load(pt.hurtFile()) != null ? pt.hurtFile() : pt.spriteFile();
                break;
            default: // narrator: no sprite
                who = "";
                color = new Color(0x444455);
        }
        if (file == null) stage.hideSpeaker();
        else stage.speak(file, left);
        nameplate.setText(who.toUpperCase());
        nameplate.setBackground(color);
        nameplate.setVisible(!who.isEmpty());
        shown = 0;
        talk.setText("");
        contBtn.setText("SKIP >>");
    }

    // Continue: first press shows the whole line, second press goes to the next line
    private void advance() {
        if (!busy || cur == null) return;
        if (shown < cur.text.length()) {
            shown = cur.text.length();
            talk.setText(cur.text);
            contBtn.setText("CONTINUE >>");
        } else nextLine();
    }

    private void endDialogue() {
        busy = false;
        cur = null;
        stage.hideSpeaker();
        if (finishAfter) {
            finishAfter = false;
            frame.showScreen("result");
            return;
        }
        bottomCards.show(bottom, "items");
        hintBtn.setEnabled(true);
    }

    // about 30 times a second: types the text letter by letter and animates the stage
    private int beat;   // counts ticks, used to animate hearts and characters

    private void tick() {
        if (!isShowing()) return;
        boolean changed = stage.tick();
        if (busy && cur != null && shown < cur.text.length()) {
            shown = Math.min(cur.text.length(), shown + 2);
            talk.setText(cur.text.substring(0, shown));
            if (shown >= cur.text.length()) contBtn.setText("CONTINUE >>");
        }
        if (changed) stage.repaint();
        if (++beat % 3 == 0) {          // about every 90 ms: keeps hearts and talking characters animated
            bar.repaint();
            stage.repaint();
        }
    }

    // ----- playing -----

    // Shows the question and the four choices of the current step
    private void loadChoices() {
        GameManager gm = frame.gm;
        if (gm.currentScenario == null || gm.won()) return;
        questionLbl.setText(gm.current().questionText);
        for (int i = 0; i < 4; i++) {
            boolean used = i < gm.current().getChoices().length;   // some questions have only three choices
            choiceBtns[i].setVisible(used);
            if (!used) continue;
            String text = (char) ('A' + i) + ". " + gm.choice(i);
            choiceBtns[i].setText("<html><table width='400'><tr><td align='center'>" + text.replace("&", "&amp;") + "</td></tr></table></html>");
            choiceBtns[i].setEnabled(true);
        }
    }

    private void onChoose(int slot) {
        if (busy) return;
        GameManager.Result r = frame.gm.checkAnswer(slot);
        if (r.ok) {
            stage.pop();
            SoundPlayer.correct();  // #snd_correct
            loadChoices();
        } else {
            choiceBtns[slot].setEnabled(false); // a wrong choice can't be picked again
            stage.hurt(r.shout);
            SoundPlayer.mistake();  // #snd_mistake
            SoundPlayer.pain();     // #snd_pain
        }
        refresh();
        startDialogue(r.lines);
    }

    private void refresh() {
        GameManager gm = frame.gm;
        StringBuilder sb = new StringBuilder("PICK THE RIGHT CHOICE     PROGRESS: ");
        for (int i = 0; i < gm.getQuestions().size(); i++) sb.append(i < gm.questionIndex ? "[X] " : "[ ] ");
        progress.setText(sb.toString());
        updateHearts();
        stage.repaint();
    }

    // redraws the five hearts so they match the player's hearts
    private void updateHearts() {
        bar.repaint();
    }
}
