import javax.swing.*;
import javax.swing.border.EmptyBorder;
import java.awt.*;

public class Login extends JFrame {

    private JTextField accountField;
    private JPasswordField pinField;
    private JLabel errorLabel;

    Login() {
        setTitle("ATM - Login");
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        setSize(420, 400);
        setLocationRelativeTo(null);
        setResizable(false);

        JPanel root = new JPanel(new BorderLayout());
        root.setBackground(new Color(30, 40, 60));
        setContentPane(root);

        root.add(buildHeader(), BorderLayout.NORTH);
        root.add(buildForm(),   BorderLayout.CENTER);

        setVisible(true);
    }

    private JPanel buildHeader() {
        JPanel panel = new JPanel(new GridLayout(2, 1, 0, 6));
        panel.setBackground(new Color(20, 30, 50));
        panel.setBorder(new EmptyBorder(24, 20, 16, 20));

        ImageIcon icon = new ImageIcon(ClassLoader.getSystemResource("icons/logo.jpg"));
        Image scaled = icon.getImage().getScaledInstance(60, 60, Image.SCALE_SMOOTH);
        JLabel logo = new JLabel(new ImageIcon(scaled), SwingConstants.CENTER);

        JLabel title = new JLabel("AUTOMATED TELLER MACHINE", SwingConstants.CENTER);
        title.setFont(new Font("Arial", Font.BOLD, 16));
        title.setForeground(Color.WHITE);

        panel.add(logo);
        panel.add(title);
        return panel;
    }

    private JPanel buildForm() {
        JPanel panel = new JPanel(new GridBagLayout());
        panel.setBackground(new Color(30, 40, 60));
        panel.setBorder(new EmptyBorder(10, 40, 20, 40));

        GridBagConstraints c = new GridBagConstraints();
        c.fill = GridBagConstraints.HORIZONTAL;
        c.insets = new Insets(6, 0, 6, 0);
        c.gridx = 0; c.weightx = 1;

        JLabel accLabel = label("Account Number");
        accountField = new JTextField();
        styleField(accountField);

        JLabel pinLabel = label("PIN");
        pinField = new JPasswordField();
        styleField(pinField);

        errorLabel = new JLabel(" ", SwingConstants.CENTER);
        errorLabel.setForeground(new Color(255, 100, 100));
        errorLabel.setFont(new Font("Arial", Font.PLAIN, 12));

        JButton loginBtn = new JButton("LOGIN");
        loginBtn.setFont(new Font("Arial", Font.BOLD, 14));
        loginBtn.setBackground(new Color(52, 120, 200));
        loginBtn.setForeground(Color.WHITE);
        loginBtn.setFocusPainted(false);
        loginBtn.setBorderPainted(false);
        loginBtn.setCursor(Cursor.getPredefinedCursor(Cursor.HAND_CURSOR));
        loginBtn.addActionListener(e -> attemptLogin());

        pinField.addActionListener(e -> attemptLogin());

        c.gridy = 0; panel.add(accLabel,  c);
        c.gridy = 1; panel.add(accountField, c);
        c.gridy = 2; panel.add(pinLabel,  c);
        c.gridy = 3; panel.add(pinField,  c);
        c.gridy = 4; panel.add(errorLabel, c);
        c.gridy = 5; panel.add(loginBtn,  c);

        JLabel hint = new JLabel("Demo accounts: 1001/1234  1002/5678  1003/0000", SwingConstants.CENTER);
        hint.setFont(new Font("Arial", Font.PLAIN, 10));
        hint.setForeground(new Color(120, 140, 180));
        c.gridy = 6; c.insets = new Insets(14, 0, 0, 0);
        panel.add(hint, c);

        return panel;
    }

    private JLabel label(String text) {
        JLabel l = new JLabel(text);
        l.setForeground(new Color(170, 200, 255));
        l.setFont(new Font("Arial", Font.PLAIN, 12));
        return l;
    }

    private void styleField(JTextField field) {
        field.setFont(new Font("Arial", Font.PLAIN, 14));
        field.setBackground(new Color(50, 65, 90));
        field.setForeground(Color.WHITE);
        field.setCaretColor(Color.WHITE);
        field.setBorder(BorderFactory.createCompoundBorder(
                BorderFactory.createLineBorder(new Color(80, 110, 160)),
                BorderFactory.createEmptyBorder(6, 8, 6, 8)));
    }

    private void attemptLogin() {
        String accNum = accountField.getText().trim();
        String pin    = new String(pinField.getPassword());
        Account acc   = Bank.login(accNum, pin);
        if (acc != null) {
            dispose();
            new ATMDashboard(acc);
        } else {
            errorLabel.setText("Invalid account number or PIN.");
            pinField.setText("");
        }
    }

    public static void main(String[] args) {
        SwingUtilities.invokeLater(Login::new);
    }
}
