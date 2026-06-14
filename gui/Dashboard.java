package gui;

import javax.swing.*;
import java.awt.*;
import models.User;
import services.AuthenticationService;
import database.UserDAO;
import games.TicTacToeGame;
import games.SnakeGame;
import games.NumberGuessingGame;

public class Dashboard extends JFrame {
    private JLabel welcomeLabel;
    private User currentUser;

    public Dashboard() {
        setTitle("Gaming Hub - Dashboard");
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        setSize(700, 600);
        setLocationRelativeTo(null);
        setResizable(false);

        currentUser = AuthenticationService.getCurrentUser();
        if (currentUser == null) {
            JOptionPane.showMessageDialog(null,
                    "No active session. Please sign in again.",
                    "Gaming Hub",
                    JOptionPane.WARNING_MESSAGE);
            SwingUtilities.invokeLater(LoginPage::new);
            dispose();
            return;
        }

        JPanel mainPanel = new JPanel();
        mainPanel.setLayout(new BoxLayout(mainPanel, BoxLayout.Y_AXIS));
        mainPanel.setBorder(BorderFactory.createEmptyBorder(30, 40, 30, 40));
        mainPanel.setBackground(Color.WHITE);

        // Header
        welcomeLabel = new JLabel("Welcome, " + currentUser.getUsername() + "!");
        welcomeLabel.setFont(new Font("Arial", Font.BOLD, 22));
        welcomeLabel.setForeground(new Color(50, 100, 150));
        welcomeLabel.setAlignmentX(CENTER_ALIGNMENT);
        mainPanel.add(welcomeLabel);
        mainPanel.add(Box.createVerticalStrut(20));

        // Stats panel
        JPanel statsPanel = new JPanel();
        statsPanel.setOpaque(false);
        statsPanel.setLayout(new FlowLayout(FlowLayout.CENTER, 50, 0));

        long hours = currentUser.getTotalPlayTime() / 3600000;
        long minutes = (currentUser.getTotalPlayTime() % 3600000) / 60000;

        JLabel scoreLabel = new JLabel("Score: " + currentUser.getTotalScore());
        scoreLabel.setFont(new Font("Arial", Font.BOLD, 14));
        scoreLabel.setForeground(Color.BLACK);
        statsPanel.add(scoreLabel);

        JLabel timeLabel = new JLabel("Time: " + hours + "h " + minutes + "m");
        timeLabel.setFont(new Font("Arial", Font.BOLD, 14));
        timeLabel.setForeground(Color.BLACK);
        statsPanel.add(timeLabel);

        mainPanel.add(statsPanel);
        mainPanel.add(Box.createVerticalStrut(25));

        // Game selection label
        JLabel selectLabel = new JLabel("Select a Game:");
        selectLabel.setFont(new Font("Arial", Font.BOLD, 16));
        selectLabel.setForeground(Color.BLACK);
        selectLabel.setAlignmentX(LEFT_ALIGNMENT);
        mainPanel.add(selectLabel);
        mainPanel.add(Box.createVerticalStrut(15));

        // Games button panel
        JPanel gamesPanel = new JPanel();
        gamesPanel.setOpaque(false);
        gamesPanel.setLayout(new GridLayout(3, 1, 0, 15));
        gamesPanel.setMaximumSize(new Dimension(Integer.MAX_VALUE, 200));

        JButton tictactoeBtn = new JButton("Tic Tac Toe");
        tictactoeBtn.setFont(new Font("Arial", Font.BOLD, 14));
        tictactoeBtn.setPreferredSize(new Dimension(600, 50));
        tictactoeBtn.setBackground(new Color(100, 150, 200));
        tictactoeBtn.setForeground(Color.WHITE);
        tictactoeBtn.setOpaque(true);
        tictactoeBtn.setBorderPainted(false);
        tictactoeBtn.addActionListener(e -> startGame("TicTacToe"));
        gamesPanel.add(tictactoeBtn);

        JButton snakeBtn = new JButton("Snake Game");
        snakeBtn.setFont(new Font("Arial", Font.BOLD, 14));
        snakeBtn.setPreferredSize(new Dimension(600, 50));
        snakeBtn.setBackground(new Color(100, 200, 100));
        snakeBtn.setForeground(Color.WHITE);
        snakeBtn.setOpaque(true);
        snakeBtn.setBorderPainted(false);
        snakeBtn.addActionListener(e -> startGame("Snake"));
        gamesPanel.add(snakeBtn);

        JButton guessBtn = new JButton("Number Guessing");
        guessBtn.setFont(new Font("Arial", Font.BOLD, 14));
        guessBtn.setPreferredSize(new Dimension(600, 50));
        guessBtn.setBackground(new Color(255, 165, 0));
        guessBtn.setForeground(Color.WHITE);
        guessBtn.setOpaque(true);
        guessBtn.setBorderPainted(false);
        guessBtn.addActionListener(e -> startGame("NumberGuessing"));
        gamesPanel.add(guessBtn);

        mainPanel.add(gamesPanel);
        mainPanel.add(Box.createVerticalStrut(25));

        // Logout button
        JButton logoutBtn = new JButton("Sign Out");
        logoutBtn.setFont(new Font("Arial", Font.PLAIN, 13));
        logoutBtn.setPreferredSize(new Dimension(150, 40));
        logoutBtn.setBackground(new Color(200, 100, 100));
        logoutBtn.setForeground(Color.WHITE);
        logoutBtn.setOpaque(true);
        logoutBtn.setBorderPainted(false);
        logoutBtn.setAlignmentX(CENTER_ALIGNMENT);
        logoutBtn.addActionListener(e -> handleLogout());
        mainPanel.add(logoutBtn);

        add(mainPanel);
        setVisible(true);
    }

    private void startGame(String gameClass) {
        dispose();
        switch (gameClass) {
            case "TicTacToe":
                new TicTacToeGame();
                break;
            case "Snake":
                new SnakeGame();
                break;
            case "NumberGuessing":
                new NumberGuessingGame();
                break;
            default:
                break;
        }
    }

    private void handleLogout() {
        AuthenticationService.logout();
        dispose();
        new LoginPage();
    }

    public void updateStats() {
        currentUser = UserDAO.getUserById(currentUser.getId());
    }
}
