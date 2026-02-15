import javax.swing.*;
import java.awt.*;
import java.awt.event.*;
import java.util.*;

public class MemoryGame extends JFrame {

    private JButton[] buttons = new JButton[16];
    private String[] values = {
        "🍎","🍎","🍌","🍌",
        "🍓","🍓","🍇","🍇",
        "🐱","🐱","🐶","🐶",
        "⭐","⭐","❤️","❤️"
};


    private JButton firstButton = null;
    private JButton secondButton = null;
    private boolean canClick = true;

    public MemoryGame() {
        setTitle("Memory Card Match");
        setSize(500, 500);
        setDefaultCloseOperation(EXIT_ON_CLOSE);
        setLayout(new GridLayout(4,4));

        shuffleArray(values);

        for (int i = 0; i < 16; i++) {
            buttons[i] = new JButton("");
            buttons[i].setFont(new Font("Segoe UI Emoji", Font.PLAIN, 28));

            buttons[i].addActionListener(new ButtonClickListener());
            add(buttons[i]);
        }

        setVisible(true);
    }

    private class ButtonClickListener implements ActionListener {
        public void actionPerformed(ActionEvent e) {
            if (!canClick) return;

            JButton clicked = (JButton) e.getSource();
            int index = Arrays.asList(buttons).indexOf(clicked);

            if (!clicked.getText().equals("")) return;

            clicked.setText(values[index]);

            if (firstButton == null) {
                firstButton = clicked;
            } else if (secondButton == null && clicked != firstButton) {
                secondButton = clicked;
                checkMatch();
            }
        }
    }

    private void checkMatch() {
        canClick = false;

        javax.swing.Timer timer = new javax.swing.Timer(1000, e -> {
            if (!firstButton.getText().equals(secondButton.getText())) {
                firstButton.setText("");
                secondButton.setText("");
            }

            firstButton = null;
            secondButton = null;
            canClick = true;

            checkWin();
        });

        timer.setRepeats(false);
        timer.start();
    }

    private void checkWin() {
        for (JButton button : buttons) {
            if (button.getText().equals("")) {
                return;
            }
        }

        JOptionPane.showMessageDialog(this, "🎉 You Win!");
    }

    private void shuffleArray(String[] array) {
        java.util.List<String> list = Arrays.asList(array);

        Collections.shuffle(list);
        list.toArray(array);
    }

    public static void main(String[] args) {
        new MemoryGame();
    }
}
