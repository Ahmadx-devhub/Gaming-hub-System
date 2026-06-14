package gui;

import javax.swing.*;
import java.awt.*;
import java.awt.event.ActionEvent;
import java.awt.geom.RoundRectangle2D;
import services.AuthenticationService;

public class RegisterPage extends JFrame {
    private JTextField usernameField;
    private JPasswordField passwordField;
    private JPasswordField confirmPasswordField;
    private JButton registerButton;
    private JButton backButton;
    private JLabel statusLabel;

    public RegisterPage() {
        setTitle("Register - Gaming Hub");
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        setSize(500, 550);
        setLocationRelativeTo(null);
        setResizable(false);

        // Main panel with gradient background
        JPanel mainPanel = new JPanel() {
            @Override
            protected void paintComponent(Graphics g) {
                Graphics2D g2d = (Graphics2D) g;
                g2d.setRenderingHint(RenderingHints.KEY_ANTIALIASING, RenderingHints.VALUE_ANTIALIAS_ON);
                GradientPaint gradient = new GradientPaint(0, 0, new Color(30, 35, 50), 0, getHeight(), new Color(50, 55, 75));
                g2d.setPaint(gradient);
                g2d.fillRect(0, 0, getWidth(), getHeight());
            }
        };
        mainPanel.setLayout(new BoxLayout(mainPanel, BoxLayout.Y_AXIS));
        mainPanel.setBorder(BorderFactory.createEmptyBorder(30, 40, 30, 40));
        mainPanel.setOpaque(false);

        
        JLabel titleLabel = new JLabel("Create Account");
        titleLabel.setFont(new Font("Arial", Font.BOLD, 26));
        titleLabel.setForeground(new Color(255, 107, 107));
        titleLabel.setAlignmentX(CENTER_ALIGNMENT);
        mainPanel.add(titleLabel);
        mainPanel.add(Box.createVerticalStrut(25));

        // Username
        JLabel userLabel = new JLabel("Username:");
        userLabel.setFont(new Font("Arial", Font.PLAIN, 13));
        userLabel.setForeground(new Color(200, 200, 200));
        mainPanel.add(userLabel);
        usernameField = new JTextField(20);
        usernameField.setMaximumSize(new Dimension(Integer.MAX_VALUE, 40));
        usernameField.setFont(new Font("Arial", Font.PLAIN, 14));
        usernameField.setBackground(new Color(45, 50, 70));
        usernameField.setForeground(Color.WHITE);
        usernameField.setCaretColor(new Color(255, 107, 107));
        usernameField.setBorder(BorderFactory.createLineBorder(new Color(255, 107, 107), 2));
        mainPanel.add(usernameField);
        mainPanel.add(Box.createVerticalStrut(15));

        // Password
        JLabel passLabel = new JLabel("Password:");
        passLabel.setFont(new Font("Arial", Font.PLAIN, 13));
        passLabel.setForeground(new Color(200, 200, 200));
        mainPanel.add(passLabel);
        passwordField = new JPasswordField(20);
        passwordField.setMaximumSize(new Dimension(Integer.MAX_VALUE, 40));
        passwordField.setFont(new Font("Arial", Font.PLAIN, 14));
        passwordField.setBackground(new Color(45, 50, 70));
        passwordField.setForeground(Color.WHITE);
        passwordField.setCaretColor(new Color(255, 107, 107));
        passwordField.setBorder(BorderFactory.createLineBorder(new Color(255, 107, 107), 2));
        mainPanel.add(passwordField);
        mainPanel.add(Box.createVerticalStrut(15));

        // Confirm Password
        JLabel confirmLabel = new JLabel("Confirm Password:");
        confirmLabel.setFont(new Font("Arial", Font.PLAIN, 13));
        confirmLabel.setForeground(new Color(200, 200, 200));
        mainPanel.add(confirmLabel);
        confirmPasswordField = new JPasswordField(20);
        confirmPasswordField.setMaximumSize(new Dimension(Integer.MAX_VALUE, 40));
        confirmPasswordField.setFont(new Font("Arial", Font.PLAIN, 14));
        confirmPasswordField.setBackground(new Color(45, 50, 70));
        confirmPasswordField.setForeground(Color.WHITE);
        confirmPasswordField.setCaretColor(new Color(255, 107, 107));
        confirmPasswordField.setBorder(BorderFactory.createLineBorder(new Color(255, 107, 107), 2));
        mainPanel.add(confirmPasswordField);
        mainPanel.add(Box.createVerticalStrut(20));

        // Status label
        statusLabel = new JLabel("");
        statusLabel.setForeground(new Color(100, 200, 100));
        statusLabel.setAlignmentX(CENTER_ALIGNMENT);
        mainPanel.add(statusLabel);
        mainPanel.add(Box.createVerticalStrut(10));

        // Button panel
        JPanel buttonPanel = new JPanel();
        buttonPanel.setOpaque(false);
        buttonPanel.setLayout(new GridLayout(2, 1, 0, 10));
        buttonPanel.setMaximumSize(new Dimension(Integer.MAX_VALUE, 110));

        registerButton = createModernButton("Register", new Color(255, 107, 107));
        registerButton.addActionListener(this::handleRegister);
        buttonPanel.add(registerButton);

        backButton = createModernButton("Back to Sign In", new Color(100, 150, 200));
        backButton.addActionListener(this::handleBack);
        buttonPanel.add(backButton);

        mainPanel.add(buttonPanel);

        add(mainPanel);
        setVisible(true);
    }

