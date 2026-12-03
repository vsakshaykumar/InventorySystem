package ui;

import javax.swing.*;
import java.sql.*;
import util.DBConnection;

public class SellPanel extends JPanel {

    JComboBox<String> box;
    JTextField qty;
    JLabel stock;

    public SellPanel(MainFrame main) {
        setLayout(null);

        box = new JComboBox<>();
        qty = new JTextField();
        stock = new JLabel("Stock:");

        box.setBounds(100, 50, 150, 30);
        qty.setBounds(100, 90, 150, 30);
        stock.setBounds(100, 120, 150, 30);

        JButton sell = new JButton("Sell");
        JButton back = new JButton("Back");

        sell.setBounds(100, 150, 100, 30);
        back.setBounds(10, 10, 80, 25);

        add(new JLabel("Product")).setBounds(20, 50, 80, 30);
        add(new JLabel("Qty")).setBounds(20, 90, 80, 30);

        add(box); add(qty); add(stock); add(sell); add(back);

        box.addActionListener(e -> showStock());
        sell.addActionListener(e -> sellProduct());
        back.addActionListener(e -> main.show("dashboard"));
    }

    // FIX
    public void loadProducts() {
        try {
            box.removeAllItems();

            Connection con = DBConnection.getConnection();
            ResultSet rs = con.createStatement()
                    .executeQuery("SELECT id,name FROM products");

            while (rs.next()) {
                box.addItem(rs.getInt("id") + " - " + rs.getString("name"));
            }

        } catch (Exception e) {
            e.printStackTrace();
        }
    }

    private void showStock() {
        try {
            Connection con = DBConnection.getConnection();

            String s = (String) box.getSelectedItem();
            if (s == null) return;

            int id = Integer.parseInt(s.split(" - ")[0]);

            PreparedStatement ps = con.prepareStatement(
                    "SELECT quantity FROM products WHERE id=?"
            );

            ps.setInt(1, id);
            ResultSet rs = ps.executeQuery();

            if (rs.next()) {
                stock.setText("Stock: " + rs.getInt("quantity"));
            }

        } catch (Exception e) {
            e.printStackTrace();
        }
    }

    private void sellProduct() {
        try {
            Connection con = DBConnection.getConnection();

            String s = (String) box.getSelectedItem();
            int id = Integer.parseInt(s.split(" - ")[0]);

            int q = Integer.parseInt(qty.getText());

            PreparedStatement ps = con.prepareStatement(
                    "SELECT quantity FROM products WHERE id=?"
            );
            ps.setInt(1, id);

            ResultSet rs = ps.executeQuery();

            if (rs.next()) {
                int stockQty = rs.getInt("quantity");

                if (stockQty >= q) {
                    PreparedStatement ps2 = con.prepareStatement(
                            "UPDATE products SET quantity=? WHERE id=?"
                    );

                    ps2.setInt(1, stockQty - q);
                    ps2.setInt(2, id);
                    ps2.executeUpdate();

                    JOptionPane.showMessageDialog(this, "Sold");
                    showStock();
                } else {
                    JOptionPane.showMessageDialog(this, "Not enough stock");
                }
            }

        } catch (Exception e) {
            e.printStackTrace();
        }
    }
}