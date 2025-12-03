package exercise1;

import java.util.ArrayList;
import java.util.concurrent.ExecutorService;
import java.util.concurrent.Executors;

public class Exercise1 {

    public static void main(String[] args) {
        Account account = new Account(0);

        ArrayList<Transaction> transactions = new ArrayList<>();

        transactions.add(new Transaction(account, "deposit", 500));
        transactions.add(new Transaction(account, "withdraw", 500));
        transactions.add(new Transaction(account, "withdraw", 100));

        ExecutorService executor = Executors.newCachedThreadPool();

        for (Transaction t : transactions) {
            executor.execute(t);
        }

        executor.shutdown();
    }
}

class Account {
    private double balance;

    public Account(double startingBalance) {
        this.balance = startingBalance;
    }

    public synchronized void deposit(double amount) {
        System.out.println("Depositing $" + amount);
        this.balance += amount;
    }

    public synchronized void withdraw(double amount) {
        System.out.println("Withdrawing $" + amount);

        if (amount <= balance) {
            balance -= amount;
            System.out.println("Withdrawn $" + amount);
        }

        else {
            System.out.println("Unable to Withdraw $" + amount);
        }
    }

    public synchronized double getBalance() {
        return balance;
    }
}

class Transaction implements Runnable {
    private Account account;
    private String type;
    private double amount;

    public Transaction(Account account, String type, double amount) {
        this.account = account;
        this.type = type.toLowerCase();
        this.amount = amount;
    }

    @Override
    public void run() {
        if (type.equals("deposit")) {
            account.deposit(amount);
        } else if (type.equals("withdraw")) {
            account.withdraw(amount);
        } else {
            System.out.println("Unknown transaction type");
        }
    }
}


