package banking;

import java.util.HashMap;
import java.util.Map;

public class Bank {
    private final Map<String, Account> accounts = new HashMap<>();

    public Bank() {
        // Demo accounts
        accounts.put("user1", new Account("user1", "1234", 500.00));
        accounts.put("user2", new Account("user2", "4321", 1200.00));
    }

    public Account login(String username, String pin) {
        Account acc = accounts.get(username);
        if (acc == null) return null;
        return acc.checkPin(pin) ? acc : null;
    }
}
