import java.util.ArrayList;
import java.util.List;

public class Account {
    private final String accountNumber;
    private final String pin;
    private final String holderName;
    private double balance;
    private final List<String> transactions = new ArrayList<>();

    public Account(String accountNumber, String pin, String holderName, double balance) {
        this.accountNumber = accountNumber;
        this.pin = pin;
        this.holderName = holderName;
        this.balance = balance;
        transactions.add("Opening balance: $" + String.format("%.2f", balance));
    }

    public boolean checkPin(String input) {
        return pin.equals(input);
    }

    public String getAccountNumber() { return accountNumber; }
    public String getHolderName()    { return holderName; }
    public double getBalance()       { return balance; }

    public void deposit(double amount) {
        balance += amount;
        transactions.add("Deposited: $" + String.format("%.2f", amount) + "  | Balance: $" + String.format("%.2f", balance));
    }

    public boolean withdraw(double amount) {
        if (amount > balance) return false;
        balance -= amount;
        transactions.add("Withdrew:  $" + String.format("%.2f", amount) + "  | Balance: $" + String.format("%.2f", balance));
        return true;
    }

    public List<String> getTransactions() {
        return new ArrayList<>(transactions);
    }
}
