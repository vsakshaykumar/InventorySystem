package ui;

import javax.swing.*;
import java.sql.*;
import util.DBConnection;

public class StockPanel extends JPanel {

    JTextArea area;

    public StockPanel(MainFrame main) {
        setLayout(null);

        area = new JTextArea();
        JScrollPane sp = new JScrollPane(area);

        JButton back = new JButton("Back");

        sp.setBounds(20, 50, 300, 250);
        back.setBounds(10, 10, 80, 25);

        add(sp);
        add(back);

        back.addActionListener(e -> main.show("dashboard"));
    }

    // FIX
    public void loadStock() {
        try {
            area.setText(""); // clear old

            Connection con = DBConnection.getConnection();
            ResultSet rs = con.createStatement()
                    .executeQuery("SELECT * FROM products");

            while (rs.next()) {
                area.append(rs.getInt("id") + " "
                        + rs.getString("name") + " "
                        + rs.getInt("quantity") + "\n");
            }

        } catch (Exception e) {
            e.printStackTrace();
        }
    }
}