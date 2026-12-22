
abstract class Question {

    String questionText;
    final int maxMarks;

    Question(String questionText, int maxMarks) {
        this.questionText = questionText;
        this.maxMarks = maxMarks;
    }

    abstract void evaluateAnswer(String answer);

    void displayQuestion() {
        System.out.println("Question: " + questionText);
        System.out.println("Maximum Marks: " + maxMarks);
    }
}

class MultipleChoiceQuestion extends Question {

    String correctAnswer;

    MultipleChoiceQuestion(String questionText, int maxMarks, String correctAnswer) {
        super(questionText, maxMarks);
        this.correctAnswer = correctAnswer;
    }

    @Override
    void evaluateAnswer(String answer) {
        if (answer.equalsIgnoreCase(correctAnswer)) {
            System.out.println("Correct Answer!");
            System.out.println("Marks Awarded: " + maxMarks);
        } else {
            System.out.println("Wrong Answer!");
            System.out.println("Marks Awarded: 0");
        }
    }
}

class DescriptiveQuestion extends Question {

    String expectedAnswer;

    DescriptiveQuestion(String questionText, int maxMarks, String expectedAnswer) {
        super(questionText, maxMarks);
        this.expectedAnswer = expectedAnswer;
    }

    @Override
    void evaluateAnswer(String answer) {
        if (answer.equalsIgnoreCase(expectedAnswer)) {
            System.out.println("Answer Evaluation: Correct");
            System.out.println("Marks Awarded: " + maxMarks);
        } else {
            System.out.println("Answer Evaluation: Needs Improvement");
            System.out.println("Marks Awarded: 0");
        }
    }
}

public class OnlinePlatform {

    public static void main(String[] args) {

        MultipleChoiceQuestion q1 = new MultipleChoiceQuestion(
            "Which language is used for Java programming?",
            5,
            "Java"
        );

        DescriptiveQuestion q2 = new DescriptiveQuestion(
            "Explain Object Oriented Programming.",
            10,
            "OOP"
        );

        System.out.println("MULTIPLE CHOICE QUESTION");
        q1.displayQuestion();
        q1.evaluateAnswer("Java");

        System.out.println("\nDESCRIPTIVE QUESTION");
        q2.displayQuestion();
        q2.evaluateAnswer("OOP");
    }
}