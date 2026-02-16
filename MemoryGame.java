import javax.swing.*;
import java.awt.*;
import java.awt.event.*;
import java.util.Arrays;
import java.util.Collections;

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

   
    private JLabel timerLabel = new JLabel("Time: 0.0 s");
    private long startTimeMs = 0;
    private boolean timerStarted = false;
    private javax.swing.Timer uiTimer;

    public MemoryGame() {
        setTitle("Memory Card Match (Timer)");
        setDefaultCloseOperation(EXIT_ON_CLOSE);
        setLayout(new BorderLayout());

        
        JPanel top = new JPanel(new FlowLayout(FlowLayout.LEFT, 12, 8));
        timerLabel.setFont(new Font("Segoe UI", Font.BOLD, 18));
        top.add(timerLabel);
        add(top, BorderLayout.NORTH);

        
        JPanel board = new JPanel(new GridLayout(4, 4, 8, 8));
        board.setBorder(BorderFactory.createEmptyBorder(10, 10, 10, 10));
        add(board, BorderLayout.CENTER);

        shuffleArray(values);

        for (int i = 0; i < 16; i++) {
            buttons[i] = new JButton("");
            buttons[i].setFont(new Font("Segoe UI Emoji", Font.PLAIN, 28));
            buttons[i].setFocusPainted(false);
            buttons[i].addActionListener(new CardClickListener(i));
            board.add(buttons[i]);
        }

       
        uiTimer = new javax.swing.Timer(100, e -> updateTimerLabel());

        setSize(650, 600);
        setLocationRelativeTo(null);
        setVisible(true);
    }

    private class CardClickListener implements ActionListener {
        private final int index;

        CardClickListener(int index) {
            this.index = index;
        }

        @Override
        public void actionPerformed(ActionEvent e) {
            if (!canClick) return;

            JButton clicked = (JButton) e.getSource();
            if (!clicked.getText().equals("")) return;

            
            if (!timerStarted) startRoundTimer();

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

        javax.swing.Timer flipBackTimer = new javax.swing.Timer(800, e -> {
            if (!firstButton.getText().equals(secondButton.getText())) {
                firstButton.setText("");
                secondButton.setText("");
            }

            firstButton = null;
            secondButton = null;
            canClick = true;

            checkWin();
        });

        flipBackTimer.setRepeats(false);
        flipBackTimer.start();
    }

    private void checkWin() {
        for (JButton button : buttons) {
            if (button.getText().equals("")) return;
        }

    
        double finalTime = stopRoundTimer();
        JOptionPane.showMessageDialog(this,
                "🎉 Finished!\nYour time: " + String.format("%.1f", finalTime) + " seconds");
    }

    
    private void startRoundTimer() {
        timerStarted = true;
        startTimeMs = System.currentTimeMillis();
        uiTimer.start();
        updateTimerLabel();
    }

    private double stopRoundTimer() {
        uiTimer.stop();
        timerStarted = false;
        long elapsedMs = System.currentTimeMillis() - startTimeMs;
        double seconds = elapsedMs / 1000.0;
        timerLabel.setText("Time: " + String.format("%.1f", seconds) + " s");
        return seconds;
    }

    private void updateTimerLabel() {
        if (!timerStarted) return;
        long elapsedMs = System.currentTimeMillis() - startTimeMs;
        double seconds = elapsedMs / 1000.0;
        timerLabel.setText("Time: " + String.format("%.1f", seconds) + " s");
    }

    private void shuffleArray(String[] array) {
        java.util.List<String> list = Arrays.asList(array);
        Collections.shuffle(list);
        list.toArray(array);
    }

    public static void main(String[] args) {
        try { UIManager.setLookAndFeel(UIManager.getSystemLookAndFeelClassName()); }
        catch (Exception ignored) {}

        new MemoryGame();
    }
}
