package ui;

import java.awt.BorderLayout;
import java.awt.Color;
import java.awt.FlowLayout;
import java.time.LocalDate;

import javax.swing.JButton;
import javax.swing.JComboBox;
import javax.swing.JLabel;
import javax.swing.JOptionPane;
import javax.swing.JPanel;
import javax.swing.JScrollPane;
import javax.swing.JTable;
import javax.swing.JTextField;
import javax.swing.table.DefaultTableModel;

import dao.CalorieDAO;
import model.CalorieEntry;
import service.Session;
import utils.ValidateUtil;

public class CaloriePanel extends JPanel {
    private JTable table;
    private DefaultTableModel model;
    private JTextField foodField, calField;
    private JComboBox<String> mealCombo;
    private JButton addBtn, deleteBtn;
    private CalorieDAO calorieDAO = new CalorieDAO();

    public CaloriePanel() {
        setLayout(new BorderLayout());
        setBackground(new Color(0xF2F9FF));

        model = new DefaultTableModel(new String[] { "ID", "Food", "Calories", "Meal", "Date" }, 0);
        table = new JTable(model);
        table.setBackground(Color.WHITE);
        table.setForeground(new Color(0x1C4F8A));
        table.setGridColor(new Color(0xB8D6F0));
        JScrollPane scroll = new JScrollPane(table);
        add(scroll, BorderLayout.CENTER);

        JPanel form = new JPanel(new FlowLayout(FlowLayout.LEFT));
        form.setBackground(new Color(0xEAF7FF));
        foodField = new JTextField(8);
        calField = new JTextField(5);
        mealCombo = new JComboBox<>(new String[] { "Breakfast", "Lunch", "Dinner", "Snack" });
        addBtn = new RoundedButton("Add");
        deleteBtn = new RoundedButton("Delete");

        form.add(new JLabel("Food:"));
        form.add(foodField);
        form.add(new JLabel("Calories:"));
        form.add(calField);
        form.add(new JLabel("Meal:"));
        form.add(mealCombo);
        form.add(addBtn);
        form.add(deleteBtn);
        add(form, BorderLayout.SOUTH);

        loadTable();
        addBtn.addActionListener(e -> addEntry());
        deleteBtn.addActionListener(e -> deleteEntry());
    }

    private void loadTable() {
        model.setRowCount(0);
        try {
            for (CalorieEntry ce : calorieDAO.getAllByUser(Session.getUser().getId())) {
                model.addRow(new Object[] { ce.getId(), ce.getFoodName(), ce.getCalories(), ce.getMealType(),
                        ce.getEntryDate() });
            }
        } catch (Exception ex) {
            ex.printStackTrace();
        }
    }

    private void addEntry() {
        String food = foodField.getText().trim();
        String calories = calField.getText().trim();

        if (food.isEmpty() || calories.isEmpty()) {
            JOptionPane.showMessageDialog(this, "Please fill all fields");
            return;
        }

        if (!ValidateUtil.isValidCalories(calories)) {
            JOptionPane.showMessageDialog(this, ValidateUtil.getErrorMessage("calories"));
            return;
        }

        CalorieEntry ce = new CalorieEntry();
        ce.setUserId(Session.getUser().getId());
        ce.setFoodName(food);
        ce.setCalories(Double.parseDouble(calories));
        ce.setMealType((String) mealCombo.getSelectedItem());
        ce.setEntryDate(LocalDate.now());
        try {
            calorieDAO.insert(ce);
            loadTable();
            foodField.setText("");
            calField.setText("");
            JOptionPane.showMessageDialog(this, "Calorie entry added successfully!");
        } catch (Exception ex) {
            JOptionPane.showMessageDialog(this, "Error adding entry: " + ex.getMessage());
        }
    }

    private void deleteEntry() {
        int row = table.getSelectedRow();
        if (row >= 0) {
            int id = (int) model.getValueAt(row, 0);
            try {
                calorieDAO.delete(id, Session.getUser().getId());
                loadTable();
            } catch (Exception ex) {
                ex.printStackTrace();
            }
        }
    }
}