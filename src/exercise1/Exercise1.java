package exercise1;

import javax.swing.*;
import java.util.Random;

//Runs test
public class Exercise1{
    public static void main(String[] args){
        Test test = new Test();
        test.inputAnswer();
    }
}

class Test{

    //List of questions
    private String[] questions = {
            "1. Question 1: What Package Must Be Imported To Use Random \nA. java.lang \nB. java.util.Random \nC. java.util.Scanner\nD. java.swing.*",
            "2. Question 2: What Package Must Be Imported To Use JOptionPane \nA. java.lang \nB. java.util.Random \nC. java.util.Scanner\nD. java.swing.*",
            "3. Question 3: Which Is NOT an IDE for Java \nA. Intellij\nB. Eclipse\nC. Spyder\nD. VS Code",
            "4. Question 4: What Is Java Used For?\nA. Web Development\nB. Mobile App Development\nC. Video Game Development\nD. All of the Above",
            "5. Question 5: Which Is NOT A Basic Arithmetic Operator In Java\nA. @\nB. %\nC. *\nD. +"
    };

    private char[] answers = {'B', 'D', 'C', 'D', 'A'};
    private int rightAnswer = 0, wrongAnswer = 0;
    private Random random = new Random();

    //Method to show questions
    private void simulateQuestion(int i)
    {
        JOptionPane.showMessageDialog(null, questions[i]);
    }

    //Method to loop questions and let user input answer
    public void inputAnswer()
    {
        for (int i = 0; i < questions.length; i++)
        {
            //Calls simulateQuestion to display the question
            simulateQuestion(i);

            //Allows user input
            String input = JOptionPane.showInputDialog("Enter Answer: A, B, C, D");

            //Skips question if empty answer
            if (input == null || input.isEmpty())
            {
                continue;
            }

            //Changes answer to uppercase
            char answer = Character.toUpperCase(input.charAt(0));

            //Calls checkAnswer and rewards points if right
            boolean correct = checkAnswer(i, answer);

            if(correct)
            {
                rightAnswer++;
            }

            else
            {
                wrongAnswer++;
            }

            //Calls generateMessage to generate a message for the player
            JOptionPane.showMessageDialog(null, generateMessage(correct, i));
        }

        //Finds % of correct answers once loop ends
        int totalScore = rightAnswer + wrongAnswer;
        double percent;

        if (totalScore > 0)
        {
            percent = (rightAnswer * 100.0) / totalScore;
        }

        else
        {
            percent = 0.0;
        }

        //Displays results
        JOptionPane.showMessageDialog(null, "Final Score \nCorrect: " + rightAnswer + "\nIncorrect: " + wrongAnswer + "\nPercentage: " + String.format("%.2f", percent) + "%");
    }

    //Checks if answer is correct
    private boolean checkAnswer(int i, char answer)
    {
        return answer == answers[i];
    }

    //Generates a random message
    private String generateMessage(boolean correct, int i)
    {
        //Allows message to loop between 4 possibilities
        int choice = random.nextInt(4);

        //Correct Answer Messages
        if (correct)
        {
            switch (choice)
            {
                case 0: return "Excellent!";
                case 1: return "Good!";
                case 2: return "Keep up the good work!";
                default: return "Nice work!";
            }
        }

        //Wrong Answer Messages
        else
        {
            switch (choice)
            {
                case 0: return "No. Please try again. Correct Answer: " + answers[i];
                case 1: return "Wrong. Try once more. Correct Answer: " + answers[i];
                case 2: return "Don't give up! Correct Answer: " + answers[i];
                default: return "No. Keep trying.. Correct Answer: " + answers[i];
            }
        }
    }
}