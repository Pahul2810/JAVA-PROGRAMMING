import javax.swing.*;
import java.awt.*;
import java.awt.event.*;
import java.io.*;
import java.util.HashMap;

public class QuizApp extends JFrame {

    CardLayout cardLayout = new CardLayout();
    JPanel mainPanel = new JPanel(cardLayout);

    HashMap<String, String> users = new HashMap<>();

    JTextField suName, suUser;
    JPasswordField suPass;
    JTextField educationField;

    JTextField liUser;
    JPasswordField liPass;

    JLabel msgLabel;

    // ⭐ DASHBOARD COMPONENTS
    JPanel dashboardPanel;

    public QuizApp() {

        setTitle("Quiz Application");
        setSize(900, 600);
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        setLocationRelativeTo(null);
        setExtendedState(JFrame.MAXIMIZED_BOTH);

        loadUsers();

        mainPanel.add(signupPanel(), "signup");
        mainPanel.add(loginPanel(), "login");
        mainPanel.add(dashboardPanel(), "dashboard"); // ⭐ NEW

        add(mainPanel);

        cardLayout.show(mainPanel, "signup");

        setVisible(true);
    }

    // ---------------- SIGNUP ----------------
    public JPanel signupPanel() {

        JPanel panel = new JPanel(new GridLayout(6, 2, 10, 10));
        panel.setBorder(BorderFactory.createEmptyBorder(50, 200, 50, 200));

        panel.add(new JLabel("Name:"));
        suName = new JTextField();
        panel.add(suName);

        panel.add(new JLabel("Username:"));
        suUser = new JTextField();
        panel.add(suUser);

        panel.add(new JLabel("Password:"));
        suPass = new JPasswordField();
        panel.add(suPass);

        panel.add(new JLabel("Education:"));
        educationField = new JTextField();
        panel.add(educationField);

        JButton signupBtn = new JButton("Sign Up");
        panel.add(signupBtn);

        JButton goLogin = new JButton("Go to Login");
        panel.add(goLogin);

        signupBtn.addActionListener(e -> {
            String user = suUser.getText();
            String pass = new String(suPass.getPassword());

            if (user.isEmpty() || pass.isEmpty()) {
                JOptionPane.showMessageDialog(this, "Fill all fields!");
                return;
            }

            users.put(user, pass);
            saveUsers();

            JOptionPane.showMessageDialog(this, "Signup Successful!");
            cardLayout.show(mainPanel, "login");
        });

        goLogin.addActionListener(e -> cardLayout.show(mainPanel, "login"));

        return panel;
    }

    // ---------------- LOGIN ----------------
    public JPanel loginPanel() {

        JPanel panel = new JPanel(new GridLayout(4, 2, 10, 10));
        panel.setBorder(BorderFactory.createEmptyBorder(100, 200, 100, 200));

        panel.add(new JLabel("Username:"));
        liUser = new JTextField();
        panel.add(liUser);

        panel.add(new JLabel("Password:"));
        liPass = new JPasswordField();
        panel.add(liPass);

        JButton loginBtn = new JButton("Login");
        panel.add(loginBtn);

        msgLabel = new JLabel("");
        panel.add(msgLabel);

        loginBtn.addActionListener(e -> {

            String user = liUser.getText();
            String pass = new String(liPass.getPassword());

            if (users.containsKey(user) && users.get(user).equals(pass)) {

                msgLabel.setText("Login Successful ✔");

                JOptionPane.showMessageDialog(this,
                        "Welcome " + user);

                // ⭐ GO TO DASHBOARD
                cardLayout.show(mainPanel, "dashboard");

            } else {
                msgLabel.setText("Invalid Credentials ❌");
            }
        });

        return panel;
    }

    // ---------------- DASHBOARD ----------------
    public JPanel dashboardPanel() {

        dashboardPanel = new JPanel(new GridLayout(3, 1, 20, 20));
        dashboardPanel.setBorder(BorderFactory.createEmptyBorder(100, 300, 100, 300));

        JLabel title = new JLabel("QUIZ DASHBOARD", SwingConstants.CENTER);
        title.setFont(new Font("Arial", Font.BOLD, 28));

        JButton startQuiz = new JButton("START QUIZ");
        JButton logout = new JButton("LOGOUT");

        startQuiz.setFont(new Font("Arial", Font.BOLD, 22));
        logout.setFont(new Font("Arial", Font.BOLD, 22));

        dashboardPanel.add(title);
        dashboardPanel.add(startQuiz);
        dashboardPanel.add(logout);

        // ---------------- START QUIZ ACTION ----------------
        startQuiz.addActionListener(e -> {

            try {
                Question.QuizEngine quiz = new Question.QuizEngine();

                QuizScreen screen = new QuizScreen(quiz);
                screen.setVisible(true);

                this.setVisible(false); // hide dashboard

            } catch (Exception ex) {
                ex.printStackTrace();
                JOptionPane.showMessageDialog(this,
                        "Quiz not opening: " + ex.getMessage());
            }
        });

        logout.addActionListener(e -> {
            cardLayout.show(mainPanel, "login");
        });

        return dashboardPanel;
    }

    // ---------------- SAVE USERS ----------------
    public void saveUsers() {
        try (PrintWriter pw = new PrintWriter(new FileWriter("users.txt"))) {
            for (String user : users.keySet()) {
                pw.println(user + "," + users.get(user));
            }
        } catch (Exception e) {
            e.printStackTrace();
        }
    }

    // ---------------- LOAD USERS ----------------
    public void loadUsers() {
        try (BufferedReader br = new BufferedReader(new FileReader("users.txt"))) {
            String line;
            while ((line = br.readLine()) != null) {
                String[] data = line.split(",");
                if (data.length == 2) {
                    users.put(data[0], data[1]);
                }
            }
        } catch (Exception e) {
            // ignore first run
        }
    }

    // ---------------- MAIN ----------------
    public static void main(String[] args) {
        new QuizApp();
    }
}