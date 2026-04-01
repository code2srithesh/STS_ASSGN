import javax.swing.*;
import javax.swing.border.*;
import java.awt.*;
import java.awt.event.*;
import java.awt.geom.RoundRectangle2D;
import java.util.regex.Pattern;

/**
 * Email Registration Form - A Modern GUI Application
 * Features: Email validation, Password validation, Smooth animations,
 * Futuristic UI
 */
public class EmailRegistrationForm extends JFrame {
    private JTextField emailField;
    private JPasswordField passwordField;
    private JButton loginButton;
    private JButton cancelButton;
    private JLabel statusLabel;
    private JPanel mainPanel;
    private JLabel titleLabel;
    private boolean isAnimating = false;

    // Color scheme (Futuristic dark theme)
    private static final Color PRIMARY_DARK = new Color(15, 23, 42);
    private static final Color PRIMARY_ACCENT = new Color(59, 130, 246);
    private static final Color SECONDARY_ACCENT = new Color(139, 92, 246);
    private static final Color SUCCESS_COLOR = new Color(34, 197, 94);
    private static final Color ERROR_COLOR = new Color(239, 68, 68);
    private static final Color TEXT_COLOR = new Color(226, 232, 240);
    private static final Color INPUT_BG = new Color(30, 41, 59);
    private static final Color HOVER_COLOR = new Color(71, 85, 105);

    public EmailRegistrationForm() {
        setTitle("Email Registration Form");
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        setSize(500, 650);
        setLocationRelativeTo(null);
        setResizable(false);
        setUndecorated(true);

        // Create main panel with gradient background
        mainPanel = new GradientPanel();
        mainPanel.setLayout(null);
        setContentPane(mainPanel);

        initializeComponents();
        addComponentListeners();
        setVisible(true);
    }

    private void initializeComponents() {
        // Title Label
        titleLabel = new JLabel("Email Registration Form");
        titleLabel.setBounds(50, 40, 400, 60);
        titleLabel.setFont(new Font("Segoe UI", Font.BOLD, 32));
        titleLabel.setForeground(PRIMARY_ACCENT);
        mainPanel.add(titleLabel);

        // Email Label
        JLabel emailLabel = createLabel("Email ID", 50, 130);
        mainPanel.add(emailLabel);

        // Email Field
        emailField = createTextField(50, 165, 400, 50);
        mainPanel.add(emailField);

        // Password Label
        JLabel passwordLabel = createLabel("Password", 50, 240);
        mainPanel.add(passwordLabel);

        // Password Field
        passwordField = createPasswordField(50, 275, 400, 50);
        mainPanel.add(passwordField);

        // Status Label
        statusLabel = new JLabel();
        statusLabel.setBounds(50, 350, 400, 40);
        statusLabel.setFont(new Font("Segoe UI", Font.PLAIN, 14));
        statusLabel.setHorizontalAlignment(SwingConstants.CENTER);
        mainPanel.add(statusLabel);

        // Buttons Panel
        JPanel buttonsPanel = new JPanel();
        buttonsPanel.setLayout(new FlowLayout(FlowLayout.CENTER, 30, 10));
        buttonsPanel.setBounds(50, 420, 400, 80);
        buttonsPanel.setBackground(new Color(0, 0, 0, 0));

        // Login Button
        loginButton = createButton("Login", 150, 50);
        loginButton.addActionListener(e -> handleLogin());
        buttonsPanel.add(loginButton);

        // Cancel Button
        cancelButton = createButton("Cancel", 150, 50);
        cancelButton.setBackground(new Color(100, 116, 139));
        cancelButton.addActionListener(e -> handleCancel());
        buttonsPanel.add(cancelButton);

        mainPanel.add(buttonsPanel);

        // Exit Button (Top Right)
        JButton exitButton = new JButton("✕");
        exitButton.setBounds(460, 15, 25, 25);
        exitButton.setFont(new Font("Arial", Font.BOLD, 16));
        exitButton.setBackground(ERROR_COLOR);
        exitButton.setForeground(Color.WHITE);
        exitButton.setBorder(null);
        exitButton.setFocusPainted(false);
        exitButton.setCursor(new Cursor(Cursor.HAND_CURSOR));
        exitButton.addActionListener(e -> System.exit(0));
        mainPanel.add(exitButton);
    }

    private JLabel createLabel(String text, int x, int y) {
        JLabel label = new JLabel(text);
        label.setBounds(x, y, 400, 25);
        label.setFont(new Font("Segoe UI", Font.BOLD, 14));
        label.setForeground(TEXT_COLOR);
        return label;
    }

