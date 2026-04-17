import javax.swing.*;
import java.awt.*;

public class QuizScreen extends JFrame {

    Question.QuizEngine quiz;

    JLabel questionLabel;
    JLabel imageLabel;

    JRadioButton optA, optB, optC, optD;
    ButtonGroup group;

    JButton nextBtn, prevBtn, submitBtn;

    JLabel progressLabel;
    JLabel timerLabel;

    Timer timer;
    int timeLeft = 15;

    public QuizScreen(Question.QuizEngine quiz) {

        this.quiz = quiz;

        setTitle("Quiz Screen");
        setSize(900, 600);
        setDefaultCloseOperation(JFrame.DISPOSE_ON_CLOSE);
        setLocationRelativeTo(null);
        setExtendedState(JFrame.MAXIMIZED_BOTH);

        setLayout(new BorderLayout());

        // ---------------- TOP PANEL ----------------
        JPanel topPanel = new JPanel(new BorderLayout());

        progressLabel = new JLabel();
        progressLabel.setFont(new Font("Arial", Font.BOLD, 18));
        progressLabel.setHorizontalAlignment(SwingConstants.LEFT);

        timerLabel = new JLabel("Time: 15");
        timerLabel.setFont(new Font("Arial", Font.BOLD, 18));
        timerLabel.setHorizontalAlignment(SwingConstants.RIGHT);

        topPanel.add(progressLabel, BorderLayout.WEST);
        topPanel.add(timerLabel, BorderLayout.EAST);

        add(topPanel, BorderLayout.NORTH);

        // ---------------- CENTER PANEL ----------------
        JPanel centerPanel = new JPanel();
        centerPanel.setLayout(new BoxLayout(centerPanel, BoxLayout.Y_AXIS));
        centerPanel.setBorder(BorderFactory.createEmptyBorder(30, 300, 30, 300));

        questionLabel = new JLabel();
        imageLabel = new JLabel();

        optA = new JRadioButton();
        optB = new JRadioButton();
        optC = new JRadioButton();
        optD = new JRadioButton();

        group = new ButtonGroup();
        group.add(optA);
        group.add(optB);
        group.add(optC);
        group.add(optD);

        // FONT
        questionLabel.setFont(new Font("Arial", Font.BOLD, 26));
        questionLabel.setHorizontalAlignment(SwingConstants.CENTER);

        Font optFont = new Font("Arial", Font.PLAIN, 18);
        optA.setFont(optFont);
        optB.setFont(optFont);
        optC.setFont(optFont);
        optD.setFont(optFont);

        // STYLE
        optA.setFocusPainted(false);
        optB.setFocusPainted(false);
        optC.setFocusPainted(false);
        optD.setFocusPainted(false);

        optA.setBackground(Color.WHITE);
        optB.setBackground(Color.WHITE);
        optC.setBackground(Color.WHITE);
        optD.setBackground(Color.WHITE);

        // ALIGNMENT
        questionLabel.setAlignmentX(Component.CENTER_ALIGNMENT);
        imageLabel.setAlignmentX(Component.CENTER_ALIGNMENT);

        optA.setAlignmentX(Component.CENTER_ALIGNMENT);
        optB.setAlignmentX(Component.CENTER_ALIGNMENT);
        optC.setAlignmentX(Component.CENTER_ALIGNMENT);
        optD.setAlignmentX(Component.CENTER_ALIGNMENT);

        // SIZE
        Dimension optSize = new Dimension(400, 40);
        optA.setMaximumSize(optSize);
        optB.setMaximumSize(optSize);
        optC.setMaximumSize(optSize);
        optD.setMaximumSize(optSize);

        // ADD COMPONENTS
        centerPanel.add(Box.createVerticalStrut(20));
        centerPanel.add(questionLabel);
        centerPanel.add(Box.createVerticalStrut(20));
        centerPanel.add(imageLabel);
        centerPanel.add(Box.createVerticalStrut(20));

        centerPanel.add(optA);
        centerPanel.add(Box.createVerticalStrut(10));
        centerPanel.add(optB);
        centerPanel.add(Box.createVerticalStrut(10));
        centerPanel.add(optC);
        centerPanel.add(Box.createVerticalStrut(10));
        centerPanel.add(optD);

        add(centerPanel, BorderLayout.CENTER);

        // ---------------- BUTTON PANEL ----------------
        JPanel buttonPanel = new JPanel();

        prevBtn = new JButton("Previous");
        nextBtn = new JButton("Next");
        submitBtn = new JButton("Submit Quiz");

        buttonPanel.add(prevBtn);
        buttonPanel.add(nextBtn);
        buttonPanel.add(submitBtn);

        add(buttonPanel, BorderLayout.SOUTH);

        // ---------------- ACTIONS ----------------

        loadQuestion();

        nextBtn.addActionListener(e -> {
            timer.stop();
            saveAnswer();
            quiz.nextQuestion();
            loadQuestion();
        });

        prevBtn.addActionListener(e -> {
            timer.stop();
            saveAnswer();
            quiz.previousQuestion();
            loadQuestion();
        });

        submitBtn.addActionListener(e -> {
            timer.stop();
            saveAnswer();

            int score = quiz.calculateScore();
            new ResultScreen(score, quiz.totalQuestions());

            dispose();
        });

        setVisible(true);
    }

