package banking;

import java.util.Scanner;

public class App {

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        Bank bank = new Bank();

        while (true) {
            System.out.println("\n=== SIMPLE BANKING SYSTEM ===");
            System.out.println("1) Login");
            System.out.println("0) Exit");
            System.out.print("Choose: ");

            int choice = readInt(sc);

            if (choice == 0) {
                System.out.println("Bye!");
                break;
            }

            if (choice != 1) {
                System.out.println("Invalid choice.");
                continue;
            }

            System.out.print("\nEnter username: ");
            String username = sc.nextLine().trim();

            System.out.print("Enter PIN: ");
            String pin = sc.nextLine().trim();

            Account current = bank.login(username, pin);
            if (current == null) {
                System.out.println("Login failed. Invalid username or PIN.");
                continue;
            }

            System.out.println("Login successful.");

            boolean loggedIn = true;
            while (loggedIn) {
                System.out.println("\n=== BANK MENU ===");
                System.out.println("1) View balance");
                System.out.println("2) Deposit money");
                System.out.println("3) Withdraw money");
                System.out.println("4) View transaction history");
                System.out.println("5) Logout");
                System.out.print("Choose: ");

                int menu = readInt(sc);

                switch (menu) {
                    case 1 -> {
                        System.out.printf("Current balance: $%.2f%n", current.getBalance());
                    }
                    case 2 -> {
                        System.out.print("Enter amount to deposit: ");
                        double amt = readDouble(sc);
                        if (amt <= 0) {
                            System.out.println("Amount must be greater than 0.");
                        } else {
                            current.deposit(amt);
                            System.out.printf("Deposit successful. New balance: $%.2f%n",
                                    current.getBalance());
                        }
                    }
                    case 3 -> {
                        System.out.print("Enter amount to withdraw: ");
                        double amt = readDouble(sc);
                        if (amt <= 0) {
                            System.out.println("Amount must be greater than 0.");
                        } else if (!current.withdraw(amt)) {
                            System.out.println("Insufficient funds.");
                        } else {
                            System.out.printf("Withdrawal successful. New balance: $%.2f%n",
                                    current.getBalance());
                        }
                    }
                    case 4 -> {
                        System.out.println("\n--- Transaction History ---");
                        if (current.getTransactions().isEmpty()) {
                            System.out.println("No transactions yet.");
                        } else {
                            for (String t : current.getTransactions()) {
                                System.out.println(t);
                            }
                        }
                    }
                    case 5 -> {
                        System.out.println("Logged out.");
                        loggedIn = false;
                    }
                    default -> System.out.println("Invalid choice.");
                }
            }
        }

        sc.close();
    }

    private static int readInt(Scanner sc) {
        while (true) {
            try {
                return Integer.parseInt(sc.nextLine().trim());
            } catch (NumberFormatException e) {
                System.out.print("Enter a number: ");
            }
        }
    }

    private static double readDouble(Scanner sc) {
        while (true) {
            try {
                return Double.parseDouble(sc.nextLine().trim());
            } catch (NumberFormatException e) {
                System.out.print("Enter a valid amount: ");
            }
        }
    }
}
