package ui;

import java.awt.CardLayout;
import java.awt.Color;
import java.awt.Cursor;
import java.awt.Font;
import java.awt.event.MouseAdapter;
import java.awt.event.MouseEvent;

import javax.swing.BorderFactory;
import javax.swing.JComboBox;
import javax.swing.JFrame;
import javax.swing.JLabel;
import javax.swing.JOptionPane;
import javax.swing.JPanel;
import javax.swing.JPasswordField;
import javax.swing.JTextField;

import dao.UserDAO;
import model.User;
import service.Session;
import utils.ValidateUtil;

public class LoginFrame extends JFrame {
    private CardLayout cardLayout;
    private JPanel mainPanel;
    private JTextField usernameField, regUserField, nameField, ageField, weightField, heightField;
    private JPasswordField passwordField, regPassField;
    private JComboBox<String> genderCombo;
    private UserDAO userDAO = new UserDAO();

    public LoginFrame() {
        setTitle("FitTrack Pro - Login");
        setSize(450, 550);
        setDefaultCloseOperation(EXIT_ON_CLOSE);
        setLocationRelativeTo(null);
        setUndecorated(false);

        cardLayout = new CardLayout();
        mainPanel = new JPanel(cardLayout);
        mainPanel.add(createLoginPanel(), "login");
        mainPanel.add(createSignupPanel(), "signup");
        add(mainPanel);
        cardLayout.show(mainPanel, "login");
    }

    private JPanel createLoginPanel() {
        JPanel panel = new JPanel(null);
        panel.setBackground(new Color(0xEAF7FF));

        JLabel title = new JLabel("FitTrack Pro");
        title.setFont(new Font("Segoe UI", Font.BOLD, 32));
        title.setForeground(new Color(0x1C4F8A));
        title.setBounds(70, 40, 350, 40);
        panel.add(title);

        JLabel subtitle = new JLabel("Track your fitness goals with ease");
        subtitle.setFont(new Font("Segoe UI", Font.PLAIN, 14));
        subtitle.setForeground(new Color(0x4D76A3));
        subtitle.setBounds(70, 85, 350, 25);
        panel.add(subtitle);

        usernameField = createTextField(panel, "Username", 70, 130);
        passwordField = createPasswordField(panel, "Password", 70, 210);

        RoundedButton loginBtn = new RoundedButton("LOGIN");
        loginBtn.setBounds(70, 300, 300, 40);
        loginBtn.addActionListener(e -> doLogin());
        panel.add(loginBtn);

        JLabel signupLink = new JLabel("<HTML><U>Don't have an account? Sign up</U></HTML>");
        signupLink.setForeground(new Color(0x1C4F8A));
        signupLink.setCursor(Cursor.getPredefinedCursor(Cursor.HAND_CURSOR));
        signupLink.setBounds(115, 380, 250, 25);
        signupLink.addMouseListener(new MouseAdapter() {
            public void mouseClicked(MouseEvent e) {
                cardLayout.show(mainPanel, "signup");
            }
        });
        panel.add(signupLink);
        return panel;
    }

    private JPanel createSignupPanel() {
        JPanel panel = new JPanel(null);
        panel.setBackground(new Color(0xEAF7FF));

        JLabel title = new JLabel("Create Account");
        title.setFont(new Font("Segoe UI", Font.BOLD, 30));
        title.setForeground(new Color(0x1C4F8A));
        title.setBounds(70, 20, 350, 40);
        panel.add(title);

        JLabel subtitle = new JLabel("Join now and start your wellness journey");
        subtitle.setFont(new Font("Segoe UI", Font.PLAIN, 14));
        subtitle.setForeground(new Color(0x4D76A3));
        subtitle.setBounds(70, 60, 380, 25);
        panel.add(subtitle);

        int y = 60;
        regUserField = createTextField(panel, "Username", 70, y);
        y += 70;
        regPassField = createPasswordField(panel, "Password", 70, y);
        y += 70;
        nameField = createTextField(panel, "Full Name", 70, y);
        y += 70;
        ageField = createTextField(panel, "Age", 70, y);
        y += 70;
        JLabel genderLabel = new JLabel("Gender");
        genderLabel.setForeground(new Color(0x2D4E7A));
        genderLabel.setFont(new Font("Segoe UI", Font.PLAIN, 14));
        genderLabel.setBounds(70, y, 100, 25);
        panel.add(genderLabel);
        genderCombo = new JComboBox<>(new String[] { "Male", "Female", "Other" });
        genderCombo.setBounds(70, y + 25, 140, 30);
        panel.add(genderCombo);
        y += 70;
        weightField = createTextField(panel, "Weight (kg)", 70, y);
        y += 70;
        heightField = createTextField(panel, "Height (cm)", 70, y);
        y += 70;

        RoundedButton signupBtn = new RoundedButton("SIGN UP");
        signupBtn.setBounds(70, y, 300, 40);
        signupBtn.addActionListener(e -> doSignup());
        panel.add(signupBtn);

        JLabel loginLink = new JLabel("<HTML><U>Already have an account? Login</U></HTML>");
        loginLink.setForeground(new Color(0x00E5FF));
        loginLink.setCursor(Cursor.getPredefinedCursor(Cursor.HAND_CURSOR));
        loginLink.setBounds(120, y + 50, 200, 25);
        loginLink.addMouseListener(new MouseAdapter() {
            public void mouseClicked(MouseEvent e) {
                cardLayout.show(mainPanel, "login");
            }
        });
        panel.add(loginLink);
        return panel;
    }

