import javax.swing.*;
import java.awt.*;
import java.awt.event.*;
import java.sql.Connection;
import java.sql.PreparedStatement;

public class AddExpensePanel extends JPanel {
    private JTextField amountField;
    private JComboBox<String> categoryBox;
    private JTextField noteField;

    public AddExpensePanel() {
        setLayout(new GridLayout(4, 2, 10, 10));

        add(new JLabel("Amount:"));
        amountField = new JTextField();
        add(amountField);

        add(new JLabel("Category:"));
        categoryBox = new JComboBox<>(new String[]{"Food", "Shopping", "Transport", "Bills"});
        add(categoryBox);

        add(new JLabel("Note:"));
        noteField = new JTextField();
        add(noteField);

        JButton saveBtn = new JButton("Add Expense");
        add(saveBtn);

        saveBtn.addActionListener(e -> saveExpense());
    }

    private void saveExpense() {
        double amount = Double.parseDouble(amountField.getText());
        String category = categoryBox.getSelectedItem().toString();
        String note = noteField.getText();

        try (Connection conn = DBConnection.getConnection()) {
            String query = "INSERT INTO expenses (amount, category, note) VALUES (?, ?, ?)";
            PreparedStatement stmt = conn.prepareStatement(query);
            stmt.setDouble(1, amount);
            stmt.setString(2, category);
            stmt.setString(3, note);
            stmt.executeUpdate();

            JOptionPane.showMessageDialog(this, "✅ Expense added successfully!");
        } catch (Exception ex) {
            ex.printStackTrace();
            JOptionPane.showMessageDialog(this, "❌ Error: " + ex.getMessage());
        }
    }
}
