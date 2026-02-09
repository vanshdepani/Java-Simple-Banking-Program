import java.util.Scanner;

public class Main {

    static Scanner sc = new Scanner(System.in);

    public static void main(String[] args) {

        double balance = 0;
        boolean isRunning = true;
        String choice;

        do {
            System.out.println("***************");
            System.out.println("Banking Program");
            System.out.println("***************");
            System.out.println("1. Show Balance\n2. Deposit\n3. Withdraw\n4. Exit");
            System.out.println("***************");

            System.out.print("Enter your choice : ");
            choice = sc.next();

            switch (choice) {
                case "1" -> showBalance(balance);
                case "2" -> balance = deposit(balance);
                case "3" -> balance = withdraw(balance);
                case "4" -> isRunning = false;
                default -> System.out.println("***************\nEnter a valid choice");
            }
        } while (isRunning);

        System.out.println("***************************");
        System.out.println("Thank you! Have a nice day!");
        System.out.println("***************************");

    }

    static void showBalance(double balance) {
        System.out.println("***************");
        System.out.printf("$%,.2f\n", balance);
    }

    static double deposit(double balance) {

        double amount;
        System.out.println("***************");
        System.out.print("Enter the amount to be deposited : ");
        amount = sc.nextDouble();

        if (amount < 0) {
            System.out.println("Amount can't be negative.");
        } else {
            balance += amount;
        }

        return balance;

    }

    static double withdraw(double balance) {

        double amount;
        System.out.println("***************");
        System.out.print("Enter the amount to be withdrawed : ");
        amount = sc.nextDouble();

        if (amount > balance) {
            System.out.println("Insufficient balance.");
        } else if (amount < 0) {
            System.out.println("Amount can't be negative.");
        } else {
            balance -= amount;
        }

        return balance;
    }
}