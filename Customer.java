public class Customer {
    private String name;
    private String phone;
    private Account account;

    public Customer(String name, String phone, Account account) {
        this.name = name;
        this.phone = phone;
        this.account = account;
    }

    public Account getAccount() {
        return account;
    }

    public void showProfile() {
        System.out.println(" Customer: " + name + " | Phone: " + phone);
        account.printInfo();
    }
}
