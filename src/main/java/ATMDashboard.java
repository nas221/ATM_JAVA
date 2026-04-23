import javax.swing.*;
import javax.swing.border.EmptyBorder;
import java.awt.*;
import java.util.List;

public class ATMDashboard extends JFrame {

    private final Account account;
    private JLabel balanceLabel;

    ATMDashboard(Account account) {
        this.account = account;

        setTitle("ATM - Welcome, " + account.getHolderName());
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        setSize(480, 520);
        setLocationRelativeTo(null);
        setResizable(false);

        JPanel root = new JPanel(new BorderLayout(10, 10));
        root.setBackground(new Color(30, 40, 60));
        root.setBorder(new EmptyBorder(20, 30, 20, 30));
        setContentPane(root);

        root.add(buildHeader(), BorderLayout.NORTH);
        root.add(buildButtons(), BorderLayout.CENTER);
        root.add(buildFooter(), BorderLayout.SOUTH);

        setVisible(true);
    }

    private JPanel buildHeader() {
        JPanel panel = new JPanel(new GridLayout(3, 1, 0, 4));
        panel.setOpaque(false);

        JLabel title = new JLabel("AUTOMATED TELLER MACHINE", SwingConstants.CENTER);
        title.setFont(new Font("Arial", Font.BOLD, 16));
        title.setForeground(Color.WHITE);

        JLabel name = new JLabel("Account: " + account.getHolderName() + "  |  #" + account.getAccountNumber(),
                SwingConstants.CENTER);
        name.setFont(new Font("Arial", Font.PLAIN, 12));
        name.setForeground(new Color(170, 200, 255));

        balanceLabel = new JLabel("Balance: $" + String.format("%.2f", account.getBalance()),
                SwingConstants.CENTER);
        balanceLabel.setFont(new Font("Arial", Font.BOLD, 18));
        balanceLabel.setForeground(new Color(80, 220, 130));

        panel.add(title);
        panel.add(name);
        panel.add(balanceLabel);
        return panel;
    }

    private JPanel buildButtons() {
        JPanel panel = new JPanel(new GridLayout(4, 1, 0, 14));
        panel.setOpaque(false);
        panel.setBorder(new EmptyBorder(20, 0, 20, 0));

        panel.add(makeButton("Check Balance",   new Color(52, 120, 200),  e -> showBalance()));
        panel.add(makeButton("Deposit",          new Color(40, 160, 100),  e -> doDeposit()));
        panel.add(makeButton("Withdraw",         new Color(200, 100, 40),  e -> doWithdraw()));
        panel.add(makeButton("Mini Statement",   new Color(120, 70, 200),  e -> showStatement()));
        return panel;
    }

    private JButton makeButton(String text, Color color, java.awt.event.ActionListener action) {
        JButton btn = new JButton(text);
        btn.setFont(new Font("Arial", Font.BOLD, 14));
        btn.setBackground(color);
        btn.setForeground(Color.WHITE);
        btn.setFocusPainted(false);
        btn.setBorderPainted(false);
        btn.setCursor(Cursor.getPredefinedCursor(Cursor.HAND_CURSOR));
        btn.addActionListener(action);
        return btn;
    }

    private JPanel buildFooter() {
        JPanel panel = new JPanel(new FlowLayout(FlowLayout.RIGHT));
        panel.setOpaque(false);
        JButton logout = new JButton("Logout");
        logout.setFont(new Font("Arial", Font.PLAIN, 12));
        logout.setBackground(new Color(180, 50, 50));
        logout.setForeground(Color.WHITE);
        logout.setFocusPainted(false);
        logout.setBorderPainted(false);
        logout.setCursor(Cursor.getPredefinedCursor(Cursor.HAND_CURSOR));
        logout.addActionListener(e -> {
            dispose();
            new Login();
        });
        panel.add(logout);
        return panel;
    }

    private void refreshBalance() {
        balanceLabel.setText("Balance: $" + String.format("%.2f", account.getBalance()));
    }

    private void showBalance() {
        JOptionPane.showMessageDialog(this,
                "Current Balance: $" + String.format("%.2f", account.getBalance()),
                "Balance Inquiry", JOptionPane.INFORMATION_MESSAGE);
    }

    private void doDeposit() {
        String input = JOptionPane.showInputDialog(this, "Enter deposit amount:", "Deposit", JOptionPane.PLAIN_MESSAGE);
        if (input == null) return;
        try {
            double amount = Double.parseDouble(input.trim());
            if (amount <= 0) throw new NumberFormatException();
            account.deposit(amount);
            refreshBalance();
            JOptionPane.showMessageDialog(this,
                    "Deposited $" + String.format("%.2f", amount) + " successfully.\nNew Balance: $" + String.format("%.2f", account.getBalance()),
                    "Success", JOptionPane.INFORMATION_MESSAGE);
        } catch (NumberFormatException ex) {
            JOptionPane.showMessageDialog(this, "Invalid amount. Please enter a positive number.",
                    "Error", JOptionPane.ERROR_MESSAGE);
        }
    }

    private void doWithdraw() {
        String input = JOptionPane.showInputDialog(this, "Enter withdrawal amount:", "Withdraw", JOptionPane.PLAIN_MESSAGE);
        if (input == null) return;
        try {
            double amount = Double.parseDouble(input.trim());
            if (amount <= 0) throw new NumberFormatException();
            if (!account.withdraw(amount)) {
                JOptionPane.showMessageDialog(this, "Insufficient funds.\nAvailable: $" + String.format("%.2f", account.getBalance()),
                        "Error", JOptionPane.ERROR_MESSAGE);
                return;
            }
            refreshBalance();
            JOptionPane.showMessageDialog(this,
                    "Withdrew $" + String.format("%.2f", amount) + " successfully.\nNew Balance: $" + String.format("%.2f", account.getBalance()),
                    "Success", JOptionPane.INFORMATION_MESSAGE);
        } catch (NumberFormatException ex) {
            JOptionPane.showMessageDialog(this, "Invalid amount. Please enter a positive number.",
                    "Error", JOptionPane.ERROR_MESSAGE);
        }
    }

    private void showStatement() {
        List<String> txns = account.getTransactions();
        StringBuilder sb = new StringBuilder();
        for (String t : txns) sb.append(t).append("\n");
        JTextArea area = new JTextArea(sb.toString());
        area.setEditable(false);
        area.setFont(new Font("Monospaced", Font.PLAIN, 12));
        JScrollPane scroll = new JScrollPane(area);
        scroll.setPreferredSize(new Dimension(380, 200));
        JOptionPane.showMessageDialog(this, scroll, "Mini Statement", JOptionPane.PLAIN_MESSAGE);
    }
}
