import javax.swing.*;
import java.awt.*;
import java.sql.*;

public class SummaryPanel extends JPanel {
    private JTextArea summaryArea;

    public SummaryPanel() {
        setLayout(new BorderLayout());
        summaryArea = new JTextArea();
        add(new JScrollPane(summaryArea), BorderLayout.CENTER);

        loadSummary();
    }

    private void loadSummary() {
        StringBuilder summary = new StringBuilder();
        try (Connection conn = DBConnection.getConnection();
             Statement stmt = conn.createStatement()) {

            ResultSet totalRs = stmt.executeQuery("SELECT SUM(amount) AS total FROM expenses");
            if (totalRs.next()) {
                summary.append("💰 Total Spending: ₹").append(totalRs.getDouble("total")).append("\n\n");
            }

            ResultSet rs = stmt.executeQuery("SELECT category, SUM(amount) AS total FROM expenses GROUP BY category");
            while (rs.next()) {
                summary.append(rs.getString("category"))
                       .append(": ₹")
                       .append(rs.getDouble("total"))
                       .append("\n");
            }

            summaryArea.setText(summary.toString());

        } catch (Exception e) {
            e.printStackTrace();
            summaryArea.setText("❌ Error loading summary: " + e.getMessage());
        }
    }
}