    private JTextField createTextField(int x, int y, int width, int height) {
        JTextField field = new JTextField();
        field.setBounds(x, y, width, height);
        field.setBackground(INPUT_BG);
        field.setForeground(TEXT_COLOR);
        field.setBorder(new RoundedBorder(15, PRIMARY_ACCENT, 2));
        field.setFont(new Font("Segoe UI", Font.PLAIN, 14));
        field.setCaretColor(PRIMARY_ACCENT);
        field.setMargin(new Insets(10, 15, 10, 15));

        field.addFocusListener(new FocusAdapter() {
            @Override
            public void focusGained(FocusEvent e) {
                animateFieldFocus(field, true);
            }

            @Override
            public void focusLost(FocusEvent e) {
                animateFieldFocus(field, false);
            }
        });

        return field;
    }

    private JPasswordField createPasswordField(int x, int y, int width, int height) {
        JPasswordField field = new JPasswordField();
        field.setBounds(x, y, width, height);
        field.setBackground(INPUT_BG);
        field.setForeground(TEXT_COLOR);
        field.setBorder(new RoundedBorder(15, PRIMARY_ACCENT, 2));
        field.setFont(new Font("Segoe UI", Font.PLAIN, 14));
        field.setCaretColor(PRIMARY_ACCENT);
        field.setMargin(new Insets(10, 15, 10, 15));

        field.addFocusListener(new FocusAdapter() {
            @Override
            public void focusGained(FocusEvent e) {
                animateFieldFocus(field, true);
            }

            @Override
            public void focusLost(FocusEvent e) {
                animateFieldFocus(field, false);
            }
        });

        return field;
    }

    private JButton createButton(String text, int width, int height) {
        JButton button = new JButton(text);
        button.setPreferredSize(new Dimension(width, height));
        button.setBackground(PRIMARY_ACCENT);
        button.setForeground(Color.WHITE);
        button.setFont(new Font("Segoe UI", Font.BOLD, 14));
        button.setBorder(null);
        button.setFocusPainted(false);
        button.setCursor(new Cursor(Cursor.HAND_CURSOR));
        button.setOpaque(true);

        button.addMouseListener(new MouseAdapter() {
            @Override
            public void mouseEntered(MouseEvent e) {
                button.setBackground(SECONDARY_ACCENT);
            }

            @Override
            public void mouseExited(MouseEvent e) {
                if (button == loginButton) {
                    button.setBackground(PRIMARY_ACCENT);
                } else {
                    button.setBackground(new Color(100, 116, 139));
                }
            }
        });

        return button;
    }

    private void addComponentListeners() {
        // Allow Enter key to trigger login
        emailField.addKeyListener(new KeyAdapter() {
            @Override
            public void keyPressed(KeyEvent e) {
                if (e.getKeyCode() == KeyEvent.VK_ENTER) {
                    handleLogin();
                }
            }
        });

        passwordField.addKeyListener(new KeyAdapter() {
            @Override
            public void keyPressed(KeyEvent e) {
                if (e.getKeyCode() == KeyEvent.VK_ENTER) {
                    handleLogin();
                }
            }
        });
    }

    private void handleLogin() {
        String email = emailField.getText().trim();
        String password = new String(passwordField.getPassword()).trim();

        if (email.isEmpty() || password.isEmpty()) {
            showError("Please fill in all fields");
            return;
        }

        if (!isValidEmail(email)) {
            showError("Invalid email-id");
            animateError(emailField);
            return;
        }

        if (!isValidPassword(password)) {
            showError("Invalid password");
            animateError(passwordField);
            return;
        }

        showSuccess("Login Successfully");
        emailField.setEnabled(false);
        passwordField.setEnabled(false);
        loginButton.setEnabled(false);
    }

    private void handleCancel() {
        emailField.setText("");
        passwordField.setText("");
        statusLabel.setText("");
        emailField.setEnabled(true);
        passwordField.setEnabled(true);
        loginButton.setEnabled(true);
        statusLabel.setForeground(TEXT_COLOR);

        // Smooth fade animation
        animateFade();
    }

    private boolean isValidEmail(String email) {
        String emailRegex = "^[A-Za-z0-9+_.-]+@[A-Za-z0-9.-]+\\.[A-Za-z]{2,}$";
        return Pattern.matches(emailRegex, email);
    }

