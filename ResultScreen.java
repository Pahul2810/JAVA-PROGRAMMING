import javax.swing.*;
import java.awt.*;

public class ResultScreen extends JFrame {

    public ResultScreen(int score, int total) {

        setTitle("Quiz Result");
        setSize(500, 400);
        setLocationRelativeTo(null);
        setLayout(new BorderLayout());

        JLabel resultLabel = new JLabel("Your Score: " + score + " / " + total);
        resultLabel.setFont(new Font("Arial", Font.BOLD, 24));
        resultLabel.setHorizontalAlignment(SwingConstants.CENTER);

        double percentage = (score * 100.0) / total;

        JLabel percentLabel = new JLabel("Percentage: " + percentage + "%");
        percentLabel.setFont(new Font("Arial", Font.PLAIN, 20));
        percentLabel.setHorizontalAlignment(SwingConstants.CENTER);

        String status = percentage >= 50 ? "PASS" : "FAIL";

        JLabel statusLabel = new JLabel("Result: " + status);
        statusLabel.setFont(new Font("Arial", Font.BOLD, 22));
        statusLabel.setHorizontalAlignment(SwingConstants.CENTER);

        JButton exitBtn = new JButton("Exit");

        exitBtn.addActionListener(e -> System.exit(0));

        JPanel center = new JPanel();
        center.setLayout(new GridLayout(3, 1));
        center.add(resultLabel);
        center.add(percentLabel);
        center.add(statusLabel);

        add(center, BorderLayout.CENTER);
        add(exitBtn, BorderLayout.SOUTH);

        setVisible(true);
    }
}