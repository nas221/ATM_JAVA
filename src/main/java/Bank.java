import java.util.HashMap;
import java.util.Map;

public class Bank {
    private static final Map<String, Account> accounts = new HashMap<>();

    static {
        accounts.put("1001", new Account("1001", "1234", "Alice Johnson", 5000.00));
        accounts.put("1002", new Account("1002", "5678", "Bob Smith",    12500.50));
        accounts.put("1003", new Account("1003", "0000", "Carol White",   300.00));
    }

    public static Account login(String accountNumber, String pin) {
        Account acc = accounts.get(accountNumber);
        if (acc != null && acc.checkPin(pin)) return acc;
        return null;
    }
}
