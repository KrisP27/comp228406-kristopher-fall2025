package exercise2;
import java.util.Scanner;

public class Exercise2 {
    static void main() {
        Scanner input = new Scanner(System.in);

        System.out.print("Enter Game Tester Name: ");
        String name =  input.nextLine();

        System.out.print("Enter Game Tester Role (Full/Part:) ");
        String role = input.nextLine();

        GameTester tester;

        if (role.equalsIgnoreCase("Full")) {
            tester = new FullTimeGameTester(name);
        }

        else {
            System.out.print("Enter Hours Worked: ");
            double hours = input.nextDouble();
            tester = new PartTimeGameTester(name, hours);
        }

        System.out.println();
        System.out.println("Game Tester Info");
        System.out.println("Name: " + name);
        System.out.println("Role: " + role);
        System.out.println("Salary: $" + tester.salary());
    }
}

abstract class GameTester {
    private final String name;
    private final boolean fullTime;

    public GameTester(String name, boolean fullTime) {
        this.name = name;
        this.fullTime = fullTime;
    }

    public String getName() {
        return name;
    }

    public boolean isFullTime() {
        return fullTime;
    }

    public abstract double salary();
}

class FullTimeGameTester extends GameTester {

    public FullTimeGameTester(String name) {
        super(name, true);
    }

    @Override
    public double salary() {
        return 3000.0;
    }
}

class PartTimeGameTester extends GameTester {
    private final double workHours;

    public PartTimeGameTester(String name, double workHours) {
        super(name, false);
        this.workHours = workHours;
    }

    @Override
    public double salary() {
        return workHours * 20.0;
    }
}

