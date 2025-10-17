package exercise1;
import java.util.Scanner;

public class Exercise1 {
    static void main() {
        Scanner input = new Scanner(System.in);

        System.out.print("Enter Insurance Policies Amount: ");
        int amount = input.nextInt();
        input.nextLine();

        Insurance[] policies = new Insurance[amount];

        for (int i = 0; i < amount; i++) {
            System.out.print("Enter Insurance Type (Health/Life): ");
            String type = input.nextLine();

            System.out.print("Enter Insurance Monthly Cost: ");
            double cost = input.nextDouble();
            input.nextLine();
            System.out.println();

            if (type.equalsIgnoreCase("Health")) {
                policies[i] = new Health(cost);
            }

            else if (type.equalsIgnoreCase("Life")) {
                policies[i] = new Life(cost);
            }

            policies[i].setInsuranceCost();
        }

        System.out.println("Insurance Information");
        for (Insurance j : policies) {
            j.displayInfo();
            System.out.println();
        }

        input.close();
    }
}

abstract class Insurance {
    private final String insuranceType;
    private double insuranceCost;

    public Insurance(String insuranceType) {
        this.insuranceType = insuranceType;
    }

    public String getInsuranceType() {
        return insuranceType;
    }

    public double getInsuranceCost() {
        return insuranceCost;
    }

    public abstract void setInsuranceCost();

    protected void assignCost(double cost) {
        this.insuranceCost = cost;
    }

    public abstract void displayInfo();
}

class Health extends Insurance {
    private final double cost;

     public Health(double cost) {
         super("Health Insurance");
         this.cost = cost;
     }

    @Override
    public void setInsuranceCost() {
        assignCost(cost);
    }

    @Override
    public void displayInfo() {
         System.out.println("Insurance Type: " + getInsuranceType() + "\nInsurance Cost: $" + getInsuranceCost());
     }
}

class Life extends Insurance {
    private final double cost;

     public Life(double cost) {
         super("Life Insurance");
         this.cost = cost;
     }

    @Override
    public void setInsuranceCost() {
        assignCost(cost);
    }

    @Override
    public void displayInfo() {
         System.out.println("Insurance Type: " + getInsuranceType() + "\nInsurance Cost: $" + getInsuranceCost());
     }
}