    private JButton createModernButton(String text, Color accentColor) {
        JButton button = new JButton(text) {
            @Override
            protected void paintComponent(Graphics g) {
                Graphics2D g2d = (Graphics2D) g;
                g2d.setRenderingHint(RenderingHints.KEY_ANTIALIASING, RenderingHints.VALUE_ANTIALIAS_ON);
                
                int width = getWidth();
                int height = getHeight();
                
                if (getModel().isPressed()) {
                    GradientPaint gradient = new GradientPaint(0, 0, accentColor.darker(), 0, height, accentColor);
                    g2d.setPaint(gradient);
                } else if (getModel().isRollover()) {
                    GradientPaint gradient = new GradientPaint(0, 0, accentColor, 0, height, accentColor.darker());
                    g2d.setPaint(gradient);
                } else {
                    GradientPaint gradient = new GradientPaint(0, 0, accentColor, 0, height, accentColor.darker());
                    g2d.setPaint(gradient);
                }
                
                g2d.fillRoundRect(0, 0, width, height, 15, 15);
                
                g2d.setColor(Color.WHITE);
                g2d.setFont(getFont());
                FontMetrics fm = g2d.getFontMetrics();
                int x = (width - fm.stringWidth(getText())) / 2;
                int y = ((height - fm.getHeight()) / 2) + fm.getAscent();
                g2d.drawString(getText(), x, y);
            }
        };
        button.setFont(new Font("Arial", Font.BOLD, 14));
        button.setPreferredSize(new Dimension(400, 50));
        button.setContentAreaFilled(false);
        button.setBorderPainted(false);
        button.setFocusPainted(false);
        button.setCursor(new Cursor(Cursor.HAND_CURSOR));
        return button;
    }

    private void handleRegister(ActionEvent e) {
        String username = usernameField.getText().trim();
        String password = new String(passwordField.getPassword());
        String confirmPassword = new String(confirmPasswordField.getPassword());

        if (username.isEmpty() || password.isEmpty() || confirmPassword.isEmpty()) {
            statusLabel.setText("Please fill all fields");
            statusLabel.setForeground(Color.RED);
            return;
        }

        if (AuthenticationService.register(username, password, confirmPassword)) {
            statusLabel.setText("Registration successful!");
            statusLabel.setForeground(new Color(0, 150, 0));
            registerButton.setEnabled(false);
            backButton.setEnabled(false);

            Timer t = new Timer(1500, ev -> {
                dispose();
                new Dashboard();
            });
            t.setRepeats(false);
            t.start();
        } else {
            statusLabel.setText("Registration failed. Username may be taken.");
            statusLabel.setForeground(Color.RED);
            passwordField.setText("");
            confirmPasswordField.setText("");
        }
    }

    private void handleBack(ActionEvent e) {
        dispose();
        new LoginPage();
    }
}
