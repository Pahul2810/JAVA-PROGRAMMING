import java.util.*;

public class Question {

    // ================= QUESTION MODEL =================
    String questionText;
    String optionA;
    String optionB;
    String optionC;
    String optionD;
    String correctAnswer;
    String imagePath;

    public Question(String questionText,
                    String optionA,
                    String optionB,
                    String optionC,
                    String optionD,
                    String correctAnswer,
                    String imagePath) {

        this.questionText = questionText;
        this.optionA = optionA;
        this.optionB = optionB;
        this.optionC = optionC;
        this.optionD = optionD;
        this.correctAnswer = correctAnswer;
        this.imagePath = imagePath;
    }

    // ================= QUIZ ENGINE =================
    public static class QuizEngine {

        ArrayList<Question> questions = new ArrayList<>();
        HashMap<Integer, String> userAnswers = new HashMap<>();

        int currentIndex = 0;

        public QuizEngine() {
            System.out.println("QuizEngine started"); // DEBUG

            loadQuestions();

            System.out.println("Questions loaded: " + questions.size()); // DEBUG

            Collections.shuffle(questions);
        }

        // ================= SAFE QUESTIONS =================
        public void loadQuestions() {

    questions.clear();

    // ================= TEXT + BRAND TAGLINES =================

    questions.add(new Question(
            "I'm lovin' it",
            "KFC", "McDonald's", "Burger King", "Domino's",
            "B", null
    ));

    questions.add(new Question(
            "Just Do It",
            "Puma", "Nike", "Adidas", "Reebok",
            "B", null
    ));

    questions.add(new Question(
            "Think Different",
            "Microsoft", "Apple", "Google", "IBM",
            "B", null
    ));

    questions.add(new Question(
            "Connecting People",
            "Samsung", "Apple", "Nokia", "Sony",
            "C", null
    ));

    questions.add(new Question(
            "Open Happiness",
            "Pepsi", "Coca Cola", "Sprite", "Fanta",
            "B", null
    ));

    questions.add(new Question(
            "Eat Fresh",
            "Subway", "KFC", "McDonald's", "Pizza Hut",
            "A", null
    ));

    // ================= IMAGE BASED QUESTIONS =================

    questions.add(new Question(
            "Identify this logo",
            "Apple", "Samsung", "Dell", "HP",
            "A", "images.png"
    ));

    questions.add(new Question(
            "Identify this logo",
            "Nike", "Adidas", "Puma", "Reebok",
            "A", "Unknown.png"
    ));

    questions.add(new Question(
            "Identify this logo",
            "Google", "Microsoft", "Amazon", "Meta",
            "A", "Unknown1.png"
    ));

    questions.add(new Question(
            "Identify this logo",
            "YouTube", "Instagram", "Facebook", "Twitter",
            "A", "Unknown.jpeg"
    ));

    questions.add(new Question(
            "Identify this logo",
            "Facebook", "Instagram", "Snapchat", "LinkedIn",
            "A", "Unknown 2.jpeg"
    ));
}
        // ================= NAVIGATION =================
        public Question getCurrentQuestion() {
            return questions.get(currentIndex);
        }

        public void nextQuestion() {
            if (currentIndex < questions.size() - 1) {
                currentIndex++;
            }
        }

        public void previousQuestion() {
            if (currentIndex > 0) {
                currentIndex--;
            }
        }

        // ================= ANSWERS =================
        public void setAnswer(String ans) {
            userAnswers.put(currentIndex, ans);
        }

        public String getAnswer(int index) {
            return userAnswers.get(index);
        }

        // ================= SCORE =================
        public int calculateScore() {

            int score = 0;

            for (int i = 0; i < questions.size(); i++) {

                String ans = userAnswers.get(i);

                if (ans != null &&
                        ans.equals(questions.get(i).correctAnswer)) {
                    score++;
                }
            }
            return score;
        }

        // ================= RESET =================
        public void resetQuiz() {
            currentIndex = 0;
            userAnswers.clear();
            Collections.shuffle(questions);
        }

        public int totalQuestions() {
            return questions.size();
        }

        public int getCurrentIndex() {
            return currentIndex;
        }
    }
}