package ui;

import java.awt.Color;
import java.awt.Dimension;
import java.awt.FlowLayout;
import java.awt.Font;
import java.awt.GridBagConstraints;
import java.awt.GridBagLayout;
import java.awt.Insets;

import javax.swing.JLabel;
import javax.swing.JPanel;
import javax.swing.JProgressBar;

import dao.WaterIntakeDAO;
import service.Session;

public class WaterPanel extends JPanel {
    private JLabel glassesLabel;
    private JProgressBar progressBar;
    private WaterIntakeDAO waterDAO = new WaterIntakeDAO();
    private int glasses = 0;
    private final int TARGET = 8;

    public WaterPanel() {
        setLayout(new GridBagLayout());
        setBackground(new Color(0xF2F9FF));
        GridBagConstraints gbc = new GridBagConstraints();
        gbc.insets = new Insets(10, 10, 10, 10);

        JLabel title = new JLabel("Water Intake Tracker");
        title.setFont(new Font("Segoe UI", Font.BOLD, 20));
        title.setForeground(new Color(0x1C4F8A));
        gbc.gridx = 0;
        gbc.gridy = 0;
        gbc.gridwidth = 2;
        add(title, gbc);

        progressBar = new JProgressBar(0, TARGET);
        progressBar.setStringPainted(true);
        progressBar.setPreferredSize(new Dimension(300, 40));
        gbc.gridy = 1;
        gbc.gridwidth = 2;
        add(progressBar, gbc);

        glassesLabel = new JLabel("0 / 8 glasses");
        glassesLabel.setForeground(new Color(0x2D4E7A));
        glassesLabel.setFont(new Font("Segoe UI", Font.BOLD, 16));
        gbc.gridy = 2;
        add(glassesLabel, gbc);

        JPanel btnPanel = new JPanel(new FlowLayout());
        btnPanel.setOpaque(false);
        RoundedButton plusBtn = new RoundedButton("+");
        plusBtn.addActionListener(e -> updateGlasses(1));
        RoundedButton minusBtn = new RoundedButton("-");
        minusBtn.addActionListener(e -> updateGlasses(-1));
        RoundedButton resetBtn = new RoundedButton("Reset");
        resetBtn.addActionListener(e -> updateGlasses(-glasses));

        btnPanel.add(plusBtn);
        btnPanel.add(minusBtn);
        btnPanel.add(resetBtn);
        gbc.gridy = 3;
        add(btnPanel, gbc);

        loadToday();
    }

    private void loadToday() {
        try {
            var intake = waterDAO.getToday(Session.getUser().getId());
            if (intake != null)
                glasses = intake.getGlasses();
            else
                glasses = 0;
        } catch (Exception e) {
            glasses = 0;
        }
        refreshUI();
    }

    private void updateGlasses(int delta) {
        glasses += delta;
        if (glasses < 0)
            glasses = 0;
        if (glasses > TARGET)
            glasses = TARGET;
        try {
            waterDAO.upsertToday(Session.getUser().getId(), glasses);
        } catch (Exception e) {
            e.printStackTrace();
        }
        refreshUI();
    }

    private void refreshUI() {
        progressBar.setValue(glasses);
        progressBar.setString(glasses + " / " + TARGET);
        glassesLabel.setText(glasses + " / " + TARGET + " glasses");
    }
}