    private boolean isValidPassword(String password) {
        // Password must be at least 6 characters
        if (password.length() < 6) {
            return false;
        }
        // Must contain at least one letter and one number
        return password.matches("^(?=.*[A-Za-z])(?=.*\\d)[A-Za-z\\d@$!%*#?&]{6,}$");
    }

    private void showError(String message) {
        statusLabel.setText(message);
        statusLabel.setForeground(ERROR_COLOR);
        animateShake();
    }

    private void showSuccess(String message) {
        statusLabel.setText(message);
        statusLabel.setForeground(SUCCESS_COLOR);
        animateSuccess();
    }

    private void animateFieldFocus(JComponent field, boolean focused) {
        if (focused) {
            ((RoundedBorder) ((JComponent) field).getBorder()).setColor(SECONDARY_ACCENT);
        } else {
            ((RoundedBorder) ((JComponent) field).getBorder()).setColor(PRIMARY_ACCENT);
        }
        field.repaint();
    }

    private void animateShake() {
        if (isAnimating)
            return;
        isAnimating = true;

        int[] originalX = { emailField.getX() };
        int shakeAmount = 5;

        Timer timer = new Timer(50, null);
        timer.addActionListener(e -> {
            emailField.setLocation(originalX[0] + (int) (Math.random() * shakeAmount - shakeAmount / 2),
                    emailField.getY());
        });
        timer.start();

        Timer stopTimer = new Timer(300, e -> {
            emailField.setLocation(originalX[0], emailField.getY());
            isAnimating = false;
            timer.stop();
        });
        stopTimer.setRepeats(false);
        stopTimer.start();
    }

    private void animateSuccess() {
        loginButton.setBackground(SUCCESS_COLOR);
        Timer timer = new Timer(1500, e -> {
            loginButton.setBackground(PRIMARY_ACCENT);
        });
        timer.setRepeats(false);
        timer.start();
    }

    private void animateError(JComponent field) {
        Color originalBg = field.getBackground();
        field.setBackground(new Color(239, 68, 68, 100));

        Timer timer = new Timer(300, null);
        timer.addActionListener(e -> {
            field.setBackground(originalBg);
        });
        timer.setRepeats(false);
        timer.start();
    }

    private void animateFade() {
        for (int i = 255; i >= 0; i -= 10) {
            try {
                Thread.sleep(30);
            } catch (InterruptedException e) {
                e.printStackTrace();
            }
        }
    }

    // Custom JPanel with gradient background
    static class GradientPanel extends JPanel {
        @Override
        protected void paintComponent(Graphics g) {
            super.paintComponent(g);
            Graphics2D g2d = (Graphics2D) g;
            g2d.setRenderingHint(RenderingHints.KEY_RENDERING, RenderingHints.VALUE_RENDER_QUALITY);

            GradientPaint gradient = new GradientPaint(
                    0, 0, new Color(15, 23, 42),
                    getWidth(), getHeight(), new Color(30, 41, 59));
            g2d.setPaint(gradient);
            g2d.fillRect(0, 0, getWidth(), getHeight());

            // Add decorative circles
            g2d.setColor(new Color(59, 130, 246, 20));
            g2d.fillOval(-100, -100, 300, 300);
            g2d.setColor(new Color(139, 92, 246, 15));
            g2d.fillOval(getWidth() - 150, getHeight() - 150, 300, 300);
        }
    }

    // Custom rounded border
    static class RoundedBorder extends AbstractBorder {
        private int radius;
        private Color color;
        private int thickness;

        public RoundedBorder(int radius, Color color, int thickness) {
            this.radius = radius;
            this.color = color;
            this.thickness = thickness;
        }

        public void setColor(Color color) {
            this.color = color;
        }

        @Override
        public void paintBorder(Component c, Graphics g, int x, int y, int width, int height) {
            Graphics2D g2d = (Graphics2D) g;
            g2d.setRenderingHint(RenderingHints.KEY_ANTIALIASING, RenderingHints.VALUE_ANTIALIAS_ON);
            g2d.setColor(color);
            g2d.setStroke(new BasicStroke(thickness));

            RoundRectangle2D.Float border = new RoundRectangle2D.Float(x, y, width - 1, height - 1, radius, radius);
            g2d.draw(border);
        }

        @Override
        public Insets getBorderInsets(Component c) {
            return new Insets(5, 5, 5, 5);
        }
    }

    public static void main(String[] args) {
        SwingUtilities.invokeLater(() -> new EmailRegistrationForm());
    }
}