    // ---------------- TIMER ----------------
    public void startTimer() {

        if (timer != null) {
            timer.stop();
        }

        timeLeft = 15;
        timerLabel.setText("Time: " + timeLeft);

        timer = new Timer(1000, e -> {
            timeLeft--;

            timerLabel.setText("Time: " + timeLeft);

            if (timeLeft <= 5) {
                timerLabel.setForeground(Color.RED);
            } else {
                timerLabel.setForeground(Color.BLACK);
            }

            if (timeLeft <= 0) {
                timer.stop();

                saveAnswer();
                quiz.nextQuestion();

                if (quiz.getCurrentIndex() >= quiz.totalQuestions()) {
                    int score = quiz.calculateScore();
                    new ResultScreen(score, quiz.totalQuestions());
                    dispose();
                } else {
                    loadQuestion();
                }
            }
        });

        timer.start();
    }

    // ---------------- LOAD QUESTION ----------------
    public void loadQuestion() {

        Question q = quiz.getCurrentQuestion();

        int index = quiz.getCurrentIndex() + 1;

        progressLabel.setText("Question " + index + " / " + quiz.totalQuestions());

        questionLabel.setText(q.questionText);

        optA.setText("A. " + q.optionA);
        optB.setText("B. " + q.optionB);
        optC.setText("C. " + q.optionC);
        optD.setText("D. " + q.optionD);

        group.clearSelection();

        if (q.imagePath != null) {
            ImageIcon icon = new ImageIcon(q.imagePath);
            Image img = icon.getImage().getScaledInstance(300, 200, Image.SCALE_SMOOTH);
            imageLabel.setIcon(new ImageIcon(img));
        } else {
            imageLabel.setIcon(null);
        }

        String ans = quiz.getAnswer(quiz.getCurrentIndex());

        if (ans != null) {
            switch (ans) {
                case "A": optA.setSelected(true); break;
                case "B": optB.setSelected(true); break;
                case "C": optC.setSelected(true); break;
                case "D": optD.setSelected(true); break;
            }
        }

        startTimer(); // ⭐ IMPORTANT
    }

    // ---------------- SAVE ANSWER ----------------
    public void saveAnswer() {

        if (optA.isSelected()) quiz.setAnswer("A");
        else if (optB.isSelected()) quiz.setAnswer("B");
        else if (optC.isSelected()) quiz.setAnswer("C");
        else if (optD.isSelected()) quiz.setAnswer("D");
    }
}