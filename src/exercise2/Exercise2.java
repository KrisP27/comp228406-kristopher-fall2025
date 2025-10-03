package exercise2;

import javax.swing.*;
import java.util.Random;

public class Exercise2{
    public static void main(String[] args){

        //Creates variables
        int tries = 5;
        boolean winner = false;

        //Runs lotto 5 times
        for (int j = 1; j <= tries; j++)
        {
            Lotto lotto = new Lotto();

            //Asks user to guess lotto numbers
            String input = JOptionPane.showInputDialog("Enter Number from 3 to 27");
            int guess = Integer.parseInt(input);

            //Gets sum
            int sum = lotto.getSum();

            //Show roll
            JOptionPane.showMessageDialog(null, "Roll " + j + ": " + sum);

            //Show results
            if (sum == guess)
            {
                winner = true;
                JOptionPane.showMessageDialog(null, "Congratulations, " + sum + " was correct!");
                break;
            }
        }

        if (!winner)
        {
            JOptionPane.showMessageDialog(null, "You Lose");
        }
    }
}

class Lotto {

    //Array to hold random integers
    private int[] integers = new int[3];
    private Random random = new Random();

    //Randomizes integers
    public Lotto(){
        for (int i = 0; i < integers.length; i++)
        {
            //Sets random range from 1 - 9
            integers[i] = random.nextInt(9) + 1;
        }
    }

    //Return values
    public int[] getIntegers()
    {
        return integers;
    }

    //Return sum for calculations
    public int getSum()
    {
        //Adds up all integers for sum
        int sum = 0;
        for (int number : integers)
        {
            sum += number;
        }

        //Returns the sum
        return sum;
    }
}
