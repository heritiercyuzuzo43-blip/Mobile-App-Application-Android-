import javax.swing.*;
import java.awt.*;

public class LoginApplication extends JFrame {
    private JTextField usernameField;
    private JPasswordField passwordField;

    public LoginApplication() {
        setTitle("Login Page");
        setSize(350, 230);
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        setLocationRelativeTo(null);

        JPanel panel = new JPanel(new GridLayout(3, 2, 10, 10));
        panel.setBorder(BorderFactory.createEmptyBorder(20, 20, 20, 20));

        panel.add(new JLabel("Username:"));
        usernameField = new JTextField();
        panel.add(usernameField);

        panel.add(new JLabel("Password:"));
        passwordField = new JPasswordField();
        panel.add(passwordField);

        JButton loginButton = new JButton("Login");
        panel.add(new JLabel());
        panel.add(loginButton);

        loginButton.addActionListener(e -> verifyLogin());

        add(panel);
        setVisible(true);
    }

    private void verifyLogin() {
        String username = usernameField.getText();
        String password = new String(passwordField.getPassword());

        // Sample login credentials
        if (username.equals("admin") && password.equals("1234")) {
            JFrame welcomeFrame = new JFrame("Welcome");
            welcomeFrame.setSize(300, 180);
            welcomeFrame.setDefaultCloseOperation(JFrame.DISPOSE_ON_CLOSE);
            welcomeFrame.setLocationRelativeTo(this);

            JPanel resultPanel = new JPanel(new GridLayout(3, 1, 5, 5));
            resultPanel.setBorder(BorderFactory.createEmptyBorder(20, 20, 20, 20));
            resultPanel.add(new JLabel("Login Successful!", SwingConstants.CENTER));
            resultPanel.add(new JLabel("Username: " + username, SwingConstants.CENTER));
            resultPanel.add(new JLabel("Password: " + password, SwingConstants.CENTER));

            welcomeFrame.add(resultPanel);
            welcomeFrame.setVisible(true);
        } else {
            JOptionPane.showMessageDialog(
                this,
                "Invalid username or password.",
                "Login Failed",
                JOptionPane.ERROR_MESSAGE
            );
        }
    }

    public static void main(String[] args) {
        SwingUtilities.invokeLater(LoginApplication::new);
    }
}
