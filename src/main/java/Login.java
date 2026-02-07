import javax.swing.*;

public class Login extends JFrame {
    Login() {
        setTitle("AUTOMATED TELLER MACHINE");
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);

        ImageIcon i = new ImageIcon(ClassLoader.getSystemResource("icons/"));
        JLabel label = new JLabel(i);
        add(label);

        setSize(800, 480);   // or use pack() if you want window sized to image
        setLocationRelativeTo(null);
        setVisible(true);
    }

    public static void main(String[] args) {
        SwingUtilities.invokeLater(Login::new);
    }
}
