package ui;

import java.awt.Color;
import java.awt.Font;
import java.awt.GridBagConstraints;
import java.awt.GridBagLayout;
import java.awt.Insets;

import javax.swing.BorderFactory;
import javax.swing.JLabel;
import javax.swing.JOptionPane;
import javax.swing.JPanel;
import javax.swing.JTextField;

public class BMIPanel extends JPanel {
    private JTextField heightField, weightField;
    private JLabel resultLabel, categoryLabel;

    public BMIPanel() {
        setLayout(new GridBagLayout());
        setBackground(new Color(0xF2F9FF));
        GridBagConstraints gbc = new GridBagConstraints();
        gbc.insets = new Insets(10, 10, 10, 10);

        JLabel title = new JLabel("BMI Calculator");
        title.setFont(new Font("Segoe UI", Font.BOLD, 20));
        title.setForeground(new Color(0x1C4F8A));
        gbc.gridx = 0;
        gbc.gridy = 0;
        gbc.gridwidth = 2;
        add(title, gbc);

        gbc.gridwidth = 1;
        gbc.gridy = 1;
        gbc.gridx = 0;
        add(new JLabel("Height (cm):"), gbc);
        heightField = new JTextField(10);
        gbc.gridx = 1;
        add(heightField, gbc);

        gbc.gridy = 2;
        gbc.gridx = 0;
        add(new JLabel("Weight (kg):"), gbc);
        weightField = new JTextField(10);
        gbc.gridx = 1;
        add(weightField, gbc);

        heightField.setBackground(Color.WHITE);
        heightField.setForeground(new Color(0x1D3A5A));
        heightField.setBorder(BorderFactory.createLineBorder(new Color(0xB8D6F0), 1));
        weightField.setBackground(Color.WHITE);
        weightField.setForeground(new Color(0x1D3A5A));
        weightField.setBorder(BorderFactory.createLineBorder(new Color(0xB8D6F0), 1));

        RoundedButton calcBtn = new RoundedButton("Calculate");
        gbc.gridy = 3;
        gbc.gridx = 0;
        gbc.gridwidth = 2;
        add(calcBtn, gbc);

        resultLabel = new JLabel("BMI: --");
        resultLabel.setFont(new Font("Segoe UI", Font.BOLD, 18));
        resultLabel.setForeground(Color.WHITE);
        gbc.gridy = 4;
        add(resultLabel, gbc);

        categoryLabel = new JLabel("Category: --");
        categoryLabel.setFont(new Font("Segoe UI", Font.PLAIN, 16));
        categoryLabel.setForeground(Color.WHITE);
        gbc.gridy = 5;
        add(categoryLabel, gbc);

        calcBtn.addActionListener(e -> calculateBMI());
    }

    private void calculateBMI() {
        try {
            double h = Double.parseDouble(heightField.getText()) / 100;
            double w = Double.parseDouble(weightField.getText());
            double bmi = w / (h * h);
            String cat;
            if (bmi < 18.5)
                cat = "Underweight";
            else if (bmi < 25)
                cat = "Normal";
            else if (bmi < 30)
                cat = "Overweight";
            else
                cat = "Obese";
            resultLabel.setText(String.format("BMI: %.1f", bmi));
            categoryLabel.setText("Category: " + cat);
        } catch (NumberFormatException ex) {
            JOptionPane.showMessageDialog(this, "Please enter valid numbers.");
        }
    }
}