    private JTextField createTextField(JPanel panel, String label, int x, int y) {
        JLabel lbl = new JLabel(label);
        lbl.setForeground(new Color(0x2D4E7A));
        lbl.setFont(new Font("Segoe UI", Font.PLAIN, 14));
        lbl.setBounds(x, y, 100, 25);
        panel.add(lbl);
        JTextField txt = new JTextField();
        txt.setBounds(x, y + 25, 300, 34);
        txt.setBackground(Color.WHITE);
        txt.setForeground(new Color(0x1D3A5A));
        txt.setFont(new Font("Segoe UI", Font.PLAIN, 14));
        txt.setBorder(BorderFactory.createLineBorder(new Color(0xB8D6F0), 1));
        txt.setOpaque(true);
        panel.add(txt);
        return txt;
    }

    private JPasswordField createPasswordField(JPanel panel, String label, int x, int y) {
        JLabel lbl = new JLabel(label);
        lbl.setForeground(new Color(0x2D4E7A));
        lbl.setFont(new Font("Segoe UI", Font.PLAIN, 14));
        lbl.setBounds(x, y, 100, 25);
        panel.add(lbl);
        JPasswordField pwd = new JPasswordField();
        pwd.setBounds(x, y + 25, 300, 34);
        pwd.setBackground(Color.WHITE);
        pwd.setForeground(new Color(0x1D3A5A));
        pwd.setFont(new Font("Segoe UI", Font.PLAIN, 14));
        pwd.setBorder(BorderFactory.createLineBorder(new Color(0xB8D6F0), 1));
        pwd.setOpaque(true);
        panel.add(pwd);
        return pwd;
    }

    private void doLogin() {
        String username = usernameField.getText().trim();
        String password = new String(passwordField.getPassword());

        if (username.isEmpty() || password.isEmpty()) {
            JOptionPane.showMessageDialog(this, "Please enter both username and password");
            return;
        }

        try {
            User user = userDAO.login(username, password);
            if (user != null) {
                Session.setUser(user);
                new MainFrame().setVisible(true);
                dispose();
            } else {
                JOptionPane.showMessageDialog(this, "Invalid username or password!");
            }
        } catch (Exception ex) {
            JOptionPane.showMessageDialog(this, "Login error: " + ex.getMessage());
        }
    }

    private void doSignup() {
        try {
            String username = regUserField.getText().trim();
            String password = new String(regPassField.getPassword());
            String fullName = nameField.getText().trim();
            String age = ageField.getText().trim();
            String gender = (String) genderCombo.getSelectedItem();
            String weight = weightField.getText().trim();
            String height = heightField.getText().trim();

            // Validate all fields
            if (username.isEmpty() || password.isEmpty() || fullName.isEmpty() ||
                    age.isEmpty() || weight.isEmpty() || height.isEmpty()) {
                JOptionPane.showMessageDialog(this, "Please fill all fields");
                return;
            }

            if (!ValidateUtil.isValidUsername(username)) {
                JOptionPane.showMessageDialog(this, ValidateUtil.getErrorMessage("username"));
                return;
            }

            if (!ValidateUtil.isValidPassword(password)) {
                JOptionPane.showMessageDialog(this, ValidateUtil.getErrorMessage("password"));
                return;
            }

            if (!ValidateUtil.isValidFullName(fullName)) {
                JOptionPane.showMessageDialog(this, ValidateUtil.getErrorMessage("fullName"));
                return;
            }

            if (!ValidateUtil.isValidAge(age)) {
                JOptionPane.showMessageDialog(this, ValidateUtil.getErrorMessage("age"));
                return;
            }

            if (!ValidateUtil.isValidWeight(weight)) {
                JOptionPane.showMessageDialog(this, ValidateUtil.getErrorMessage("weight"));
                return;
            }

            if (!ValidateUtil.isValidHeight(height)) {
                JOptionPane.showMessageDialog(this, ValidateUtil.getErrorMessage("height"));
                return;
            }

            User user = new User();
            user.setUsername(username);
            user.setPassword(password);
            user.setFullName(fullName);
            user.setAge(Integer.parseInt(age));
            user.setGender(gender);
            user.setWeight(Double.parseDouble(weight));
            user.setHeight(Double.parseDouble(height));

            userDAO.register(user);
            JOptionPane.showMessageDialog(this, "Registration successful! Please login.");
            clearSignupFields();
            cardLayout.show(mainPanel, "login");
        } catch (Exception ex) {
            JOptionPane.showMessageDialog(this, "Registration error: " + ex.getMessage());
        }
    }

    private void clearSignupFields() {
        regUserField.setText("");
        regPassField.setText("");
        nameField.setText("");
        ageField.setText("");
        weightField.setText("");
        heightField.setText("");
    }
}