import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);
        Bank bank = new Bank();
        Account account = null;

        while (account == null) {
            System.out.println("===== Bank System =====");
            System.out.println("1 - Login");
            System.out.println("2 - Create account");
            System.out.print("Choose (1-2): ");
            String startChoice = input.nextLine().trim();

            if (startChoice.equals("1")) {
                System.out.println("\n--- Login ---");
                System.out.print("Username: ");
                String username = input.nextLine().trim();
                System.out.print("Password: ");
                String password = input.nextLine();

                account = bank.login(username, password);

                if (account == null) {
                    System.out.println("Login failed. Check username and password.\n");
                }
            } else if (startChoice.equals("2")) {
                System.out.println("\n--- Create account ---");
                System.out.print("Account number: ");
                String accountNumber = input.nextLine().trim();
                System.out.print("Owner name: ");
                String ownerName = input.nextLine().trim();
                System.out.print("Username: ");
                String newUsername = input.nextLine().trim();
                System.out.print("Password: ");
                String newPassword = input.nextLine();
                System.out.print("Initial balance (default 0): ");
                String balanceStr = input.nextLine().trim();
                double initialBalance = 0;
                if (!balanceStr.isEmpty()) {
                    try {
                        initialBalance = Double.parseDouble(balanceStr);
                    } catch (NumberFormatException e) {
                        initialBalance = 0;
                    }
                }

                if (bank.register(accountNumber, ownerName, newUsername, newPassword, initialBalance)) {
                    System.out.println("Account created successfully. You can now login.\n");
                } else {
                    System.out.println("Username already taken. Try another.\n");
                }
            } else {
                System.out.println("Invalid choice.\n");
            }
        }

        System.out.println("\nLogin successful! Welcome " + account.getOwnerName());

        while (true) {
            System.out.println("\n--- Menu ---");
            System.out.println("1 - View balance");
            System.out.println("2 - Deposit");
            System.out.println("3 - Withdraw");
            System.out.println("4 - View account info");
            System.out.println("5 - Logout");
            System.out.print("Choose (1-5): ");

            String choice = input.nextLine().trim();

            switch (choice) {
                case "1":
                    System.out.println("Balance: " + account.getBalance() + " EGP");
                    break;
                case "2":
                    System.out.print("Amount to deposit: ");
                    try {
                        double dep = Double.parseDouble(input.nextLine().trim());
                        account.deposit(dep);
                    } catch (NumberFormatException e) {
                        System.out.println("Enter a valid number.");
                    }
                    break;
                case "3":
                    System.out.print("Amount to withdraw: ");
                    try {
                        double wit = Double.parseDouble(input.nextLine().trim());
                        account.withdraw(wit);
                    } catch (NumberFormatException e) {
                        System.out.println("Enter a valid number.");
                    }
                    break;
                case "4":
                    account.printInfo();
                    break;
                case "5":
                    System.out.println("Logged out. Goodbye.");
                    input.close();
                    return;
                default:
                    System.out.println("Invalid choice.");
            }
        }
    }
}
