
import java.util.Scanner;

public class Main {

    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);

        final int CORRECT_PIN = 1234;
        int attempts = 0;
        boolean isLoggedIn = false;

        double balance = 2500.75;
        int transactionsCount = 0;

        // Login
        while (attempts < 3) {

            System.out.print("Enter your 4-digit PIN: ");
            int pin = sc.nextInt();

            if (pin == CORRECT_PIN) {
                isLoggedIn = true;
                System.out.println("Login successful!");
                break;
            } else {
                attempts++;
                System.out.println("Incorrect PIN. Attempts left: "
                        + (3 - attempts));
            }
        }

        if (!isLoggedIn) {
            System.out.println("Your account has been locked.");
        } else {

            int choice;

            do {

                System.out.println("\n========= ATM =========");
                System.out.println("1. Check Balance");
                System.out.println("2. Deposit");
                System.out.println("3. Withdraw");
                System.out.println("4. Show Account Status");
                System.out.println("5. Exit");
                System.out.println("=======================");

                System.out.print("Choose an option: ");
                choice = sc.nextInt();

                switch (choice) {

                    case 1:
                        System.out.printf("Current Balance: \t "+
                                balance);
                        break;

                    case 2:
                        System.out.print("Enter deposit amount: ");
                        double depositAmount = sc.nextDouble();

                        if (depositAmount <= 0) {
                            System.out.println("Invalid amount.");
                        } else {
                            balance += depositAmount;
                            transactionsCount++;

                            System.out.println("Deposit successful!");
                            System.out.printf("Updated Balance: \t"+
                                    balance);
                        }
                        break;

                    case 3:
                        System.out.print("Enter withdrawal amount: ");
                        double withdrawAmount = sc.nextDouble();

                        if (withdrawAmount == 0) {
                            System.out.println("Transaction cancelled.");
                        } else if (withdrawAmount < 0) {
                            System.out.println("Invalid amount.");
                        } else if (withdrawAmount > balance) {
                            System.out.println("Insufficient balance.");
                        } else {
                            balance -= withdrawAmount;
                            transactionsCount++;

                            System.out.println("Withdrawal successful!");
                            System.out.printf("Updated Balance: \t"+
                                    balance);

                            if (balance == 0) {
                                System.out.println(
                                        "Warning: Your account is empty.");
                            }
                        }
                        break;

                    case 4:
                        if (balance >= 5000) {
                            System.out.println("VIP Customer");
                        } else if (balance >= 1000) {
                            System.out.println("Regular Customer");
                        } else {
                            System.out.println("Low Balance");
                        }
                        break;

                    case 5:
                        System.out.println(
                                "Thank you for using our ATM.");
                        System.out.println("Total Transactions: "
                                + transactionsCount);
                        break;

                    default:
                        System.out.println("Invalid option.");
                }

                if (choice == 5) {
                    break;
                }

            } while (true);
        }

        sc.close();
    }
}
