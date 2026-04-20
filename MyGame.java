import javax.swing.*;
import java.awt.*;
import java.awt.event.*;
import java.util.*;

// MAIN CLASS
public class MyGame extends JFrame implements ActionListener {

    JButton wordGameButton, palindromeButton;

    MyGame() {
        setTitle("Game Hub");

        Dimension screen = Toolkit.getDefaultToolkit().getScreenSize();
        setSize(screen.width / 2, screen.height / 2);

        setLayout(new GridLayout(3,1,10,10));

        JLabel title = new JLabel("Choose a Game", JLabel.CENTER);
        title.setFont(new Font("Arial", Font.BOLD, 20));

        wordGameButton = new JButton("Jumbled Words");
        palindromeButton = new JButton("Palindrome Words");

        wordGameButton.addActionListener(this);
        palindromeButton.addActionListener(this);

        add(title);
        add(wordGameButton);
        add(palindromeButton);

        setLocationRelativeTo(null);
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        setVisible(true);
    }

    public void actionPerformed(ActionEvent e) {
        if (e.getSource() == wordGameButton) {
            new WordGameGUI();
        }
        if (e.getSource() == palindromeButton) {
            new PalindromeGUI();
        }
    }

    public static void main(String[] args) {
        new MyGame();
    }
}

// ---------------- WORD GAME ----------------
class WordGameGUI extends JFrame implements ActionListener {

    private JLabel wordLabel, resultLabel, scoreLabel;
    private JTextField inputField;
    private JButton checkButton, nextButton;

    private String[] words = {"hospital","school","java", "computer", "keyboard", "mouse", "programming","advanced","testing","random","happy"};
    private String currentWord;
    private int score = 0;

    WordGameGUI() {
        setTitle("Word Game");

        Dimension screen = Toolkit.getDefaultToolkit().getScreenSize();
        setSize(screen.width / 2, screen.height / 2);

        setLayout(new BorderLayout());

        // TOP
        wordLabel = new JLabel("", JLabel.CENTER);
        wordLabel.setFont(new Font("Arial", Font.BOLD, 18));
        add(wordLabel, BorderLayout.NORTH);

        // CENTER
        JPanel centerPanel = new JPanel(new GridLayout(3,1,10,10));

        inputField = new JTextField(15);
        inputField.setHorizontalAlignment(JTextField.CENTER);

        resultLabel = new JLabel(" ", JLabel.CENTER);
        resultLabel.setFont(new Font("Arial", Font.BOLD, 16));

        scoreLabel = new JLabel("Score: 0", JLabel.CENTER);
        scoreLabel.setFont(new Font("Arial", Font.BOLD, 14));

        centerPanel.add(inputField);
        centerPanel.add(resultLabel);
        centerPanel.add(scoreLabel);

        add(centerPanel, BorderLayout.CENTER);

        // BUTTONS
        JPanel buttonPanel = new JPanel();
        checkButton = new JButton("Check");
        nextButton = new JButton("Next");

        checkButton.addActionListener(this);
        nextButton.addActionListener(this);

        buttonPanel.add(checkButton);
        buttonPanel.add(nextButton);

        add(buttonPanel, BorderLayout.SOUTH);

        loadNewWord();

        setLocationRelativeTo(null);
        setVisible(true);
    }

    private void loadNewWord() {
        Random rand = new Random();
        currentWord = words[rand.nextInt(words.length)];
        wordLabel.setText("Jumbled Word: " + jumbleWord(currentWord));
        inputField.setText("");
        resultLabel.setText("");
    }

    private String jumbleWord(String word) {
        java.util.List<Character> letters = new ArrayList<>();
        for (char c : word.toCharArray()) {
            letters.add(c);
        }
        Collections.shuffle(letters);

        StringBuilder jumbled = new StringBuilder();
        for (char c : letters) {
            jumbled.append(c);
        }
        return jumbled.toString();
    }

    public void actionPerformed(ActionEvent e) {
        if (e.getSource() == checkButton) {
            String userInput = inputField.getText().toLowerCase();

            if (userInput.equals(currentWord)) {
                score++;
                resultLabel.setText("Correct");
                resultLabel.setForeground(Color.GREEN);
            } else {
                resultLabel.setText("Wrong: " + currentWord);
                resultLabel.setForeground(Color.RED);
            }
            scoreLabel.setText("Score: " + score);
        }

        if (e.getSource() == nextButton) {
            loadNewWord();
        }
    }
}

// ---------------- PALINDROME GAME ----------------
class PalindromeGUI extends JFrame implements ActionListener {

    JTextField inputField;
    JLabel resultLabel, scoreLabel;
    JButton checkButton;

    int score = 0;

    PalindromeGUI() {
        setTitle("Palindrome Checker");

        Dimension screen = Toolkit.getDefaultToolkit().getScreenSize();
        setSize(screen.width / 2, screen.height / 2);

        setLayout(new BorderLayout());

        // CENTER PANEL
        JPanel centerPanel = new JPanel(new GridLayout(3,1,10,10));

        inputField = new JTextField(15);
        inputField.setHorizontalAlignment(JTextField.CENTER);

        resultLabel = new JLabel(" ", JLabel.CENTER);
        resultLabel.setFont(new Font("Arial", Font.BOLD, 16));

        scoreLabel = new JLabel("Score: 0", JLabel.CENTER);
        scoreLabel.setFont(new Font("Arial", Font.BOLD, 14));

        centerPanel.add(inputField);
        centerPanel.add(resultLabel);
        centerPanel.add(scoreLabel);

        add(centerPanel, BorderLayout.CENTER);

        // BUTTON
        JPanel buttonPanel = new JPanel();
        checkButton = new JButton("Check");
        checkButton.addActionListener(this);
        buttonPanel.add(checkButton);

        add(buttonPanel, BorderLayout.SOUTH);

        setLocationRelativeTo(null);
        setVisible(true);
    }

    public void actionPerformed(ActionEvent e) {
        String text = inputField.getText().toLowerCase();
        String reversed = new StringBuilder(text).reverse().toString();

        if (text.equals(reversed)) {
            score++;
            resultLabel.setText("Palindrome");
            resultLabel.setForeground(Color.GREEN);
        } else {
            resultLabel.setText("Not a Palindrome");
            resultLabel.setForeground(Color.RED);
        }

        scoreLabel.setText("Score: " + score);
    }
}