public class Transaction {
    private String type; // "DEPOSIT" or "WITHDRAW" or "TRANSFER"
    private double amount;
    private String date;

    public Transaction(String type, double amount, String date) {
        this.type = type;
        this.amount = amount;
        this.date = date;
    }

    public void printTransaction() {
        System.out.println("[" + date + "] " + type + " -> " + amount + " EGP");
    }
}