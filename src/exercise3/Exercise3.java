package exercise3;
import java.util.Scanner;

public class Exercise3 {
}

class ProcessMortgage {
    static void main() {
        Scanner input = new Scanner(System.in);

        Mortgage[] mortgages = new Mortgage[3];

        System.out.print("Enter Current Interest Rate In Decimal Form: ");
        double primeRate =  input.nextDouble();
        input.nextLine();

        for (int i = 0; i < 3; i++) {
            System.out.print("Enter Mortgage Type (Business/Personal): ");
            String type = input.nextLine();

            System.out.print("Enter Mortgage Number: ");
            int mortgageNumber = input.nextInt();
            input.nextLine();

            System.out.print("Enter Name: ");
            String name = input.nextLine();

            System.out.print("Enter Mortgage Amount: ");
            int mortgageAmount = input.nextInt();
            input.nextLine();

            System.out.print("Enter Term (1, 3, 5 Years): ");
            int term = input.nextInt();
            input.nextLine();
            System.out.println();

            if (type.equalsIgnoreCase("Business")) {
                mortgages[i] = new BusinessMortgage(mortgageNumber, name, mortgageAmount, term);
            }

            else {
                mortgages[i] = new PersonalMortgage(mortgageNumber, name, mortgageAmount, term);
            }

            mortgages[i].typeInterest(primeRate);

        }

        System.out.println("Mortgage Information");
        for (Mortgage mortgage : mortgages) {
            mortgage.getMortgageInfo();
            System.out.println();
        }

        input.close();
    }
}

interface MortgageConstants {
    int shortTerm = 1;
    int longTerm = 5;
    int mediumTerm = 3;
    String bankName = "CityToronto Bank";
    int maxMortgage = 300000;

}
abstract class Mortgage implements MortgageConstants {
    private final int mortgageNumber;
    private final String customerName;
    private final double mortgageAmount;
    private double interestRate;
    private final int term;

    public void getMortgageInfo() {
        System.out.println("Bank: " + bankName);
        System.out.println("Mortgage Number: " + mortgageNumber);
        System.out.println("Customer Name: " + customerName);
        System.out.println("Mortgage Amount: $" + mortgageAmount);
        System.out.printf("Interest Rate: %.2f%%%n", interestRate * 100);
        System.out.println("Term: " + term + " years");
        System.out.println("Total Owed: $" + getAmountOwed());
    }

    public Mortgage(int mortgageNumber, String customerName, double mortgageAmount, int term) {
        this.mortgageNumber = mortgageNumber;
        this.customerName = customerName;

        if (mortgageAmount > maxMortgage) {
            this.mortgageAmount = maxMortgage;
        }

        else {
            this.mortgageAmount = mortgageAmount;
        }

        if (term != shortTerm && term != mediumTerm && term != longTerm) {
            this.term = shortTerm;
        }

        else {
            this.term = term;
        }
    }

    public void setInterestRate(double interestRate) {
        this.interestRate = interestRate;
    }

    public double getAmountOwed() {
        return mortgageAmount + (mortgageAmount * interestRate * term);
    }

    public abstract void typeInterest(double primeRate);
}

class BusinessMortgage extends Mortgage {

    public BusinessMortgage(int mortgageNumber, String customerName, double mortgageAmount, int term) {
        super(mortgageNumber, customerName, mortgageAmount, term);
    }

    @Override
    public void typeInterest(double primeRate) {
        setInterestRate(primeRate + 0.01);
    }
}

class PersonalMortgage extends Mortgage {

    public PersonalMortgage(int mortgageNumber, String customerName, double mortgageAmount, int term) {
        super(mortgageNumber, customerName, mortgageAmount, term);
    }

    @Override
    public void typeInterest(double primeRate) {
        setInterestRate(primeRate + 0.02);
    }
}



