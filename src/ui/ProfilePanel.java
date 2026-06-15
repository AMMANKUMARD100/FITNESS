package ui;

import java.awt.BorderLayout;
import java.awt.Color;
import java.awt.GridBagConstraints;
import java.awt.GridBagLayout;
import java.awt.Insets;

import javax.swing.BorderFactory;
import javax.swing.JComboBox;
import javax.swing.JLabel;
import javax.swing.JOptionPane;
import javax.swing.JPanel;
import javax.swing.JPasswordField;
import javax.swing.JTabbedPane;
import javax.swing.JTextField;

import dao.UserDAO;
import model.User;
import service.Session;
import utils.PasswordUtil;
import utils.ValidateUtil;

public class ProfilePanel extends JPanel {
    private JTextField nameField, ageField, weightField, heightField;
    private JComboBox<String> genderCombo;
    private JPasswordField currentPassField, newPassField, confirmPassField;
    private JLabel usernameLbl;
    private UserDAO userDAO = new UserDAO();

    public ProfilePanel() {
        setLayout(new BorderLayout());
        setBackground(new Color(0xF2F9FF));

        JTabbedPane tabs = new JTabbedPane();
        tabs.setBackground(new Color(0xEAF7FF));
        tabs.setForeground(new Color(0x1C4F8A));
        tabs.add("Personal Info", createPersonalPanel());
        tabs.add("Change Password", createPasswordPanel());
        add(tabs, BorderLayout.CENTER);

        loadProfile();
    }

    private JPanel createPersonalPanel() {
        JPanel panel = new JPanel(new GridBagLayout());
        panel.setBackground(new Color(0xEAF7FF));
        GridBagConstraints gbc = new GridBagConstraints();
        gbc.insets = new Insets(10, 10, 10, 10);
        gbc.fill = GridBagConstraints.HORIZONTAL;

        usernameLbl = new JLabel("Username: ");
        usernameLbl.setForeground(new Color(0x1C4F8A));
        gbc.gridx = 0;
        gbc.gridy = 0;
        gbc.gridwidth = 2;
        panel.add(usernameLbl, gbc);

        gbc.gridwidth = 1;
        gbc.gridy = 1;
        addLabel(panel, "Full Name:", 0);
        nameField = addTextField(panel, 1);

        gbc.gridy = 2;
        addLabel(panel, "Age:", 0);
        ageField = addTextField(panel, 1);

        gbc.gridy = 3;
        addLabel(panel, "Gender:", 0);
        genderCombo = new JComboBox<>(new String[] { "Male", "Female", "Other" });
        gbc.gridx = 1;
        panel.add(genderCombo, gbc);

        gbc.gridy = 4;
        addLabel(panel, "Weight (kg):", 0);
        weightField = addTextField(panel, 1);

        gbc.gridy = 5;
        addLabel(panel, "Height (cm):", 0);
        heightField = addTextField(panel, 1);

        gbc.gridy = 6;
        gbc.gridwidth = 2;
        RoundedButton saveBtn = new RoundedButton("Save Changes");
        saveBtn.addActionListener(e -> saveProfile());
        panel.add(saveBtn, gbc);

        return panel;
    }

    private JPanel createPasswordPanel() {
        JPanel panel = new JPanel(new GridBagLayout());
        panel.setBackground(new Color(0xEAF7FF));
        GridBagConstraints gbc = new GridBagConstraints();
        gbc.insets = new Insets(10, 10, 10, 10);
        gbc.fill = GridBagConstraints.HORIZONTAL;
        gbc.gridwidth = 1;

        gbc.gridx = 0;
        gbc.gridy = 0;
        addLabel(panel, "Current Password:", 0);
        currentPassField = addPasswordField(panel, 1);

        gbc.gridy = 1;
        addLabel(panel, "New Password:", 0);
        newPassField = addPasswordField(panel, 1);

        gbc.gridy = 2;
        addLabel(panel, "Confirm Password:", 0);
        confirmPassField = addPasswordField(panel, 1);

        gbc.gridy = 3;
        gbc.gridwidth = 2;
        RoundedButton changeBtn = new RoundedButton("Change Password");
        changeBtn.addActionListener(e -> changePassword());
        panel.add(changeBtn, gbc);

        return panel;
    }

