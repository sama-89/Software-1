import java.util.ArrayList;
import java.util.List;

public class Bank {
    private List<Account> accounts = new ArrayList<>();

    public Bank() {
        // Demo account for testing
        accounts.add(new Account("1001", "Ahmed Mohamed", "ahmed", "1234", 1000));
    }

    public Account login(String username, String password) {
        if (username == null || password == null) return null;
        for (Account acc : accounts) {
            if (username.equals(acc.getUsername()) && acc.checkPassword(password)) {
                return acc;
            }
        }
        return null;
    }

    public boolean register(String accountNumber, String ownerName, String username, String password, double initialBalance) {
        for (Account acc : accounts) {
            if (acc.getUsername().equals(username)) {
                return false; // Username already taken
            }
        }
        accounts.add(new Account(accountNumber, ownerName, username, password, initialBalance));
        return true;
    }
}
