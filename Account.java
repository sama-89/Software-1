public class Account {
    private String accountNumber;
    private String ownerName;
    private String username;
    private String password;
    private double balance;

    public Account(String accountNumber, String ownerName, String username, String password, double initialBalance) {
        this.accountNumber = accountNumber;
        this.ownerName = ownerName;
        this.username = username;
        this.password = password;
        this.balance = initialBalance;
    }

    public boolean checkPassword(String password) {
        return this.password != null && this.password.equals(password);
    }

    public String getUsername() {
        return username;
    }

    public void deposit(double amount) {
        if (amount > 0) {
            balance += amount;
            System.out.println(" Deposited: " + amount + " EGP");
        } else {
            System.out.println(" Invalid deposit amount.");
        }
    }

    public void withdraw(double amount) {
        if (amount > balance) {
            System.out.println(" Insufficient balance!");
        } else if (amount <= 0) {
            System.out.println(" Invalid amount.");
        } else {
            balance -= amount;
            System.out.println(" Withdrew: " + amount + " EGP");
        }
    }

    public double getBalance() {
        return balance;
    }

    public String getAccountNumber() {
        return accountNumber;
    }

    public String getOwnerName() {
        return ownerName;
    }

    public void printInfo() {
        System.out.println("Account: " + accountNumber + " | Owner: " + ownerName + " | Balance: " + balance + " EGP");
    }
}