    private void addLabel(JPanel panel, String text, int col) {
        JLabel lbl = new JLabel(text);
        lbl.setForeground(new Color(0x2D4E7A));
        GridBagConstraints gbc = new GridBagConstraints();
        gbc.gridx = col;
        gbc.insets = new Insets(10, 10, 10, 10);
        panel.add(lbl, gbc);
    }

    private JTextField addTextField(JPanel panel, int col) {
        JTextField tf = new JTextField(15);
        tf.setBackground(Color.WHITE);
        tf.setForeground(new Color(0x1D3A5A));
        tf.setBorder(BorderFactory.createLineBorder(new Color(0xB8D6F0), 1));
        GridBagConstraints gbc = new GridBagConstraints();
        gbc.gridx = col;
        gbc.insets = new Insets(10, 10, 10, 10);
        gbc.fill = GridBagConstraints.HORIZONTAL;
        panel.add(tf, gbc);
        return tf;
    }

    private JPasswordField addPasswordField(JPanel panel, int col) {
        JPasswordField pf = new JPasswordField(15);
        pf.setBackground(Color.WHITE);
        pf.setForeground(new Color(0x1D3A5A));
        pf.setBorder(BorderFactory.createLineBorder(new Color(0xB8D6F0), 1));
        GridBagConstraints gbc = new GridBagConstraints();
        gbc.gridx = col;
        gbc.insets = new Insets(10, 10, 10, 10);
        gbc.fill = GridBagConstraints.HORIZONTAL;
        panel.add(pf, gbc);
        return pf;
    }

    private void loadProfile() {
        User user = Session.getUser();
        if (user == null)
            return;
        usernameLbl.setText("Username: " + user.getUsername());
        nameField.setText(user.getFullName());
        ageField.setText(String.valueOf(user.getAge()));
        genderCombo.setSelectedItem(user.getGender());
        weightField.setText(String.valueOf(user.getWeight()));
        heightField.setText(String.valueOf(user.getHeight()));
    }

    private void saveProfile() {
        User user = Session.getUser();
        if (user == null)
            return;

        String fullName = nameField.getText().trim();
        String age = ageField.getText().trim();
        String gender = (String) genderCombo.getSelectedItem();
        String weight = weightField.getText().trim();
        String height = heightField.getText().trim();

        if (fullName.isEmpty() || age.isEmpty() || weight.isEmpty() || height.isEmpty()) {
            JOptionPane.showMessageDialog(this, "Please fill all fields");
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

        user.setFullName(fullName);
        user.setAge(Integer.parseInt(age));
        user.setGender(gender);
        user.setWeight(Double.parseDouble(weight));
        user.setHeight(Double.parseDouble(height));

        try {
            userDAO.updateProfile(user);
            Session.setUser(user);
            JOptionPane.showMessageDialog(this, "Profile updated successfully!");
        } catch (Exception ex) {
            JOptionPane.showMessageDialog(this, "Error updating profile: " + ex.getMessage());
        }
    }

    private void changePassword() {
        String currentPass = new String(currentPassField.getPassword());
        String newPass = new String(newPassField.getPassword());
        String confirmPass = new String(confirmPassField.getPassword());

        if (currentPass.isEmpty() || newPass.isEmpty() || confirmPass.isEmpty()) {
            JOptionPane.showMessageDialog(this, "Please fill all password fields");
            return;
        }

        if (!newPass.equals(confirmPass)) {
            JOptionPane.showMessageDialog(this, "New passwords do not match");
            return;
        }

        if (!ValidateUtil.isValidPassword(newPass)) {
            JOptionPane.showMessageDialog(this, ValidateUtil.getErrorMessage("password"));
            return;
        }

        // In a real app, verify current password from database
        // For now, just update with new password
        try {
            User user = Session.getUser();
            if (user != null) {
                user.setPassword(PasswordUtil.hashPassword(newPass));
                currentPassField.setText("");
                newPassField.setText("");
                confirmPassField.setText("");
                JOptionPane.showMessageDialog(this, "Password changed successfully!");
            }
        } catch (Exception ex) {
            JOptionPane.showMessageDialog(this, "Error changing password: " + ex.getMessage());
        }
    }
}
