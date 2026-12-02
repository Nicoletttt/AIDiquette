package screens;

import exception.InvalidInputException;
import main.GameFrame;
import ui.Theme;

import javax.swing.Box;
import javax.swing.JOptionPane;
import javax.swing.JPanel;
import javax.swing.JTextField;

public class SetupScreen extends Screen {
    private final JTextField name = new JTextField();
    private final JTextField age = new JTextField();

    public SetupScreen(GameFrame f) { super(f); }

    @Override
    public void buildScreen() {
        name.setHorizontalAlignment(JTextField.CENTER);
        age.setHorizontalAlignment(JTextField.CENTER);
        Theme.styleField(name);
        Theme.styleField(age);

        JPanel col = Theme.column();
        col.add(Theme.label("WELCOME TO AIDIQUETTE!", 30, Theme.YELLOW));
        col.add(Box.createVerticalStrut(12));
        col.add(Theme.label("NAME", 22, Theme.YELLOW));
        col.add(Box.createVerticalStrut(6));
        col.add(name);
        col.add(Box.createVerticalStrut(8));
        col.add(Box.createVerticalStrut(10));
        col.add(Theme.label("AGE", 22, Theme.YELLOW));
        col.add(Box.createVerticalStrut(6));
        col.add(age);
        col.add(Box.createVerticalStrut(40));
        col.add(Theme.c(Theme.btn("NEXT", Theme.MAROON, e -> next())));
        col.add(Box.createVerticalStrut(8));
        col.add(Theme.c(Theme.btn("BACK", Theme.MAROON, e -> frame.showScreen("gender"))));
        add(col);
    }

    // EXCEPTION HANDLING: bad input shows a friendly message instead of crashing
    private void next() {
        try {
            String playerName = checkName(name.getText());
            int playerAge = checkAge(age.getText());
            frame.gm.player.setName(playerName);       // the full name, exactly as typed
            frame.gm.player.setAge(playerAge);
            frame.showScreen("levels");
        } catch (InvalidInputException ex) {
            JOptionPane.showMessageDialog(frame, ex.getMessage());
        }
    }

    // returns the name without extra spaces, or throws if it is empty
    static String checkName(String text) throws InvalidInputException {
        String n = text.trim();
        if (n.isEmpty()) throw new InvalidInputException("Please enter your name!");
        return n;
    }

    // returns the age as a number, or throws if it is not a number from 8 to 80
    static int checkAge(String text) throws InvalidInputException {
        int years;
        try {
            years = Integer.parseInt(text.trim());
        } catch (NumberFormatException ex) {           // letters, symbols, decimals or nothing
            throw new InvalidInputException("Please type your age as a whole number.");
        }
        if (years < 8 || years > 80) throw new InvalidInputException("Age must be from 8 to 80.");
        return years;
    }

    @Override public void onShow() { name.requestFocusInWindow(); }
}
