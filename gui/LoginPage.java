package gui;

import javax.swing.*;
import java.awt.*;
import java.awt.event.ActionEvent;
import java.awt.geom.RoundRectangle2D;
import services.AuthenticationService;

public class LoginPage extends JFrame {
    private JTextField usernameField;
    private JPasswordField passwordField;
    private JButton loginButton;
    private JButton registerButton;
    private JLabel statusLabel;

    public LoginPage() {
        setTitle("Sign In - Gaming Hub");
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        setSize(500, 450);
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

        JLabel titleLabel = new JLabel("Gaming Hub");
        titleLabel.setFont(new Font("Arial", Font.BOLD, 26));
        titleLabel.setForeground(new Color(255, 107, 107));
        titleLabel.setAlignmentX(Component.CENTER_ALIGNMENT);
        mainPanel.add(titleLabel);
        mainPanel.add(Box.createVerticalStrut(30));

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
        mainPanel.add(Box.createVerticalStrut(20));

        statusLabel = new JLabel("");
        statusLabel.setForeground(new Color(100, 200, 100));
        statusLabel.setAlignmentX(Component.CENTER_ALIGNMENT);
        mainPanel.add(statusLabel);
        mainPanel.add(Box.createVerticalStrut(15));

        JPanel buttonPanel = new JPanel();
        buttonPanel.setOpaque(false);
        buttonPanel.setLayout(new GridLayout(2, 1, 0, 10));
        buttonPanel.setMaximumSize(new Dimension(Integer.MAX_VALUE, 110));

        loginButton = createModernButton("Sign In", new Color(255, 107, 107));
        loginButton.addActionListener(this::handleLogin);
        buttonPanel.add(loginButton);

        registerButton = createModernButton("Create New Account", new Color(100, 200, 100));
        registerButton.addActionListener(this::handleRegister);
        buttonPanel.add(registerButton);

        mainPanel.add(buttonPanel);

        add(mainPanel);
        getRootPane().setDefaultButton(loginButton);
        setVisible(true);
        SwingUtilities.invokeLater(() -> usernameField.requestFocusInWindow());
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

    private void handleLogin(ActionEvent e) {
        String username = usernameField.getText().trim();
        String password = new String(passwordField.getPassword());

        if (username.isEmpty() || password.isEmpty()) {
            statusLabel.setText("Please enter username and password");
            return;
        }

        if (AuthenticationService.login(username, password)) {
            statusLabel.setText("");
            dispose();
            new Dashboard();
        } else {
            statusLabel.setText("Invalid credentials");
            passwordField.setText("");
        }
    }

    private void handleRegister(ActionEvent e) {
        dispose();
        new RegisterPage();
    }
}
