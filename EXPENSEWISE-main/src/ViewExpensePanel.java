import javax.swing.*;
import javax.swing.table.DefaultTableModel;
import java.awt.*;
import java.sql.*;

public class ViewExpensePanel extends JPanel {
    private JTable table;
    private DefaultTableModel model;

    public ViewExpensePanel() {
        setLayout(new BorderLayout());
        model = new DefaultTableModel(new String[]{"Amount", "Category", "Note"}, 0);
        table = new JTable(model);
        add(new JScrollPane(table), BorderLayout.CENTER);

        loadExpenses();
    }

    private void loadExpenses() {
        model.setRowCount(0);
        try (Connection conn = DBConnection.getConnection();
             Statement stmt = conn.createStatement();
             ResultSet rs = stmt.executeQuery("SELECT amount, category, note FROM expenses")) {

            while (rs.next()) {
                model.addRow(new Object[]{
                        rs.getDouble("amount"),
                        rs.getString("category"),
                        rs.getString("note")
                });
            }

        } catch (Exception e) {
            e.printStackTrace();
            JOptionPane.showMessageDialog(this, "❌ Error loading expenses: " + e.getMessage());
        }
    }
}
