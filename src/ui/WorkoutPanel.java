package ui;

import java.awt.BorderLayout;
import java.awt.Color;
import java.awt.FlowLayout;
import java.time.LocalDate;

import javax.swing.BorderFactory;
import javax.swing.JButton;
import javax.swing.JLabel;
import javax.swing.JOptionPane;
import javax.swing.JPanel;
import javax.swing.JScrollPane;
import javax.swing.JTable;
import javax.swing.JTextField;
import javax.swing.ListSelectionModel;
import javax.swing.table.DefaultTableModel;

import dao.WorkoutDAO;
import model.Workout;
import service.Session;
import utils.ValidateUtil;

public class WorkoutPanel extends JPanel {
    private JTable table;
    private DefaultTableModel model;
    private JTextField nameField, durationField, caloriesField;
    private JButton addBtn, editBtn, deleteBtn, clearBtn;
    private WorkoutDAO workoutDAO = new WorkoutDAO();
    private int selectedWorkoutId = -1;
    private int selectedUserId = -1;

    public WorkoutPanel() {
        setLayout(new BorderLayout());
        setBackground(new Color(0xF2F9FF));

        model = new DefaultTableModel(new String[] { "ID", "Workout", "Duration(min)", "Calories", "Date" }, 0) {
            @Override
            public boolean isCellEditable(int row, int column) {
                return false;
            }
        };
        table = new JTable(model);
        table.setBackground(Color.WHITE);
        table.setForeground(new Color(0x1C4F8A));
        table.setSelectionMode(ListSelectionModel.SINGLE_SELECTION);
        table.getSelectionModel().addListSelectionListener(e -> updateSelection());
        JScrollPane scroll = new JScrollPane(table);
        add(scroll, BorderLayout.CENTER);

        JPanel form = new JPanel(new FlowLayout(FlowLayout.LEFT));
        form.setBackground(new Color(0xEAF7FF));
        form.setBorder(BorderFactory.createTitledBorder(BorderFactory.createLineBorder(new Color(0xB8D6F0)),
                "Add/Edit Workout"));
        nameField = new JTextField(10);
        durationField = new JTextField(5);
        caloriesField = new JTextField(5);
        addBtn = new RoundedButton("Add");
        editBtn = new RoundedButton("Update");
        deleteBtn = new RoundedButton("Delete");
        clearBtn = new RoundedButton("Clear");

        form.add(new JLabel("Name:"));
        form.add(nameField);
        form.add(new JLabel("Duration(min):"));
        form.add(durationField);
        form.add(new JLabel("Calories:"));
        form.add(caloriesField);
        form.add(addBtn);
        form.add(editBtn);
        form.add(deleteBtn);
        form.add(clearBtn);
        add(form, BorderLayout.SOUTH);

        loadTable();
        addBtn.addActionListener(e -> addWorkout());
        editBtn.addActionListener(e -> updateWorkout());
        deleteBtn.addActionListener(e -> deleteWorkout());
        clearBtn.addActionListener(e -> clearFields());
    }

    private void updateSelection() {
        int row = table.getSelectedRow();
        if (row >= 0) {
            selectedWorkoutId = (int) model.getValueAt(row, 0);
            selectedUserId = Session.getUser().getId();
            nameField.setText(model.getValueAt(row, 1).toString());
            durationField.setText(model.getValueAt(row, 2).toString());
            caloriesField.setText(model.getValueAt(row, 3).toString());
        }
    }

    private void loadTable() {
        model.setRowCount(0);
        try {
            for (Workout w : workoutDAO.getAllByUser(Session.getUser().getId())) {
                model.addRow(new Object[] { w.getId(), w.getWorkoutName(), w.getDuration(), w.getCaloriesBurned(),
                        w.getWorkoutDate() });
            }
        } catch (Exception ex) {
            JOptionPane.showMessageDialog(this, "Error loading workouts: " + ex.getMessage());
        }
    }

    private void addWorkout() {
        if (!validateInput())
            return;
        Workout w = new Workout();
        w.setUserId(Session.getUser().getId());
        w.setWorkoutName(nameField.getText().trim());
        w.setDuration(Integer.parseInt(durationField.getText()));
        w.setCaloriesBurned(Double.parseDouble(caloriesField.getText()));
        w.setWorkoutDate(LocalDate.now());
        try {
            workoutDAO.insert(w);
            loadTable();
            clearFields();
            JOptionPane.showMessageDialog(this, "Workout added successfully!");
        } catch (Exception ex) {
            JOptionPane.showMessageDialog(this, "Error adding workout: " + ex.getMessage());
        }
    }

    private void updateWorkout() {
        if (selectedWorkoutId == -1) {
            JOptionPane.showMessageDialog(this, "Please select a workout to edit");
            return;
        }
        if (!validateInput())
            return;
        Workout w = new Workout();
        w.setId(selectedWorkoutId);
        w.setUserId(selectedUserId);
        w.setWorkoutName(nameField.getText().trim());
        w.setDuration(Integer.parseInt(durationField.getText()));
        w.setCaloriesBurned(Double.parseDouble(caloriesField.getText()));
        w.setWorkoutDate(LocalDate.now());
        try {
            workoutDAO.update(w);
            loadTable();
            clearFields();
            JOptionPane.showMessageDialog(this, "Workout updated successfully!");
        } catch (Exception ex) {
            JOptionPane.showMessageDialog(this, "Error updating workout: " + ex.getMessage());
        }
    }

    private void deleteWorkout() {
        int row = table.getSelectedRow();
        if (row < 0) {
            JOptionPane.showMessageDialog(this, "Please select a workout to delete");
            return;
        }
        int confirm = JOptionPane.showConfirmDialog(this, "Are you sure?", "Confirm Delete", JOptionPane.YES_NO_OPTION);
        if (confirm == JOptionPane.YES_OPTION) {
            int id = (int) model.getValueAt(row, 0);
            try {
                workoutDAO.delete(id, Session.getUser().getId());
                loadTable();
                clearFields();
                JOptionPane.showMessageDialog(this, "Workout deleted successfully!");
            } catch (Exception ex) {
                JOptionPane.showMessageDialog(this, "Error deleting workout: " + ex.getMessage());
            }
        }
    }

    private void clearFields() {
        nameField.setText("");
        durationField.setText("");
        caloriesField.setText("");
        selectedWorkoutId = -1;
        table.clearSelection();
    }

    private boolean validateInput() {
        String name = nameField.getText().trim();
        String duration = durationField.getText().trim();
        String calories = caloriesField.getText().trim();
        if (name.isEmpty() || duration.isEmpty() || calories.isEmpty()) {
            JOptionPane.showMessageDialog(this, "Please fill all fields");
            return false;
        }
        if (!ValidateUtil.isValidDuration(duration)) {
            JOptionPane.showMessageDialog(this, ValidateUtil.getErrorMessage("duration"));
            return false;
        }
        if (!ValidateUtil.isValidCalories(calories)) {
            JOptionPane.showMessageDialog(this, ValidateUtil.getErrorMessage("calories"));
            return false;
        }
        return true;
    }
}